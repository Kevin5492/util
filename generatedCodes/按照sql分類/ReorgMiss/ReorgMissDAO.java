package com.weblink.db.sdmis.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Collection;

import com.weblink.db.DataBase;
import com.weblink.db.sdmis.BasicDAO;
import com.weblink.db.sdmis.model.ReorgMissModel; 
import com.weblink.db.sdmis.table.ReorgMiss; 
import com.weblink.util.LogUtility;

public class ReorgMissDAO extends BasicDAO {

    public ReorgMissDAO (DataBase db) { 
        this.db = db;
    }

    /**
     * 建立共用的 mapping 方法讓 {@code ReorgMissModel} 及其子類別使用<br>
     * 將 {@link ResultSet} 中的資料對應至指定的 {@code ReorgMissModel}。
     * <p>
     * 注意：此方法會修改傳入的 {@code model} 物件的屬性，
     * 呼叫者需確保 {@code rs} 的游標已定位到正確的列。
     * 
     * @param model
     * @param rs
     * @throws SQLException
     */
    public static void mapRowToReorgMissModel(ReorgMissModel model, ResultSet rs) throws SQLException {
        model.setReorgId(rs.getString(ReorgMiss.REORG_ID));
        model.setIssNo(rs.getString(ReorgMiss.ISS_NO));
        model.setDate(rs.getString(ReorgMiss.DATE));
        model.setBillTo(rs.getString(ReorgMiss.BILL_TO));
        model.setInvNo(rs.getString(ReorgMiss.INV_NO));
        model.setIssNet(rs.getDouble(ReorgMiss.ISS_NET));
        model.setAssignBill(rs.getString(ReorgMiss.ASSIGN_BILL));
        model.setAvailAmt(rs.getDouble(ReorgMiss.AVAIL_AMT));
    }

    /**
     * 透過 {@link ResultSet} 建立一個新的 {@code ReorgMissModel}。
     * <p>
     * 本方法僅處理 {@code ReorgMissModel} 本身定義的欄位。
     * 若有 {@code ReorgMissModel} 的子類別需要額外欄位，
     * 可以另外寫一個靜態方法呼叫並在裡面設定額外屬性。
     * 
     * @param rs
     * @return
     * @throws SQLException
     */
    public static ReorgMissModel rowToReorgMissModel(ResultSet rs) throws SQLException {
        ReorgMissModel model = new ReorgMissModel();
        mapRowToReorgMissModel(model, rs);
        return model;
    }

    /**
     * 新增單筆 ReorgMiss 資料。
     * 
     * @param reorgMissModel 欲新增的 ReorgMissModel
     * @return 成功新增的 ReorgMissModel；若失敗則回傳 null
     * @throws SQLException
     */
    public ReorgMissModel insert(ReorgMissModel reorgMissModel) throws SQLException {

        if (reorgMissModel == null ) return null;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append(" INSERT INTO ")
        .append(ReorgMiss.TBNAME)
        .append(" VALUES ( ")
        .append(" ? ").append(" , ")  // rm02_reorg_id
        .append(" ? ").append(" , ")  // rm02_iss_no
        .append(" ? ").append(" , ")  // rm02_date
        .append(" ? ").append(" , ")  // rm02_bill_to
        .append(" ? ").append(" , ")  // rm02_inv_no
        .append(" ? ").append(" , ")  // rm02_iss_net
        .append(" ? ").append(" , ")  // rm02_assign_bill
        .append(" ? ")                // rm02_avail_amt
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            int i = 1;
            pstmt.setString(i++,reorgMissModel.getReorgId());
            pstmt.setString(i++,reorgMissModel.getIssNo());
            pstmt.setString(i++,reorgMissModel.getDate());
            pstmt.setString(i++,reorgMissModel.getBillTo());
            pstmt.setString(i++,reorgMissModel.getInvNo());
            {
                Double v = reorgMissModel.getIssNet();
                if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
            }
            pstmt.setString(i++,reorgMissModel.getAssignBill());
            {
                Double v = reorgMissModel.getAvailAmt();
                if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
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
        return insertCount > 0 ? reorgMissModel : null ;
    }

    /**
     * 批次新增多筆 ReorgMiss 資料。
     * 
     * @param reorgMissModels 欲新增的 reorgMissModel 集合
     * @return 成功新增的筆數總和
     * @throws SQLException
     */
    public int batchInsert(Collection<ReorgMissModel> reorgMissModels) throws SQLException {

        // 批次送出上限
        int batchSize = 1000;
        int count = 0;

        if (reorgMissModels == null || reorgMissModels.isEmpty()) return 0;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append(" INSERT INTO ")
        .append(ReorgMiss.TBNAME)
        .append(" VALUES ( ")
        .append(" ? ").append(" , ")  // rm02_reorg_id
        .append(" ? ").append(" , ")  // rm02_iss_no
        .append(" ? ").append(" , ")  // rm02_date
        .append(" ? ").append(" , ")  // rm02_bill_to
        .append(" ? ").append(" , ")  // rm02_inv_no
        .append(" ? ").append(" , ")  // rm02_iss_net
        .append(" ? ").append(" , ")  // rm02_assign_bill
        .append(" ? ")                // rm02_avail_amt
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            for (ReorgMissModel reorgMissModel : reorgMissModels) {
                int i = 1;
                pstmt.setString(i++,reorgMissModel.getReorgId());
                pstmt.setString(i++,reorgMissModel.getIssNo());
                pstmt.setString(i++,reorgMissModel.getDate());
                pstmt.setString(i++,reorgMissModel.getBillTo());
                pstmt.setString(i++,reorgMissModel.getInvNo());
                {
                    Double v = reorgMissModel.getIssNet();
                    if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
                }
                pstmt.setString(i++,reorgMissModel.getAssignBill());
                {
                    Double v = reorgMissModel.getAvailAmt();
                    if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
                }
                pstmt.addBatch();

                count++;
                // 如果到了上限就先執行
                if (count % batchSize == 0) {
                    int[] results = pstmt.executeBatch();
                    for (int r : results) {
                        insertCount += (r >= 0 ? r : 1); // 計算每一筆受影響的行數
                    }
                    pstmt.clearBatch();
                }
            }
            // 剩下還沒執行的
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

