package com.weblink.db.sdmis.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Collection;

import com.weblink.db.DataBase;
import com.weblink.db.sdmis.BasicDAO;
import com.weblink.db.sdmis.model.ReorgBasicCustModel; 
import com.weblink.db.sdmis.table.ReorgBasicCust; 
import com.weblink.util.LogUtility;

public class ReorgBasicCustDAO extends BasicDAO {

    public ReorgBasicCustDAO (DataBase db) { 
        this.db = db;
    }

    /**
     * 透過 {@link ResultSet} 建立一個新的 {@code ReorgBasicCustModel}。
     * <p>
     * 本方法僅處理 {@code ReorgBasicCustModel} 本身定義的欄位。
     * 若有 {@code ReorgBasicCustModel} 的子類別需要額外欄位，
     * 可以另外寫一個靜態方法呼叫並在裡面設定額外屬性。
     * 
     * @param rs
     * @return
     * @throws SQLException
     */
    public static ReorgBasicCustModel rowToReorgBasicCustModel(ResultSet rs) throws SQLException {
        ReorgBasicCustModel model = new ReorgBasicCustModel();
        mapRowToReorgBasicCustModel(model, rs);
        return model;
    }

    /**
     * 建立共用的 mapping 方法讓 {@code ReorgBasicCustModel} 及其子類別使用<br>
     * 將 {@link ResultSet} 中的資料對應至指定的 {@code ReorgBasicCustModel}。
     * <p>
     * 注意：此方法會修改傳入的 {@code model} 物件的屬性，
     * 呼叫者需確保 {@code rs} 的游標已定位到正確的列。
     * 
     * @param model
     * @param rs
     * @throws SQLException
     */
    public static void mapRowToReorgBasicCustModel(ReorgBasicCustModel model, ResultSet rs) throws SQLException {
        model.setBillTo(rs.getString(ReorgBasicCust.BILL_TO));
        model.setCustType(rs.getString(ReorgBasicCust.CUST_TYPE));
    }

    /**
     * 新增單筆 ReorgBasicCust 資料。
     * 
     * @param reorgBasicCustModel - 欲新增的 ReorgBasicCustModel
     * @return 成功新增的 ReorgBasicCustModel；若失敗則回傳 null
     * @throws SQLException
     */
    public ReorgBasicCustModel insert(ReorgBasicCustModel reorgBasicCustModel) throws SQLException {

        if (reorgBasicCustModel == null ) return null;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append(" INSERT INTO ")
        .append(ReorgBasicCust.TBNAME)
        .append(" VALUES ( ")
        .append(" ? ").append(" , ")  // rbc_bill_to
        .append(" ? ")                // rbc_cust_type
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            int i = 1;
            pstmt.setString(i++,reorgBasicCustModel.getBillTo());
            pstmt.setString(i++,reorgBasicCustModel.getCustType());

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
        return insertCount > 0 ?reorgBasicCustModel : null ;
    }

    /**
     * 批次新增多筆 ReorgBasicCust 資料。
     * 
     * @param reorgBasicCustModels 欲新增的 reorgBasicCustModel 集合
     * @return 成功新增的筆數總和
     * @throws SQLException
     */
    public int batchInsert(Collection<ReorgBasicCustModel> reorgBasicCustModels) throws SQLException {
        if (reorgBasicCustModels == null || reorgBasicCustModels.isEmpty()) return 0;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append("INSERT INTO")
        .append(ReorgBasicCust.TBNAME)
        .append("VALUES ( ")
        .append(" ? ").append(" , ")  // rbc_bill_to
        .append(" ? ")                // rbc_cust_type
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            for (ReorgBasicCustModel reorgBasicCustModel : reorgBasicCustModels) {
                int i = 1;
                pstmt.setString(i++,reorgBasicCustModel.getBillTo());
                pstmt.setString(i++,reorgBasicCustModel.getCustType());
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

