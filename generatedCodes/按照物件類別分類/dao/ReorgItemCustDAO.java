package com.weblink.db.sdmis.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Collection;

import com.weblink.db.DataBase;
import com.weblink.db.sdmis.BasicDAO;
import com.weblink.db.sdmis.model.ReorgItemCustModel; 
import com.weblink.db.sdmis.table.ReorgItemCust; 
import com.weblink.util.LogUtility;

public class ReorgItemCustDAO extends BasicDAO {

    public ReorgItemCustDAO (DataBase db) { 
        this.db = db;
    }

    /**
     * 透過 {@link ResultSet} 建立一個新的 {@code ReorgItemCustModel}。
     * <p>
     * 本方法僅處理 {@code ReorgItemCustModel} 本身定義的欄位。
     * 若有 {@code ReorgItemCustModel} 的子類別需要額外欄位，
     * 可以另外寫一個靜態方法呼叫並在裡面設定額外屬性。
     * 
     * @param rs
     * @return
     * @throws SQLException
     */
    public static ReorgItemCustModel rowToReorgItemCustModel(ResultSet rs) throws SQLException {
        ReorgItemCustModel model = new ReorgItemCustModel();
        mapRowToReorgItemCustModel(model, rs);
        return model;
    }

    /**
     * 建立共用的 mapping 方法讓 {@code ReorgItemCustModel} 及其子類別使用<br>
     * 將 {@link ResultSet} 中的資料對應至指定的 {@code ReorgItemCustModel}。
     * <p>
     * 注意：此方法會修改傳入的 {@code model} 物件的屬性，
     * 呼叫者需確保 {@code rs} 的游標已定位到正確的列。
     * 
     * @param model
     * @param rs
     * @throws SQLException
     */
    public static void mapRowToReorgItemCustModel(ReorgItemCustModel model, ResultSet rs) throws SQLException {
        model.setId(rs.getString(ReorgItemCust.ID));
        model.setItemNo(rs.getString(ReorgItemCust.ITEM_NO));
        model.setBillTo(rs.getString(ReorgItemCust.BILL_TO));
        model.setCustType(rs.getString(ReorgItemCust.CUST_TYPE));
    }

    /**
     * 新增單筆 ReorgItemCust 資料。
     * 
     * @param reorgItemCustModel - 欲新增的 ReorgItemCustModel
     * @return 成功新增的 ReorgItemCustModel；若失敗則回傳 null
     * @throws SQLException
     */
    public ReorgItemCustModel insert(ReorgItemCustModel reorgItemCustModel) throws SQLException {

        if (reorgItemCustModel == null ) return null;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append(" INSERT INTO ")
        .append(ReorgItemCust.TBNAME)
        .append(" VALUES ( ")
        .append(" ? ").append(" , ")  // ric_id
        .append(" ? ").append(" , ")  // ric_item_no
        .append(" ? ").append(" , ")  // ric_bill_to
        .append(" ? ")                // ric_cust_type
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            int i = 1;
            pstmt.setString(i++,reorgItemCustModel.getId());
            pstmt.setString(i++,reorgItemCustModel.getItemNo());
            pstmt.setString(i++,reorgItemCustModel.getBillTo());
            pstmt.setString(i++,reorgItemCustModel.getCustType());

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
        return insertCount > 0 ?reorgItemCustModel : null ;
    }

    /**
     * 批次新增多筆 ReorgItemCust 資料。
     * 
     * @param reorgItemCustModels 欲新增的 reorgItemCustModel 集合
     * @return 成功新增的筆數總和
     * @throws SQLException
     */
    public int batchInsert(Collection<ReorgItemCustModel> reorgItemCustModels) throws SQLException {
        if (reorgItemCustModels == null || reorgItemCustModels.isEmpty()) return 0;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append("INSERT INTO")
        .append(ReorgItemCust.TBNAME)
        .append("VALUES ( ")
        .append(" ? ").append(" , ")  // ric_id
        .append(" ? ").append(" , ")  // ric_item_no
        .append(" ? ").append(" , ")  // ric_bill_to
        .append(" ? ")                // ric_cust_type
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            for (ReorgItemCustModel reorgItemCustModel : reorgItemCustModels) {
                int i = 1;
                pstmt.setString(i++,reorgItemCustModel.getId());
                pstmt.setString(i++,reorgItemCustModel.getItemNo());
                pstmt.setString(i++,reorgItemCustModel.getBillTo());
                pstmt.setString(i++,reorgItemCustModel.getCustType());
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

