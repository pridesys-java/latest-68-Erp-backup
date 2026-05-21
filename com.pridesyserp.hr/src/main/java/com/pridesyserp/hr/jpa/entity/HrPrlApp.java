package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Asif Ahmed on April 05, 2022 and modified on August 30, 2022
 */
@Entity
@Table(name = "HR_PRL_APP")
public class HrPrlApp extends Model {

    @Id
    @Column(updatable = false)
    public Long PRL_APP_NO;

    @Column
    public String PRL_APP_ID;

    @Column
    public Long EMP_NO;

    @Column
    public Date APP_DATE;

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
    public String PRL_APP_STAT;

    @Column
    public Long STATUS_NO;

    @Column
    public Long NEXT_STATUS_NO;

    @Column
    public String STATUS_NAME;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Column
    public Long PRL_COM_NO;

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
    public Long PER_INFO_APPROVE_FLAG;

    @Column
    public Long PER_INFO_APPROVE_BY;

    @Column
    public Date PER_INFO_APPROVE_DATE;

    @Column
    public Long DIS_ACT_APPROVE_FLAG;

    @Column
    public Long DIS_ACT_APPROVE_BY;

    @Column
    public Date DIS_ACT_APPROVE_DATE;

    @Column
    public Long ACK_EMP_CHECK;

    @Column
    public Long ACK_EMP_NO;

    @Column
    public Date ACK_CHECK_DATE;

    @Column
    public Long AUDIT_APPROVE_FLAG;

    @Column
    public Long AUDIT_APPROVE_BY;

    @Column
    public Date AUDIT_APPROVE_DATE;

    @Column
    public Long PER_INFO_STATUS_NO;

    @Column
    public Long PER_INFO_NEXT_STATUS_NO;

    @Column
    public Long DIS_ACT_STATUS_NO;

    @Column
    public Long DIS_ACT_NEXT_STATUS_NO;

    @Column
    public Long AUDIT_APPROVE_STATUS_NO;

    @Column
    public Long AUDIT_APPROVE_NEXT_STATUS_NO;

    @Column
    public Long PER_INFO_REJECT_FLAG;

    @Column
    public Long PER_INFO_REJECT_BY;

    @Column
    public Long DIS_ACT_REJECT_FLAG;

    @Column
    public Long DIS_ACT_REJECT_BY;

    @Column
    public Long ACK_EMP_REJECT_FLAG;

    @Column
    public Long ACK_EMP_REJECT_BY;

    @Column
    public Long AUDIT_REJECT_FLAG;

    @Column
    public Long AUDIT_REJECT_BY;

    @Column
    public Long VARIFICATION_REJECT_FLAG;

    @Column
    public Long VARIFICATION_REJECT_BY;

    @Column
    public Long EL_AMT;

    @Column
    public Long EL_OPEN_DAY;

    @Column
    public Long EL_EARN_DAY;

    @Column
    public Long EL_ENJOY_DAY;

    @Column
    public Long EL_CLOSE_DAY;

    @Column
    public Long EL_BALANCE_DAY;

    @Column
    public Long EL_PRL_DED_DAY;

    @Column
    public Long EL_PER_DAY_BASIC;

    @Column
    public Long PF_AMT;

    @Column
    public Long PF_PERIOD_NO;

    @Column
    public Long PF_CLOSING_PRINCIPAL;

    @Column
    public Long PF_CLOSING_INTEREST;

    @Column
    public Long PF_OPENING_PRINCIPAL;

    @Column
    public Long PF_FUND_AMT;

    @Column
    public Long PF_COLLECTION_AMT;

    @Column
    public Long PF_PAID_PRINCIPAL;

    @Column
    public Long PF_OPENING_INTEREST;

    @Column
    public Long PF_LOAN_AMT;

    @Column
    public Long PF_INTEREST;

    @Column
    public Long PF_PAID_INTEREST;

    @Column
    public String PER_INFO_APPROVE_COMMENT;

    @Column
    public String DIS_ACT_APPROVE_COMMENT;

    @Column
    public Date JOIN_DATE;

    @Column
    public Date DOB;

    @Column
    public String TIN_NO;

    @Column
    public String NID;

    @Column
    public Long SUBMIT_BY;

    @Column
    public Date SUBMIT_DATE;

    @Column
    public Long SUBMIT_FLAG;

    @Column
    public Long LOGIN_OTP_NO;

    @Column
    public Date PRL_EFFECT_DATE;

    @Column
    public Long EL_ENCASH_DAY;

    @Column
    public Date EL_DATE;

    @Column
    public Long EL_PER_DAY_BASIC_INC;

    @Column
    public Long EL_AMT_INC;

    @Column
    public Long EL_AMT_CHK;

    @Column
    public Long EL_AMT_INC_CHK;

    @Column
    public String HOD_EMP_NO_SUBMIT_COMMENT;

    @Column
    public String VARIFICATION_SUBMIT_COMMENT;

    @Column
    public String COMMITTEE_SUBREJ_COMMENTS;

    //#IMPORT_SECTION#
}
