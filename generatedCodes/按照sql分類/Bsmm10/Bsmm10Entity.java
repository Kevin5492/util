package com.weblink.dmp.dao.sdmis.entity;

@Entity
@Table(name = "bsmm10")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Bsmm10Entity {

    @Column(name = "bsmm10_item_no")
    private String itemNo;

    @Column(name = "bsmm10_beg_date")
    private LocalDate begDate;

    @Column(name = "bsmm10_end_date")
    private LocalDate endDate;

    @Column(name = "bsmm10_co")
    private String co;

    @Column(name = "bsmm10_cost_loc")
    private String costLoc;

    @Column(name = "bsmm10_incl_tax")
    private String inclTax;

    @Column(name = "bsmm10_vol_dsnt")
    private String volDsnt;

    @Column(name = "bsmm10_usr_up")
    private Double usrUp;

    @Column(name = "bsmm10_max_up")
    private Double maxUp;

    @Column(name = "bsmm10_min_up")
    private Double minUp;

    @Column(name = "bsmm10_btm_up")
    private Double btmUp;

    @Column(name = "bsmm10_web_up")
    private Double webUp;

    @Column(name = "bsmm10_ctt_up")
    private Double cttUp;

    @Column(name = "bsmm10_dly_cost")
    private Double dlyCost;

    @Column(name = "bsmm10_status")
    private String status;

    @Column(name = "bsmm10_chk_flag")
    private String chkFlag;

    @Column(name = "bsmm10_mod_date")
    private LocalDate modDate;

    @Column(name = "bsmm10_mod_time")
    private String modTime;

    @Column(name = "bsmm10_mod_user")
    private String modUser;

    @Column(name = "bsmm10_remark")
    private String remark;

    @Column(name = "bsmm10_ds_show")
    private String dsShow;

}
