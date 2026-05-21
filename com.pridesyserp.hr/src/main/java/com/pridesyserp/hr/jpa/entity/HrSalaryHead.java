package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SALARY_HEAD")
public class HrSalaryHead extends Model {

    @Id
    @Column(updatable = false)
    public Long SL_NO;

    @Column
    public String MONTH_YEAR;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long ACC_NO;

    @Column
    public Double PROCESS_AMT;

    @Column
    public Double PAY_AMT;

    @Column
    public Double ACTUAL_AMT;

    @Column
    public Date SALSTART_DATE;

    @Column
    public Date SALEND_DATE;

    @Column
    public Long V_NO;

    @Column
    public Date POST_DATE;

    @Column
    public Long POST_FLAG;

    @Column
    public String DR_CR_TYPE;

    @Column
    public Long PROVISION_ACC_NO;

    @Column
    public Long PAYMENT_ACC_NO;

    @Column
    public Long COST_NO;

    @Column
    public Long BA_NO;

    @Column
    public String DESCR;

    @Column
    public Double CR;

    @Column
    public Double DR;

    @Column
    public Date TRAN_DATE;

    @Column
    public Long PROCESS_NO;

    @Column
    public String CHEQUE_NO;

    @Column
    public Date CHEQUE_DATE;

    @Column
    public String BANK_NAME;

    @Column
    public String BANK_ACCNO;

    @Column
    public String CHK_REC_NO;

    @Column
    public Date CHK_REC_DATE;

    @Column
    public Date CHK_DEP_DATE;

    @Column
    public Date CHK_VOID_DATE;

    @Column
    public String CHK_DESCRIPTION;

    @Column
    public Long REF_NO;

    @Transient
    public String COST_NAME;
    @Transient
    public String BA_NAME;

    @Transient
    public String ACC_NAME;

    @Transient
    public String PROVISION_ACC_NAME;
    @Transient
    public String PAYMENT_ACC_NAME;
  

}
