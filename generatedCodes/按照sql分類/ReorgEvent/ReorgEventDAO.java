package com.weblink.db.sdmis.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Collection;

import com.weblink.db.DataBase;
import com.weblink.db.sdmis.BasicDAO;
import com.weblink.db.sdmis.model.ReorgEventModel; 
import com.weblink.db.sdmis.table.ReorgEvent; 
import com.weblink.util.LogUtility;

public class ReorgEventDAO extends BasicDAO {

    public ReorgEventDAO (DataBase db) { 
        this.db = db;
    }

    /**
     * 透過 {@link ResultSet} 建立一個新的 {@code ReorgEventModel}。
     * <p>
     * 本方法僅處理 {@code ReorgEventModel} 本身定義的欄位。
     * 若有 {@code ReorgEventModel} 的子類別需要額外欄位，
     * 可以另外寫一個靜態方法呼叫並在裡面設定額外屬性。
     * 
     * @param rs
     * @return
     * @throws SQLException
     */
    public static ReorgEventModel rowToReorgEventModel(ResultSet rs) throws SQLException {
        ReorgEventModel model = new ReorgEventModel();
        mapRowToReorgEventModel(model, rs);
        return model;
    }

    /**
     * 建立共用的 mapping 方法讓 {@code ReorgEventModel} 及其子類別使用<br>
     * 將 {@link ResultSet} 中的資料對應至指定的 {@code ReorgEventModel}。
     * <p>
     * 注意：此方法會修改傳入的 {@code model} 物件的屬性，
     * 呼叫者需確保 {@code rs} 的游標已定位到正確的列。
     * 
     * @param model
     * @param rs
     * @throws SQLException
     */
    public static void mapRowToReorgEventModel(ReorgEventModel model, ResultSet rs) throws SQLException {
        model.setId(rs.getString(ReorgEvent.ID));
        model.setDate(rs.getString(ReorgEvent.DATE));
        model.setCrtUser(rs.getString(ReorgEvent.CRT_USER));
        model.setCrtDate(rs.getString(ReorgEvent.CRT_DATE));
        model.setStatus(rs.getString(ReorgEvent.STATUS));
        model.setCloseDate(rs.getString(ReorgEvent.CLOSE_DATE));
    }

    /**
     * 新增單筆 ReorgEvent 資料。
     * 
     * @param reorgEventModel - 欲新增的 ReorgEventModel
     * @return 成功新增的 ReorgEventModel；若失敗則回傳 null
     * @throws SQLException
     */
    public ReorgEventModel insert(ReorgEventModel reorgEventModel) throws SQLException {

        if (reorgEventModel == null ) return null;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append(" INSERT INTO ")
        .append(ReorgEvent.TBNAME)
        .append(" VALUES ( ")
        .append(" ? ").append(" , ")  // reorg_id
        .append(" ? ").append(" , ")  // reorg_date
        .append(" ? ").append(" , ")  // reorg_crt_user
        .append(" ? ").append(" , ")  // reorg_crt_date
        .append(" ? ").append(" , ")  // reorg_status
        .append(" ? ")                // reorg_close_date
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            int i = 1;
            pstmt.setString(i++,reorgEventModel.getId());
            pstmt.setString(i++,reorgEventModel.getDate());
            pstmt.setString(i++,reorgEventModel.getCrtUser());
            pstmt.setString(i++,reorgEventModel.getCrtDate());
            pstmt.setString(i++,reorgEventModel.getStatus());
            pstmt.setString(i++,reorgEventModel.getCloseDate());

            insertCount = pstmt.executeUpdate();

        }
        catch (SQLException e)
        {
            LogUtility.logError(e);
            throw e;
        }
        finally
        {
            if (pstmt != null)
                pstmt.close();
            closeConn();
        }
        return insertCount > 0 ?reorgEventModel : null ;
    }

    /**
     * 批次新增多筆 ReorgEvent 資料。
     * 
     * @param reorgEventModels 欲新增的 reorgEventModel 集合
     * @return 成功新增的筆數總和
     * @throws SQLException
     */
    public int batchInsert(Collection<ReorgEventModel> reorgEventModels) throws SQLException {
        if (reorgEventModels == null || reorgEventModels.isEmpty()) return 0;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append("INSERT INTO")
        .append(ReorgEvent.TBNAME)
        .append("VALUES ( ")
        .append(" ? ").append(" , ")  // reorg_id
        .append(" ? ").append(" , ")  // reorg_date
        .append(" ? ").append(" , ")  // reorg_crt_user
        .append(" ? ").append(" , ")  // reorg_crt_date
        .append(" ? ").append(" , ")  // reorg_status
        .append(" ? ")                // reorg_close_date
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            for (ReorgEventModel reorgEventModel : reorgEventModels) {
                int i = 1;
                pstmt.setString(i++,reorgEventModel.getId());
                pstmt.setString(i++,reorgEventModel.getDate());
                pstmt.setString(i++,reorgEventModel.getCrtUser());
                pstmt.setString(i++,reorgEventModel.getCrtDate());
                pstmt.setString(i++,reorgEventModel.getStatus());
                pstmt.setString(i++,reorgEventModel.getCloseDate());
                pstmt.addBatch();
            }
            int[] results = pstmt.executeBatch();
            for (int r : results) 
                insertCount += (r >= 0 ? r : 1);
        }
        catch (SQLException e)
        {
            LogUtility.logError(e);
            throw e;
        }
        finally
        {
            if (pstmt != null)
                pstmt.close();
            closeConn();
        }
        return insertCount;
    }
}

