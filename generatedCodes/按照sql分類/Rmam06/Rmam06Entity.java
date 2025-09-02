package com.weblink.dmp.dao.sdmis.entity;

@Entity
@Table(name = "rmam06")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Rmam06Entity {

    @Column(name = "rmam06_id")
    private Integer id;

    @Column(name = "rmam06_model")
    private String model;

    @Column(name = "rmam06_part")
    private String part;

    @Column(name = "rmam06_wii_itemno")
    private String wiiItemno;

    @Column(name = "rmam06_crt_dt")
    private LocalDate crtDt;

    @Column(name = "rmam06_mod_dt")
    private LocalDate modDt;

    @Column(name = "rmam06_mod_uid")
    private String modUid;

}
