package com.weblink.dmp.dao.sdmis.entity;

@Entity
@Table(name = "reorg_miss")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReorgMissEntity {

    @Column(name = "rm02_reorg_id")
    private String reorgId;

    @Column(name = "rm02_iss_no")
    private String issNo;

    @Column(name = "rm02_date")
    private LocalDate date;

    @Column(name = "rm02_bill_to")
    private String billTo;

    @Column(name = "rm02_inv_no")
    private String invNo;

    @Column(name = "rm02_iss_net")
    private Double issNet;

    @Column(name = "rm02_assign_bill")
    private String assignBill;

    @Column(name = "rm02_avail_amt")
    private Double availAmt;

}
