package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_PURAPPROVAL")
public class InPurapproval extends Model {

    @Id
    @Column(updatable = false)
    public Long APPROVAL_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String APRV_FLAG;

    @Column
    public String DESCR;

    @Column
    public Long PREQ_NO;

    @Column
    public Date APPROVE_DATE;

    @Column
    public Long APP_NO;

    @Column
    public Long LEVEL_SEQ;

    @Column
    public String REPORT_LEVEL_NAME;

    @Column
    public String DIRECT_FLAG;

    @Column
    public Double STATUS_NO;

    @Column
    public String NAME;

    @Column
    public Long APPSET_NO;

    @Transient
    public String REMARKS;

    @Transient
    public String PAYMENT_MODE;

    @Transient
    public Long BU_NO;

    @Transient
    public String SUBMENU_ID;

    @Transient
    public String APP_PROCESSTYPE_NO;

    @Transient
    public Date EFFECT_DATE;

}
