package com.weblink.db.sdmis.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Collection;

import com.weblink.db.DataBase;
import com.weblink.db.sdmis.BasicDAO;
import com.weblink.db.sdmis.model.Rmam06Model; 
import com.weblink.db.sdmis.table.Rmam06; 
import com.weblink.util.LogUtility;

public class Rmam06DAO extends BasicDAO {

    public Rmam06DAO (DataBase db) { 
        this.db = db;
    }

    /**
     * 建立共用的 mapping 方法讓 {@code Rmam06Model} 及其子類別使用<br>
     * 將 {@link ResultSet} 中的資料對應至指定的 {@code Rmam06Model}。
     * <p>
     * 注意：此方法會修改傳入的 {@code model} 物件的屬性，
     * 呼叫者需確保 {@code rs} 的游標已定位到正確的列。
     * 
     * @param model
     * @param rs
     * @throws SQLException
     */
    public static void mapRowToRmam06Model(Rmam06Model model, ResultSet rs) throws SQLException {
        model.setId(rs.getInt(Rmam06.ID));
        model.setModel(rs.getString(Rmam06.MODEL));
        model.setPart(rs.getString(Rmam06.PART));
        model.setWiiItemno(rs.getString(Rmam06.WII_ITEMNO));
        model.setCrtDt(rs.getString(Rmam06.CRT_DT));
        model.setModDt(rs.getString(Rmam06.MOD_DT));
        model.setModUid(rs.getString(Rmam06.MOD_UID));
    }

    /**
     * 透過 {@link ResultSet} 建立一個新的 {@code Rmam06Model}。
     * <p>
     * 本方法僅處理 {@code Rmam06Model} 本身定義的欄位。
     * 若有 {@code Rmam06Model} 的子類別需要額外欄位，
     * 可以另外寫一個靜態方法呼叫並在裡面設定額外屬性。
     * 
     * @param rs
     * @return
     * @throws SQLException
     */
    public static Rmam06Model rowToRmam06Model(ResultSet rs) throws SQLException {
        Rmam06Model model = new Rmam06Model();
        mapRowToRmam06Model(model, rs);
        return model;
    }

    /**
     * 新增單筆 Rmam06 資料。
     * 
     * @param rmam06Model 欲新增的 Rmam06Model
     * @return 成功新增的 Rmam06Model；若失敗則回傳 null
     * @throws SQLException
     */
    public Rmam06Model insert(Rmam06Model rmam06Model) throws SQLException {

        if (rmam06Model == null ) return null;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append(" INSERT INTO ")
        .append(Rmam06.TBNAME)
        .append(" VALUES ( ")
        .append(" ? ").append(" , ")  // rmam06_id
        .append(" ? ").append(" , ")  // rmam06_model
        .append(" ? ").append(" , ")  // rmam06_part
        .append(" ? ").append(" , ")  // rmam06_wii_itemno
        .append(" ? ").append(" , ")  // rmam06_crt_dt
        .append(" ? ").append(" , ")  // rmam06_mod_dt
        .append(" ? ")                // rmam06_mod_uid
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            int i = 1;
            {
                Integer v = rmam06Model.getId();
                if (v == null) pstmt.setNull(i++, Types.INTEGER); else pstmt.setInt(i++, v);
            }
            pstmt.setString(i++,rmam06Model.getModel());
            pstmt.setString(i++,rmam06Model.getPart());
            pstmt.setString(i++,rmam06Model.getWiiItemno());
            pstmt.setString(i++,rmam06Model.getCrtDt());
            pstmt.setString(i++,rmam06Model.getModDt());
            pstmt.setString(i++,rmam06Model.getModUid());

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
        return insertCount > 0 ? rmam06Model : null ;
    }

    /**
     * 批次新增多筆 Rmam06 資料。
     * 
     * @param rmam06Models 欲新增的 rmam06Model 集合
     * @return 成功新增的筆數總和
     * @throws SQLException
     */
    public int batchInsert(Collection<Rmam06Model> rmam06Models) throws SQLException {
        if (rmam06Models == null || rmam06Models.isEmpty()) return 0;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append(" INSERT INTO ")
        .append(Rmam06.TBNAME)
        .append(" VALUES ( ")
        .append(" ? ").append(" , ")  // rmam06_id
        .append(" ? ").append(" , ")  // rmam06_model
        .append(" ? ").append(" , ")  // rmam06_part
        .append(" ? ").append(" , ")  // rmam06_wii_itemno
        .append(" ? ").append(" , ")  // rmam06_crt_dt
        .append(" ? ").append(" , ")  // rmam06_mod_dt
        .append(" ? ")                // rmam06_mod_uid
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            for (Rmam06Model rmam06Model : rmam06Models) {
                int i = 1;
                {
                    Integer v = rmam06Model.getId();
                    if (v == null) pstmt.setNull(i++, Types.INTEGER); else pstmt.setInt(i++, v);
                }
                pstmt.setString(i++,rmam06Model.getModel());
                pstmt.setString(i++,rmam06Model.getPart());
                pstmt.setString(i++,rmam06Model.getWiiItemno());
                pstmt.setString(i++,rmam06Model.getCrtDt());
                pstmt.setString(i++,rmam06Model.getModDt());
                pstmt.setString(i++,rmam06Model.getModUid());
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

