package com.weblink.dmp.dao.sdmis.entity;

@Entity
@Table(name = "reorg_basic_cust")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReorgBasicCustEntity {

    @Column(name = "rbc_bill_to")
    private String billTo;

    @Column(name = "rbc_cust_type")
    private String custType;

}
