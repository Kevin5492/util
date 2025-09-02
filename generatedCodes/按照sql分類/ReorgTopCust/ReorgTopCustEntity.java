package com.weblink.dmp.dao.sdmis.entity;

@Entity
@Table(name = "reorg_top_cust")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReorgTopCustEntity {

    @Column(name = "rtc_id")
    private String id;

    @Column(name = "rtc_bill_to")
    private String billTo;

    @Column(name = "rtc_top_seq")
    private Integer topSeq;

}
