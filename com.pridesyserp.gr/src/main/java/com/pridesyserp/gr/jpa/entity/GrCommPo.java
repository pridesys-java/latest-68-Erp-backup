package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_COMM_PO")
public class GrCommPo extends Model {

    @Id
    @Column(updatable = false)
    public Long COMM_PO_NO;

    @Column
    public String COMM_PO_ID;

    @Column
    public Long RATE;

    @Column
    public Long PO_QTY;

    @Column
    public Date DEL_DATE;

    @Column
    public Long SETTLE_FLAG;

    @Column
    public Long ORDER_NO;

    @Column
    public String PO_DESC;

    @Column
    public Long DELMODE_NO;

    @Column
    public Long ORDERPI_NO;

    @Transient
    public List<GrCommPodtl> GR_COMM_PODTL;

    //#IMPORT_SECTION#
}
