package com.weblink.db.sdmis.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Collection;

import com.weblink.db.DataBase;
import com.weblink.db.sdmis.BasicDAO;
import com.weblink.db.sdmis.model.ReorgItemModel; 
import com.weblink.db.sdmis.table.ReorgItem; 
import com.weblink.util.LogUtility;

public class ReorgItemDAO extends BasicDAO {

    public ReorgItemDAO (DataBase db) { 
        this.db = db;
    }

    /**
     * 透過 {@link ResultSet} 建立一個新的 {@code ReorgItemModel}。
     * <p>
     * 本方法僅處理 {@code ReorgItemModel} 本身定義的欄位。
     * 若有 {@code ReorgItemModel} 的子類別需要額外欄位，
     * 可以另外寫一個靜態方法呼叫並在裡面設定額外屬性。
     * 
     * @param rs
     * @return
     * @throws SQLException
     */
    public static ReorgItemModel rowToReorgItemModel(ResultSet rs) throws SQLException {
        ReorgItemModel model = new ReorgItemModel();
        mapRowToReorgItemModel(model, rs);
        return model;
    }

    /**
     * 建立共用的 mapping 方法讓 {@code ReorgItemModel} 及其子類別使用<br>
     * 將 {@link ResultSet} 中的資料對應至指定的 {@code ReorgItemModel}。
     * <p>
     * 注意：此方法會修改傳入的 {@code model} 物件的屬性，
     * 呼叫者需確保 {@code rs} 的游標已定位到正確的列。
     * 
     * @param model
     * @param rs
     * @throws SQLException
     */
    public static void mapRowToReorgItemModel(ReorgItemModel model, ResultSet rs) throws SQLException {
        model.setId(rs.getString(ReorgItem.ID));
        model.setItemNo(rs.getString(ReorgItem.ITEM_NO));
        model.setMinUp(rs.getDouble(ReorgItem.MIN_UP));
        model.setQty(rs.getInt(ReorgItem.QTY));
        model.setAssignQty(rs.getInt(ReorgItem.ASSIGN_QTY));
        model.setVdrSku(rs.getString(ReorgItem.VDR_SKU));
    }

    /**
     * 新增單筆 ReorgItem 資料。
     * 
     * @param reorgItemModel - 欲新增的 ReorgItemModel
     * @return 成功新增的 ReorgItemModel；若失敗則回傳 null
     * @throws SQLException
     */
    public ReorgItemModel insert(ReorgItemModel reorgItemModel) throws SQLException {

        if (reorgItemModel == null ) return null;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append(" INSERT INTO ")
        .append(ReorgItem.TBNAME)
        .append(" VALUES ( ")
        .append(" ? ").append(" , ")  // reitem_id
        .append(" ? ").append(" , ")  // reitem_item_no
        .append(" ? ").append(" , ")  // reitem_min_up
        .append(" ? ").append(" , ")  // reitem_qty
        .append(" ? ").append(" , ")  // reitem_assign_qty
        .append(" ? ")                // reitem_vdr_sku
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            int i = 1;
            pstmt.setString(i++,reorgItemModel.getId());
            pstmt.setString(i++,reorgItemModel.getItemNo());
            {
                Double v = reorgItemModel.getMinUp();
                if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
            }
            {
                Integer v = reorgItemModel.getQty();
                if (v == null) pstmt.setNull(i++, Types.INTEGER); else pstmt.setInt(i++, v);
            }
            {
                Integer v = reorgItemModel.getAssignQty();
                if (v == null) pstmt.setNull(i++, Types.INTEGER); else pstmt.setInt(i++, v);
            }
            pstmt.setString(i++,reorgItemModel.getVdrSku());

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
        return insertCount > 0 ?reorgItemModel : null ;
    }

    /**
     * 批次新增多筆 ReorgItem 資料。
     * 
     * @param reorgItemModels 欲新增的 reorgItemModel 集合
     * @return 成功新增的筆數總和
     * @throws SQLException
     */
    public int batchInsert(Collection<ReorgItemModel> reorgItemModels) throws SQLException {
        if (reorgItemModels == null || reorgItemModels.isEmpty()) return 0;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append("INSERT INTO")
        .append(ReorgItem.TBNAME)
        .append("VALUES ( ")
        .append(" ? ").append(" , ")  // reitem_id
        .append(" ? ").append(" , ")  // reitem_item_no
        .append(" ? ").append(" , ")  // reitem_min_up
        .append(" ? ").append(" , ")  // reitem_qty
        .append(" ? ").append(" , ")  // reitem_assign_qty
        .append(" ? ")                // reitem_vdr_sku
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            for (ReorgItemModel reorgItemModel : reorgItemModels) {
                int i = 1;
                pstmt.setString(i++,reorgItemModel.getId());
                pstmt.setString(i++,reorgItemModel.getItemNo());
                {
                    Double v = reorgItemModel.getMinUp();
                    if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
                }
                {
                    Integer v = reorgItemModel.getQty();
                    if (v == null) pstmt.setNull(i++, Types.INTEGER); else pstmt.setInt(i++, v);
                }
                {
                    Integer v = reorgItemModel.getAssignQty();
                    if (v == null) pstmt.setNull(i++, Types.INTEGER); else pstmt.setInt(i++, v);
                }
                pstmt.setString(i++,reorgItemModel.getVdrSku());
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

