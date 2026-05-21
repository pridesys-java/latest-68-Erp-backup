package com.pridesyserp.kn.jpa.entity;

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
@Table(name = "GR_TNAJOB")
public class GrTnajob extends Model {

    @Id
    @Column(updatable = false)
    public Long TNAJOB_NO;

    @Column
    public String TNAJOB_ID;

    @Column
    public String TNA_JOB_NAME;

    @Column
    public Long JOB_DURATION;

    @Column
    public Long ORDER_NO;

    @Column
    public Long TNATEMPLATE_NO;

    @Column
    public Long GMT_QTY;

    @Column
    public Date SHIPMENT_DATE;

    @Column
    public Date START_DATE;

    @Column
    public Long JOB_STATUS_NO;

    @Column
    public String DESCR;

    @Column
    public String CALCULATION_TYPE;

    @Column
    public Long QTN_NO;

    @Column
    public Long AMENDMENT_NO;

    @Column
    public Date AMENDMENT_DATE;

    @Column
    public Long AMENDMENT_BY;

    @Column
    public Long APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public Long MERCHAN_USER_NO;

    @Column
    public Long BUYER_NO;

    @Column
    public Long BUYERDEPT_NO;

    @Column
    public Long ACC_HOLDER_NO;

    @Column
    public Long BUYERSEASON_NO;

    @Column
    public Long STATUS_NO;
    
    @Column
    public String PROCESS_TYPE;

    @Transient
    public List<GrTnajobdtl> GR_TNAJOBDTL;

    @Transient
    public List<GrTnajoborder> GR_TNAJOBORDER;

    //#IMPORT_SECTION#
}
