package com.weblink.dmp.dao.sdmis.entity;

@Entity
@Table(name = "reorg_item_cust")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReorgItemCustEntity {

    @Column(name = "ric_id")
    private String id;

    @Column(name = "ric_item_no")
    private String itemNo;

    @Column(name = "ric_bill_to")
    private String billTo;

    @Column(name = "ric_cust_type")
    private String custType;

}
