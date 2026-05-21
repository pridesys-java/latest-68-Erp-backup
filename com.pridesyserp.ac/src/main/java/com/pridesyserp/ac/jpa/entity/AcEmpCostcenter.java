package com.pridesyserp.ac.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.sql.Date;
@Entity
@Table(name = "AC_EMP_COSTCENTER")
public class AcEmpCostcenter extends com.pridesyserp.core.model.Model {

    @Id
    @Column(updatable = false)
    public Long EMP_COST_NO;

    @Column
    public Long COST_NO_PARENT;

    @Column
    public Long EMP_NO;

    @Column
    public String COST_NAME;

    @Column
    public String DESCR;

    @Column
    public Long INACTIVE_STAT;

    @Column
    public Long OPER_NO;

    @Column
    public Long PP_FLAG;

    @Column
    public Long RECURRING_FLAG;

    @Column
    public Date PP_DATE;

    @Column
    public Long COST_SALESCONTRACT_NO;

    @Column
    public Long ACC_NO;

    @Column
    public Long COST_NO;

    @Transient
    public String EMP_ID;
    @Transient
    public String EMP_NAME;

    @Transient
    public String JOBTITLE;

    @Transient
    public String BU_NAME;
    @Transient
    public String COMPANY_NAME;

    @Transient
    public Long COMPANY_NO;

    @Transient
    public String ACC_NAME;
//
//    @Transient
//    public Long SQL_STATE;

}
