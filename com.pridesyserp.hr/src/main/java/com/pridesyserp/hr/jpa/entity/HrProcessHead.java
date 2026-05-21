package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_PROCESS_HEAD")
public class HrProcessHead extends Model {

    @Id
    @Column(updatable = false)
    public Long PROCESS_NO;

    @Column
    public Long BU_NO;

    @Column
    public String MONTH_YEAR;

    @Column
    public Long JOBTYPE_NO;

    @Column
    public Long HR_TYPE_NO;

    @Column
    public Date POST_DATE;

    @Column
    public Long POST_FLAG;

    @Column
    public Long V_NO;

    @Column
    public Date P_POST_DATE;

    @Column
    public String PROVISION_DESC;

    @Column
    public String PAYMENT_DESC;

    @Column
    public Double PAYABLE_AMT;

    @Column
    public Double TOTAL_PAYABLE_AMT;

    @Column
    public Double NET_GROSS_SALARY;

    @Column
    public Long EFFECTED_EMP;

    @Column
    public Long TOTAL_PAYABLE_EMP;

    @Column
    public Long PROVISION_VNO;

    @Column
    public Long PAY_VTYPE_NO;

    @Column
    public Date PAY_POST_DATE;

    @Column
    public Long PAY_POST_FLAG;

    @Column
    public Long BANKDTL_NO;

    @Transient
    public List<HrSalaryHead> DTL_LIST;

    @Transient
    public String DR_CR_TYPE;
    @Transient
    public String PAYMENT_ACC_NAME;
    @Transient
    public String PAYMENT_ACC_NO;

    @Transient
    public Date ST_DATE;
    @Transient
    public Date END_DATE;

    @Transient
    public Long COMPANY_NO;

    @Transient
    public String VOUCHER_TYPE;
    @Transient
    public String TYPE_NAME;

    @Transient
    public String JOB_TYPE;
    @Transient
    public String BRANCH_NAME;

    @Transient
    public String BU_NAME;
    @Transient
    public String HR_PROCESS_HEAD;
    @Transient
    public String V_ID;
    @Transient
    public String PROVISION_VID;
    @Transient
    public String HR_TYPE;
    @Transient
    public String COMPANY_ALIAS;
 

}
