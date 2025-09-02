package com.weblink.dmp.dao.sdmis.entity;

@Entity
@Table(name = "reorg_diss")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReorgDissEntity {

    @Column(name = "rd02_reorg_id")
    private String reorgId;

    @Column(name = "rd02_iss_no")
    private String issNo;

    @Column(name = "rd02_item_no")
    private String itemNo;

    @Column(name = "rd02_up")
    private Double up;

    @Column(name = "rd02_qty")
    private Integer qty;

}
