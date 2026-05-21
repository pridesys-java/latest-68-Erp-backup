package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Asif Ahmed on April 18, 2022
 */
@Entity
@Table(name = "HR_PENSION")
public class HrPension extends Model {

    @Id
    @Column(updatable = false)
    public Long PENSION_NO;

    @Column
    public String PENSION_ID;

    @Column
    public Date PENSION_DATE;

    @Column
    public String PENSION_FILE_NO;

    @Column
    public Date PENSION_EFFECT_DATE;

    @Column
    public Long PRL_APP_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String DESCR;

    @Column
    public String PENSION_STAT;

    @Column
    public Long STATUS_NO;

    @Column
    public Long NEXT_STATUS_NO;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Column
    public Long EL_ENCHASHMENT_AMOUNT;

    @Column
    public Long GPF_ENCHASHMENT_AMOUNT;

    @Column
    public String PHONE_HOME;

    @Column
    public Long PRL_TRAN_NO;

    @Column
    public Long PENSION_COM_NO;

    @Column
    public Long HOD_EMP_NO;

    @Column
    public Long HOD_EMP_NO_SUBMIT_CHECK;

    @Column
    public Date HOD_EMP_NO_SUBMIT_CHECK_DATE;

    @Column
    public Long HOD_CHECKED_EMP_NO;

    @Column
    public Long VARIFICATION_EMP_NO;

    @Column
    public Long VARIFICATION_EMP_CHECK;

    @Column
    public Date VARIFICATION_EMP_CHECK_DATE;

    @Column
    public Long VARIFICATION_CHECKED_EMP_NO;

    @Column
    public Long VARIFICATION_REJECT_FLAG;

    @Column
    public Long VARIFICATION_REJECT_BY;

    @Column
    public Long DCCH_APPROVE_FLAG;

    @Column
    public Long DCCH_APPROVE_BY;

    @Column
    public Date DCCH_APPROVE_DATE;

    @Column
    public Long DCCH_STATUS_NO;

    @Column
    public Long DCCH_NEXT_STATUS_NO;

    @Column
    public Long DCCH_REJECT_FLAG;

    @Column
    public Long DCCH_REJECT_BY;

    @Column
    public Long ACC_APPROVE_FLAG;

    @Column
    public Long ACC_APPROVE_BY;

    @Column
    public Date ACC_APPROVE_DATE;

    @Column
    public Long ACC_STATUS_NO;

    @Column
    public Long ACC_NEXT_STATUS_NO;

    @Column
    public Long ACC_REJECT_FLAG;

    @Column
    public Long ACC_REJECT_BY;

    @Column
    public Long ACK_EMP_CHECK;

    @Column
    public Long ACK_EMP_NO;

    @Column
    public Date ACK_CHECK_DATE;

    @Column
    public Long ACK_EMP_REJECT_FLAG;

    @Column
    public Long ACK_EMP_REJECT_BY;

    @Column
    public Long AUDIT_APPROVE_FLAG;

    @Column
    public Long AUDIT_APPROVE_BY;

    @Column
    public Date AUDIT_APPROVE_DATE;

    @Column
    public Long AUDIT_REJECT_FLAG;

    @Column
    public Long AUDIT_REJECT_BY;

    @Column
    public String COMMITEE_DESCR;

    @Column
    public Long COMMITEE_SUBMIT;

    @Column
    public Long COMMITEE_SUBMITBY;

    @Column
    public Date COMMITEE_SUBMITDATE;

    @Column
    public Long COMMITEE_REJECT;

    @Column
    public Long COMMITEE_REJECTBY;

    @Column
    public Date COMMITEE_REJECTDATE;

    @Column
    public String STATUS_NAME;

    @Column
    public Long AUDIT_STATUS_NO;

    @Column
    public Long AUDIT_NEXT_STATUS_NO;

    @Column
    public Long CURR_BASIC;

    @Column
    public Long BASIC_PCT;

    @Column
    public Long BASIC_RATE;

    @Column
    public Long DISBURSEMENT_BASIC;

    @Column
    public Long MONTHLY_PENSION_AMT;

    @Column
    public Long INSTALLMENT_AMT_1;

    @Column
    public Long INSTALLMENT_AMT_2;

    @Column
    public Long SAL_AMT;

    @Column
    public Long EL_AMT;

    @Column
    public Long TOT_PRINCIPAL_AMT;

    @Column
    public Long TOT_INTEREST_AMT;

    @Column
    public Long NET_AMT;

    @Column
    public Long PF_AMT;

    @Column
    public Long PAID_FLAG;

    @Column
    public Date PAYMENT_DATE;

    @Column
    public String MEMO_NO;

    @Column
    public Date MEMO_DATE;

    @Column
    public String PRL_APP_ID;

    @Column
    public String PRL_FILE_NO;

    @Column
    public Date PRL_APP_DATE;

    @Column
    public Date PRL_EFFECT_DATE;

    @Column
    public String PRL_ORDER_ID;

    @Column
    public Date PRL_ORDER_DATE;

    @Column
    public Long MANUAL_FLAG;

    @Column
    public Long APP_PROCESSTYPE_NO;

    @Transient
    public List<HrPensionNominee> NOMINEE_LIST;

    @Transient
    public List<HrPensionNominee> HR_PENSION_NOMINEE;

    //#IMPORT_SECTION#
}
