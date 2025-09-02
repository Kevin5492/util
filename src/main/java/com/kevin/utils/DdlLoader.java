package com.kevin.utils;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DdlLoader {
	/** 想掃描的副檔名（小寫、含點） */
    private static final Set<String> DEFAULT_EXTS = Set.of(".sql", ".ddl", ".txt");

    /** 範例：MS950 or UTF-8 */
    private static final Charset DEFAULT_CHARSET = Charset.forName("UTF-8"); // 改成 MS950 也可

    /** 載入目錄下(可遞迴)所有符合副檔名的檔案 */
    public static List<DdlFile> loadDdls(Path root,
                                         boolean recursive,
                                         Set<String> exts,
                                         Charset charset) throws IOException {
        if (exts == null || exts.isEmpty()) exts = DEFAULT_EXTS;
        
        
        Set<String> newExts = exts;
        if (charset == null) charset = DEFAULT_CHARSET;
        Charset newCharset = charset;
        Stream<Path> stream = recursive ? Files.walk(root) : Files.list(root);

        try (stream) {
            return stream
                    .filter(Files::isRegularFile)
                    .filter(p -> hasExt(p, newExts))
                    .map(p -> readOne(p, newCharset))
                    .filter(Objects::nonNull) // 讀檔失敗的就略過
                    .collect(Collectors.toList());
        }
    }

    /** 便利方法：用預設參數（遞迴、常見副檔名、預設編碼） */
    public static List<DdlFile> loadDdls(Path root) throws IOException {
        return loadDdls(root, true, DEFAULT_EXTS, DEFAULT_CHARSET);
    }

    private static boolean hasExt(Path p, Set<String> exts) {
        String name = p.getFileName().toString().toLowerCase();
        for (String ext : exts) {
            if (name.endsWith(ext)) return true;
        }
        return false;
    }

    private static DdlFile readOne(Path p, Charset charset) {
        try {
            String raw = Files.readString(p, charset);
            // 正規化換行與 BOM（有些 SQL 檔會有 BOM）
            String content = stripBom(raw).replace("\r\n", "\n");
            return new DdlFile(p.getFileName().toString(), p.toAbsolutePath().toString(), content);
        } catch (IOException e) {
            System.err.println("讀取失敗: " + p + " - " + e.getMessage());
            return null;
        }
    }

    private static String stripBom(String s) {
        if (s != null && !s.isEmpty() && s.charAt(0) == '\uFEFF') {
            return s.substring(1);
        }
        return s;
    }

    /** 裝載檔名、完整路徑、內容的小資料結構 */
    public static class DdlFile {
        public final String fileName;
        public final String absolutePath;
        public final String content;

        public DdlFile(String fileName, String absolutePath, String content) {
            this.fileName = fileName;
            this.absolutePath = absolutePath;
            this.content = content;
        }
    }

}
