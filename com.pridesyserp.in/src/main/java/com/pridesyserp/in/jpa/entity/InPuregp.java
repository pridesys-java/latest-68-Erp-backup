package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_PUREGP")
public class InPuregp extends Model {

    @Id
    @Column(updatable = false)
    public Long PEGP_NO;

    @TableId
    @Column(updatable = false)
    public String PEGP_ID;
//    @Column
//    public String PEGP_ID;

    @Column
    public Date PEGP_DATE;

    @Column
    public Long PREQ_NO;

    @Column
    public String DESCRIPTION;

    @Column
    public Long EGP_STAT;

    @Transient
    public String PREQ_ID;

    @Transient
    public List<InPuregpdtl> DTL_LIST;

    @Transient
    public String PRIORITY_LEVEL;

    @Transient
    public String REQ_BY_NAME;

    @Transient
    public String CREATE_BY_NAME;

    @Transient
    public String ALLOCATED_BUDGET;

    @Transient
    public Date APPROVE_DATE;

    @Transient
    public String ITEM_NAME;

    @Transient
    public Double APPROVED_QTY;

    @Transient
    public String BU_NAME;

    @Transient
    public Date PREQ_DATE;

}
