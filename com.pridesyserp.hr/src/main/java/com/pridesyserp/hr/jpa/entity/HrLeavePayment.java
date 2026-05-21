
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
@Table(name = "HR_LEAVE_PAYMENT")
public class HrLeavePayment extends Model{
    
    @Id
    @Column(updatable = false)
    public Long LEAVE_PAYMENT_NO;

    @Column
    public Date SALSTART_DATE;

    @Column
    public Date SALEND_DATE;

    @Column
    public Long EMP_NO;

    @Column
    public Long LEAVETRAN_NO;

    @Column
    public Date TRAN_DATE;

    @Column
    public Long AMT;

    @Column
    public Long PAID_FLAG;

    @Column
    public Long PER_DAY_SALARY;

    @Column
    public Long PAID_AMT;

    @Column
    public Long NO_OF_INSTALLMENT;

    @Column
    public String DESCR;

    @Column
    public String PAYMENT_MODE;

    @Column
    public Long CASH_AMT;

    @Column
    public Long CHEQUE_AMT;

    @Column
    public Long PAYABLE_AMT_CASH;

    @Column
    public Long PAYABLE_AMT_CHECK;

    @Column
    public Long TOT_PREV_MONTH;

    @Column
    public Long DIV_FACTOR_AMT;

    @Column
    public Long MULTI_FACTOR_AMT;

    @Column
    public Long DED_FACTOR_AMT;

    @Column
    public Long LEAVE_NO;

    @Column
    public Long PRESENT_DAY;

    @Transient
    public List<HrLeavePaymentDtl> HrLeavePaymentDtl;
    
    @Transient
    public List<HrLeavePaymentOnMonth> HrLeavePaymentOnMonth;
        
    @Transient
    public List<HrLeaveElementAmount> HrLeaveElementAmount;
        
    @Transient
    public String P_OUT_CODE;
        
    @Transient
    public String P_OUT_MSG;

    @Transient
    public Date LEAVE_STDATE;

    @Transient
    public Date LEAVE_ENDDATE;
    
}
