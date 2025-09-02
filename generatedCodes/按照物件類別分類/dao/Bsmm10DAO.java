package com.weblink.db.sdmis.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Collection;

import com.weblink.db.DataBase;
import com.weblink.db.sdmis.BasicDAO;
import com.weblink.db.sdmis.model.Bsmm10Model; 
import com.weblink.db.sdmis.table.Bsmm10; 
import com.weblink.util.LogUtility;

public class Bsmm10DAO extends BasicDAO {

    public Bsmm10DAO (DataBase db) { 
        this.db = db;
    }

    /**
     * 透過 {@link ResultSet} 建立一個新的 {@code Bsmm10Model}。
     * <p>
     * 本方法僅處理 {@code Bsmm10Model} 本身定義的欄位。
     * 若有 {@code Bsmm10Model} 的子類別需要額外欄位，
     * 可以另外寫一個靜態方法呼叫並在裡面設定額外屬性。
     * 
     * @param rs
     * @return
     * @throws SQLException
     */
    public static Bsmm10Model rowToBsmm10Model(ResultSet rs) throws SQLException {
        Bsmm10Model model = new Bsmm10Model();
        mapRowToBsmm10Model(model, rs);
        return model;
    }

    /**
     * 建立共用的 mapping 方法讓 {@code Bsmm10Model} 及其子類別使用<br>
     * 將 {@link ResultSet} 中的資料對應至指定的 {@code Bsmm10Model}。
     * <p>
     * 注意：此方法會修改傳入的 {@code model} 物件的屬性，
     * 呼叫者需確保 {@code rs} 的游標已定位到正確的列。
     * 
     * @param model
     * @param rs
     * @throws SQLException
     */
    public static void mapRowToBsmm10Model(Bsmm10Model model, ResultSet rs) throws SQLException {
        model.setItemNo(rs.getString(Bsmm10.ITEM_NO));
        model.setBegDate(rs.getString(Bsmm10.BEG_DATE));
        model.setEndDate(rs.getString(Bsmm10.END_DATE));
        model.setCo(rs.getString(Bsmm10.CO));
        model.setCostLoc(rs.getString(Bsmm10.COST_LOC));
        model.setInclTax(rs.getString(Bsmm10.INCL_TAX));
        model.setVolDsnt(rs.getString(Bsmm10.VOL_DSNT));
        model.setUsrUp(rs.getDouble(Bsmm10.USR_UP));
        model.setMaxUp(rs.getDouble(Bsmm10.MAX_UP));
        model.setMinUp(rs.getDouble(Bsmm10.MIN_UP));
        model.setBtmUp(rs.getDouble(Bsmm10.BTM_UP));
        model.setWebUp(rs.getDouble(Bsmm10.WEB_UP));
        model.setCttUp(rs.getDouble(Bsmm10.CTT_UP));
        model.setDlyCost(rs.getDouble(Bsmm10.DLY_COST));
        model.setStatus(rs.getString(Bsmm10.STATUS));
        model.setChkFlag(rs.getString(Bsmm10.CHK_FLAG));
        model.setModDate(rs.getString(Bsmm10.MOD_DATE));
        model.setModTime(rs.getString(Bsmm10.MOD_TIME));
        model.setModUser(rs.getString(Bsmm10.MOD_USER));
        model.setRemark(rs.getString(Bsmm10.REMARK));
        model.setDsShow(rs.getString(Bsmm10.DS_SHOW));
    }

    /**
     * 新增單筆 Bsmm10 資料。
     * 
     * @param bsmm10Model 欲新增的 bsmm10Model 
     * @return 成功新增的 bsmm10Model
      * @throws SQLException
     */
    public Bsmm10Model insert( Bsmm10Model bsmm10Model ) throws SQLException {

        if (bsmm10Model == null ) return null;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append("INSERT INTO")
        .append(Bsmm10.TBNAME)
        .append("VALUES ( ")
        .append(" ? ").append(" , ")  // bsmm10_item_no
        .append(" ? ").append(" , ")  // bsmm10_beg_date
        .append(" ? ").append(" , ")  // bsmm10_end_date
        .append(" ? ").append(" , ")  // bsmm10_co
        .append(" ? ").append(" , ")  // bsmm10_cost_loc
        .append(" ? ").append(" , ")  // bsmm10_incl_tax
        .append(" ? ").append(" , ")  // bsmm10_vol_dsnt
        .append(" ? ").append(" , ")  // bsmm10_usr_up
        .append(" ? ").append(" , ")  // bsmm10_max_up
        .append(" ? ").append(" , ")  // bsmm10_min_up
        .append(" ? ").append(" , ")  // bsmm10_btm_up
        .append(" ? ").append(" , ")  // bsmm10_web_up
        .append(" ? ").append(" , ")  // bsmm10_ctt_up
        .append(" ? ").append(" , ")  // bsmm10_dly_cost
        .append(" ? ").append(" , ")  // bsmm10_status
        .append(" ? ").append(" , ")  // bsmm10_chk_flag
        .append(" ? ").append(" , ")  // bsmm10_mod_date
        .append(" ? ").append(" , ")  // bsmm10_mod_time
        .append(" ? ").append(" , ")  // bsmm10_mod_user
        .append(" ? ").append(" , ")  // bsmm10_remark
        .append(" ? ")                // bsmm10_ds_show
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            {
                String v = bsmm10Model.getItemNo();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                String v = bsmm10Model.getBegDate();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                String v = bsmm10Model.getEndDate();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                String v = bsmm10Model.getCo();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                String v = bsmm10Model.getCostLoc();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                String v = bsmm10Model.getInclTax();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                String v = bsmm10Model.getVolDsnt();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                Double v = bsmm10Model.getUsrUp();
                if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
            }
            {
                Double v = bsmm10Model.getMaxUp();
                if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
            }
            {
                Double v = bsmm10Model.getMinUp();
                if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
            }
            {
                Double v = bsmm10Model.getBtmUp();
                if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
            }
            {
                Double v = bsmm10Model.getWebUp();
                if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
            }
            {
                Double v = bsmm10Model.getCttUp();
                if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
            }
            {
                Double v = bsmm10Model.getDlyCost();
                if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
            }
            {
                String v = bsmm10Model.getStatus();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                String v = bsmm10Model.getChkFlag();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                String v = bsmm10Model.getModDate();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                String v = bsmm10Model.getModTime();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                String v = bsmm10Model.getModUser();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                String v = bsmm10Model.getRemark();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }
            {
                String v = bsmm10Model.getDsShow();
                if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
            }

            pstmt.executeUpdate();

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
        return insertCount > 0 ?bsmm10Model : null ;
    }

    /**
     * 批次新增多筆 Bsmm10 資料。
     * 
     * @param bsmm10Models 欲新增的 bsmm10Model 集合
     * @return 成功新增的筆數總和
     * @throws SQLException
     */
    public int batchInsert(Collection<Bsmm10Model> bsmm10Models) throws SQLException {
        if (bsmm10Models == null || bsmm10Models.isEmpty()) return 0;

        int insertCount = 0;
        Connection conn = null;
        PreparedStatement pstmt = null;
        StringBuffer sql = new  StringBuffer();
        sql.append("INSERT INTO")
        .append(Bsmm10.TBNAME)
        .append("VALUES ( ")
        .append(" ? ").append(" , ")  // bsmm10_item_no
        .append(" ? ").append(" , ")  // bsmm10_beg_date
        .append(" ? ").append(" , ")  // bsmm10_end_date
        .append(" ? ").append(" , ")  // bsmm10_co
        .append(" ? ").append(" , ")  // bsmm10_cost_loc
        .append(" ? ").append(" , ")  // bsmm10_incl_tax
        .append(" ? ").append(" , ")  // bsmm10_vol_dsnt
        .append(" ? ").append(" , ")  // bsmm10_usr_up
        .append(" ? ").append(" , ")  // bsmm10_max_up
        .append(" ? ").append(" , ")  // bsmm10_min_up
        .append(" ? ").append(" , ")  // bsmm10_btm_up
        .append(" ? ").append(" , ")  // bsmm10_web_up
        .append(" ? ").append(" , ")  // bsmm10_ctt_up
        .append(" ? ").append(" , ")  // bsmm10_dly_cost
        .append(" ? ").append(" , ")  // bsmm10_status
        .append(" ? ").append(" , ")  // bsmm10_chk_flag
        .append(" ? ").append(" , ")  // bsmm10_mod_date
        .append(" ? ").append(" , ")  // bsmm10_mod_time
        .append(" ? ").append(" , ")  // bsmm10_mod_user
        .append(" ? ").append(" , ")  // bsmm10_remark
        .append(" ? ")                // bsmm10_ds_show
        .append(" ) ");

        System.out.println("sql: "+sql);

        try {
            conn = getConnection();
            pstmt = conn.prepareStatement(sql.toString());
            for (Bsmm10Model bsmm10Model : bsmm10Models) {
                int i = 1;
                {
                    String v = bsmm10Model.getItemNo();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    String v = bsmm10Model.getBegDate();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    String v = bsmm10Model.getEndDate();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    String v = bsmm10Model.getCo();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    String v = bsmm10Model.getCostLoc();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    String v = bsmm10Model.getInclTax();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    String v = bsmm10Model.getVolDsnt();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    Double v = bsmm10Model.getUsrUp();
                    if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
                }
                {
                    Double v = bsmm10Model.getMaxUp();
                    if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
                }
                {
                    Double v = bsmm10Model.getMinUp();
                    if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
                }
                {
                    Double v = bsmm10Model.getBtmUp();
                    if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
                }
                {
                    Double v = bsmm10Model.getWebUp();
                    if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
                }
                {
                    Double v = bsmm10Model.getCttUp();
                    if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
                }
                {
                    Double v = bsmm10Model.getDlyCost();
                    if (v == null) pstmt.setNull(i++, Types.DOUBLE); else pstmt.setDouble(i++, v);
                }
                {
                    String v = bsmm10Model.getStatus();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    String v = bsmm10Model.getChkFlag();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    String v = bsmm10Model.getModDate();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    String v = bsmm10Model.getModTime();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    String v = bsmm10Model.getModUser();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    String v = bsmm10Model.getRemark();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
                }
                {
                    String v = bsmm10Model.getDsShow();
                    if (v == null) pstmt.setNull(i++, Types.VARCHAR); else pstmt.setString(i++, v);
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

