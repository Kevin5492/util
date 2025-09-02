package com.weblink.db.sdmis.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Collection;

import com.weblink.db.DataBase;
import com.weblink.db.sdmis.BasicDAO;
import com.weblink.db.sdmis.model.ReorgDissModel; 
import com.weblink.db.sdmis.table.ReorgDiss; 
import com.weblink.util.LogUtility;

public class ReorgDissDAO extends BasicDAO {

    public ReorgDissDAO (DataBase db) { 
        this.db = db;
    }

    /**
     * 透過 {@link ResultSet} 建立一個新的 {@code ReorgDissModel}。
     * <p>
     * 本方法僅處理 {@code ReorgDissModel} 本身定義的欄位。
     * 若有 {@code ReorgDissModel} 的子類別需要額外欄位，
     * 可以另外寫一個靜態方法呼叫並在裡面設定額外屬性。
     * 
     * @param rs
     * @return
     * @throws SQLException
     */
    public static ReorgDissModel rowToReorgDissModel(ResultSet rs) throws SQLException {
        ReorgDissModel model = new ReorgDissModel();
        mapRowToReorgDissModel(model, rs);
        return model;
    }

    /**
     * 建立共用的 mapping 方法讓 {@code ReorgDissModel} 及其子類別使用<br>
     * 將 {@link ResultSet} 中的資料對應至指定的 {@code ReorgDissModel}。
     * <p>
     * 注意：此方法會修改傳入的 {@code model} 物件的屬性，
     * 呼叫者需確保 {@code rs} 的游標已定位到正確的列。
     * 
     * @param model
     * @param rs
     * @throws SQLException
     */
    public static void mapRowToReorgDissModel(ReorgDissModel model, ResultSet rs) throws SQLException {
        model.setReorgId(rs.getString(ReorgDiss.REORG_ID));
        model.setIssNo(rs.getString(ReorgDiss.ISS_NO));
        model.setItemNo(rs.getString(ReorgDiss.ITEM_NO));
        model.setUp(rs.getDouble(ReorgDiss.UP));
        model.setQty(rs.getInt(ReorgDiss.QTY));
    }

    /**
     * 新增單筆 ReorgDiss 資料。
     * 
     * @param reorgDissModel - 欲新增的 ReorgDissModel
     * @return 成功新增的 ReorgDissModel；若失敗則回傳 null
     * @throws SQLException
     */
    public ReorgDissModel insert(ReorgDissModel reorgDissModel) throws SQLException {

        if (reorgDissModel == null ) return null;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append(" INSERT INTO ")
        .append(ReorgDiss.TBNAME)
        .append(" VALUES ( ")
        .append(" ? ").append(" , ")  // rd02_reorg_id
        .append(" ? ").append(" , ")  // rd02_iss_no
        .append(" ? ").append(" , ")  // rd02_item_no
        .append(" ? ").append(" , ")  // rd02_up
        .append(" ? ")                // rd02_qty
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            int i = 1;
            pstmt.setString(i++,reorgDissModel.getReorgId());
            pstmt.setString(i++,reorgDissModel.getIssNo());
            pstmt.setString(i++,reorgDissModel.getItemNo());
            {
                Double v = reorgDissModel.getUp();
                if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
            }
            {
                Integer v = reorgDissModel.getQty();
                if (v == null) pstmt.setNull(i++, Types.INTEGER); else pstmt.setInt(i++, v);
            }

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
        return insertCount > 0 ?reorgDissModel : null ;
    }

    /**
     * 批次新增多筆 ReorgDiss 資料。
     * 
     * @param reorgDissModels 欲新增的 reorgDissModel 集合
     * @return 成功新增的筆數總和
     * @throws SQLException
     */
    public int batchInsert(Collection<ReorgDissModel> reorgDissModels) throws SQLException {
        if (reorgDissModels == null || reorgDissModels.isEmpty()) return 0;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append("INSERT INTO")
        .append(ReorgDiss.TBNAME)
        .append("VALUES ( ")
        .append(" ? ").append(" , ")  // rd02_reorg_id
        .append(" ? ").append(" , ")  // rd02_iss_no
        .append(" ? ").append(" , ")  // rd02_item_no
        .append(" ? ").append(" , ")  // rd02_up
        .append(" ? ")                // rd02_qty
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            for (ReorgDissModel reorgDissModel : reorgDissModels) {
                int i = 1;
                pstmt.setString(i++,reorgDissModel.getReorgId());
                pstmt.setString(i++,reorgDissModel.getIssNo());
                pstmt.setString(i++,reorgDissModel.getItemNo());
                {
                    Double v = reorgDissModel.getUp();
                    if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
                }
                {
                    Integer v = reorgDissModel.getQty();
                    if (v == null) pstmt.setNull(i++, Types.INTEGER); else pstmt.setInt(i++, v);
                }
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

