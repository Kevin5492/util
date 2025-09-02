package com.weblink.db.sdmis.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Collection;

import com.weblink.db.DataBase;
import com.weblink.db.sdmis.BasicDAO;
import com.weblink.db.sdmis.model.ReorgTopCustModel; 
import com.weblink.db.sdmis.table.ReorgTopCust; 
import com.weblink.util.LogUtility;

public class ReorgTopCustDAO extends BasicDAO {

    public ReorgTopCustDAO (DataBase db) { 
        this.db = db;
    }

    /**
     * 透過 {@link ResultSet} 建立一個新的 {@code ReorgTopCustModel}。
     * <p>
     * 本方法僅處理 {@code ReorgTopCustModel} 本身定義的欄位。
     * 若有 {@code ReorgTopCustModel} 的子類別需要額外欄位，
     * 可以另外寫一個靜態方法呼叫並在裡面設定額外屬性。
     * 
     * @param rs
     * @return
     * @throws SQLException
     */
    public static ReorgTopCustModel rowToReorgTopCustModel(ResultSet rs) throws SQLException {
        ReorgTopCustModel model = new ReorgTopCustModel();
        mapRowToReorgTopCustModel(model, rs);
        return model;
    }

    /**
     * 建立共用的 mapping 方法讓 {@code ReorgTopCustModel} 及其子類別使用<br>
     * 將 {@link ResultSet} 中的資料對應至指定的 {@code ReorgTopCustModel}。
     * <p>
     * 注意：此方法會修改傳入的 {@code model} 物件的屬性，
     * 呼叫者需確保 {@code rs} 的游標已定位到正確的列。
     * 
     * @param model
     * @param rs
     * @throws SQLException
     */
    public static void mapRowToReorgTopCustModel(ReorgTopCustModel model, ResultSet rs) throws SQLException {
        model.setId(rs.getString(ReorgTopCust.ID));
        model.setBillTo(rs.getString(ReorgTopCust.BILL_TO));
        model.setTopSeq(rs.getInt(ReorgTopCust.TOP_SEQ));
    }

    /**
     * 新增單筆 ReorgTopCust 資料。
     * 
     * @param reorgTopCustModel 欲新增的 ReorgTopCustModel
     * @return 成功新增的 ReorgTopCustModel；若失敗則回傳 null
     * @throws SQLException
     */
    public ReorgTopCustModel insert(ReorgTopCustModel reorgTopCustModel) throws SQLException {

        if (reorgTopCustModel == null ) return null;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append(" INSERT INTO ")
        .append(ReorgTopCust.TBNAME)
        .append(" VALUES ( ")
        .append(" ? ").append(" , ")  // rtc_id
        .append(" ? ").append(" , ")  // rtc_bill_to
        .append(" ? ")                // rtc_top_seq
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            int i = 1;
            pstmt.setString(i++,reorgTopCustModel.getId());
            pstmt.setString(i++,reorgTopCustModel.getBillTo());
            {
                Integer v = reorgTopCustModel.getTopSeq();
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
        return insertCount > 0 ? reorgTopCustModel : null ;
    }

    /**
     * 批次新增多筆 ReorgTopCust 資料。
     * 
     * @param reorgTopCustModels 欲新增的 reorgTopCustModel 集合
     * @return 成功新增的筆數總和
     * @throws SQLException
     */
    public int batchInsert(Collection<ReorgTopCustModel> reorgTopCustModels) throws SQLException {
        if (reorgTopCustModels == null || reorgTopCustModels.isEmpty()) return 0;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append(" INSERT INTO ")
        .append(ReorgTopCust.TBNAME)
        .append(" VALUES ( ")
        .append(" ? ").append(" , ")  // rtc_id
        .append(" ? ").append(" , ")  // rtc_bill_to
        .append(" ? ")                // rtc_top_seq
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            for (ReorgTopCustModel reorgTopCustModel : reorgTopCustModels) {
                int i = 1;
                pstmt.setString(i++,reorgTopCustModel.getId());
                pstmt.setString(i++,reorgTopCustModel.getBillTo());
                {
                    Integer v = reorgTopCustModel.getTopSeq();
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

