package com.weblink.dmp.dao.sdmis.entity;

@Entity
@Table(name = "reorg_item")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReorgItemEntity {

    @Column(name = "reitem_id")
    private String id;

    @Column(name = "reitem_item_no")
    private String itemNo;

    @Column(name = "reitem_min_up")
    private Double minUp;

    @Column(name = "reitem_qty")
    private Integer qty;

    @Column(name = "reitem_assign_qty")
    private Integer assignQty;

    @Column(name = "reitem_vdr_sku")
    private String vdrSku;

}
