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
@Table(name = "HR_LOANADVREQ")
public class HrLoanAdvReqApplication extends Model {

    @Id
    @Column
    public Long LOANADVREQ_NO;

    @Column
    public String LOANADVREQ_ID;

    @Column
    public Date LOANADVREQ_DATE;

    @Column
    public Long EMP_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public String DESCR;

    @Column
    public Long ACT_LOANADVREQ_AMOUNT;

    @Column
    public String LOANADVREQ_STAT;

    @Column
    public Long STATUS_NO;

    @Column
    public Long NEXT_STATUS_NO;

    @Column
    public Long WITNESS1_EMP_NO;

    @Column
    public Long WITNESS1_EMP_CHECK;

    @Column
    public Date WITNESS1_EMP_CHECK_DATE;

    @Column
    public Long WITNESS2_EMP_NO;

    @Column
    public Long WITNESS2_EMP_CHECK;

    @Column
    public Date WITNESS2_EMP_CHECK_DATE;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Column
    public Long HOD_EMP_NO;

    @Column
    public Long GRANTOR_EMP_NO;

    @Column
    public Long GRANTOR_EMP_NO_CHECK;

    @Column
    public Date GRANTOR_EMP_NO_CHECK_DATE;

    @Column
    public Long HOD_EMP_NO_SUBMIT_CHECK;

    @Column
    public Date HOD_EMP_NO_SUBMIT_CHECK_DATE;

    @Column
    public Long LOANADVRULE_NO;

    @Column
    public String COMMITEE_ID;

    @Column
    public Date COMMITEE_DATE;

    @Column
    public String COMMITEE_NOTICE;

    @Column
    public String COMMITEE_DESCR;

    @Column
    public Long COMMITEE_SUBMIT;

    @Column
    public Long COMMITEE_SUBMITBY;

    @Column
    public Date COMMITEE_SUBMITDATE;

    @Column
    public Date COMMITEE_REPORTSUBMIT_DATE;

    @Column
    public Long COMMITEE_REJECT;

    @Column
    public Long COMMITEE_REJECTBY;

    @Column
    public Date COMMITEE_REJECTDATE;

    @Column
    public String STATUS_NAME;

    @Column
    public Long GRANTOR_CHECKED_EMP_NO;

    @Column
    public Long WITNESS1_CHECKED_EMP_NO;

    @Column
    public Long WITNESS2_CHECKED_EMP_NO;

    @Column
    public Long HOD_CHECKED_EMP_NO;

    @Column
    public String LOANADVREQ_FILE_NO;

    @Column
    public Long ACCOUNTS_CHECK;

    @Column
    public Date ACCOUNTS_CHECK_DATE;

    @Column
    public Long ACCOUNTS_CHECK_BY;

    @Column
    public Long COMMITMENT_SUBMIT;

    @Column
    public Long COMMITMENT_SUBMIT_BY;

    @Column
    public Date COMMITMENT_SUBMIT_DATE;

    @Column
    public Long SUGGESTED_AMT;

    @Column
    public Long PARTIAL_AMT;

    @Column
    public Long PARTIAL_PCT;

    @Column
    public Long REF_LOANADVREQ_NO;

    @Column
    public Long LOANADVREQ_COM_NO;

    @Column
    public Long MAX_AMT;

    @Column
    public Long SEQ_NO;

    @Column
    public Long LOAN_CATDTL_NO;

    @Column
    public String REL_STUDENT;

    @Column
    public String NAME_STUDENT;

    @Column
    public Date DOB_STUDENT;

    @Column
    public String REL_PATIENT;

    @Column
    public String NAME_PATIENT;

    @Column
    public Long AGE_PATIENT;

    @Column
    public String TYPE_DISEASE;

    @Column
    public String REL_MARRIAGEABLE;

    @Column
    public String NAME_MARRIAGEABLE;

    @Column
    public Long DOB_MARRIAGEABLE;

    @Column
    public Long HOD_EMP_NO_REJECT_CHECK;

    @Column
    public Date HOD_EMP_NO_REJECT_CHECK_DATE;

    @Column
    public String HOD_REJECT_NOTE;

}
