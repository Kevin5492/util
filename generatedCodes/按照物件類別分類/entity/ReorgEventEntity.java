package com.weblink.dmp.dao.sdmis.entity;

@Entity
@Table(name = "reorg_event")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReorgEventEntity {

    @Column(name = "reorg_id")
    private String id;

    @Column(name = "reorg_date")
    private LocalDate date;

    @Column(name = "reorg_crt_user")
    private String crtUser;

    @Column(name = "reorg_crt_date")
    private LocalDate crtDate;

    @Column(name = "reorg_status")
    private String status;

    @Column(name = "reorg_close_date")
    private LocalDate closeDate;

}
