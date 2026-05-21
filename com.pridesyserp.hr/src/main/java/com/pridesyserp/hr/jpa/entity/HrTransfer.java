package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import static java.sql.Types.DATE;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_TRANSFER")
public class HrTransfer extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long TRANSFER_NO;

	@Column
	public Long EMP_NO;

	@Column
	public Long OLDJOBTITLE;

	@Column
	public Long NEWJOBTITLE;

	@Column
	public Long OLD_BUNO;

	@Column
	public Long NEW_BUNO;

	@Column
	public String TRANSFER_TYPE;

	@Column
	public Date TRANSFER_DATE;

	@Column
	public Double NEW_BASIC;

	@Column
	public Double OLD_BASIC;

	@Column
	public String REMARKS;

	@Column
	public Date OLD_JOBTITLE_DATE;

	@Column
	public Long APPROVED_BY;

	@Column
	public Long OLD_DEFAULT_SHIFT_NO;

	@Column
	public Long NEW_DEFAULT_SHIFT_NO;

	@Column
	public Long OLD_ATTN_POL_NO;

	@Column
	public Long NEW_ATTN_POL_NO;

	@Column
	public Date NEXT_TRANSFER_DATE;

	@Column
	public Long OLD_EMP_TYPE;

	@Column
	public Long NEW_EMP_TYPE;

	@Column
	public Long OLD_STEP_NO;

	@Column
	public Long NEW_STEP_NO;

	@Column
	public Double OLD_GROSS;

	@Column
	public Double NEW_GROSS;

	@Column
	public Long OLD_SCALE_NO;

	@Column
	public Long NEW_SCALE_NO;

	@Column
	public Double BASIC;

	@Column
	public Double SPECIAL_BASIC;

	@Column
	public Long INCREMENT_ELEMENT1;

	@Column
	public Double INCR_AMT;

	@Column
	public Long OLD_COMPANY_NO;

	@Column
	public Long NEW_COMPANY_NO;

	@Column
	public Long OLD_LINE_NO;

	@Column
	public Long NEW_LINE_NO;

	@Column
	public Date NEXT_INC_DATE;

	@Column
	public String ACTUAL_INCR_ON;

	@Column
	public Long OLD_JOBTYPE_NO;

	@Column
	public Long NEW_JOBTYPE_NO;

	@Column
	public String MEMO_NO;

	@Column
	public Date MEMO_DATE;

	@Column
	public Long PROMTRANSREQ_NO;

	@Column
	public Long TRANSFER_AS_HOD;

	// ------ Transient fields ------------

	@Transient
	public Long EMP_TYPE;

	@Transient
	public Date MULTI_TRANSFER_DATE;

	@Transient
	public Long GROSS_CONDATION3;

	@Transient
	public Long EMP;

	@Transient
	public Long NEW_EMP_NO;
	@Transient
	public Long CREATE_PAYROLL;

	@Transient
	public Long NEWJOBTITLE_NO;
	@Transient
	public Long NEWJOBTITLE1;
	@Transient
	public Long ELEMENT_NO;
	@Transient
	public Long ELEMENT;

	@Transient
	public Long JOBTITLE_NO;

	@Transient
	public Date JOIN_DATE;
	@Transient
	public Long SCALE_NO;

	@Transient
	public Double MAX_AMT;

	@Transient
	public Double MIN_AMT;

	@Transient
	public Long ATTN_SCHEDULE_POL;
	@Transient
	public Long NEWSCALE_NO;

	@Transient
	public Long DEFAULT_SHIFT_NO;
	@Transient
	public Long JOBTYPE_NO;

	@Transient
	public Long STEP_NO;

	@Transient
	public Long MULTI_STEP_NO;

	@Transient
	public Long BU_NO;

	@Transient
	public Double CURRENT_BASIC;

	@Transient
	public Double GROSS;

	@Transient
	public Date DATE;

	@Transient
	public Long CHK_TRANSFER_NO;

	@Transient
	public Long CHK_NO_LINE;

	@Transient
	public String NEW_BU_NAME;
	@Transient
	public String NEW_GRADE;
	@Transient
	public String NEW_GRADE_STEP;
	@Transient
	public String BUSINESS_UNIT;
	@Transient
	public String ROSTER_NO;
	@Transient
	public String PRVS_INCRMNT_ELEMENT1;

	@Transient
	public Long SHOW_PAYROLL_STATUS_NO;

	@Transient
	public String SHOW_PAYROLL_STATUSNO;

	@Transient
	public Long OUT_STATUS;
	@Transient
	public String OUT_MSG;

	@Transient
	public String OLD_JOBTITLE;
	@Transient
	public String SHOW_PAYROLL_STATUS;

	@Transient
	public String NEW_EMP_TYPE_NAME;
	@Transient
	public String SHOW_GROSS;
	@Transient
	public String SHOW_BASIC;
	@Transient
	public String OLD_SHIFT_ID;
	@Transient
	public String OLD_JOB_TYPE;
	@Transient
	public String OLD_GRADE;
	@Transient
	public String OLD_EMP_TYPE_NAME;
	@Transient
	public String OLD_BU_NAME;

	@Transient
	public String NEW_SHIFT_ID;
	@Transient
	public String NEW_JOB_TYPE;
	@Transient
	public String NEW_JOBTITLE;
	@Transient
	public Long REPORTING_TO;

	@Transient
	public Long NEW_REPORTING_TO;

	@Transient
	public Long NEWSTEP_NO;

	@Transient
	public Long OLDSTEP_NO;
	@Transient
	public Long OLDSCALE_NO;

	@Transient
	public Long REPORTING;

	@Transient
	public Long TEST_TRANSFER_NO;

	@Transient
	public Date END_DATE;

	@Transient
	public Long TEST_NO;

	@Transient
	public Date JOBTITLE_DATE;
	@Transient
	public String EMP_ID;
	@Transient
	public String EMP_NAME;

	@Transient
	public String JOBTITLE;
	@Transient
	public String EMP_NAME_ID;
	@Transient
	public Date NEXT_PROMOTION_DATE;

	@Transient
	public Long NEW_JOBTITLE_NO;

	@Transient
	public Long NEW_BU_NO;

	@Transient
	public Long OLD_JOBTITLE_NO;

	@Transient
	public Long OLD_BU_NO;

	@Transient
	public Long NEW_SHIFT_NO;

	@Transient
	public Long OLD_SHIFT_NO;

	@Transient
	public Long EMPPAYROLL_NO;

	@Transient
	public Long NO_LINE;

	@Transient
	public Long NEW_POLEMPMASTER_NO;

	@Transient
	public Long PRO_SCH;

	@Transient
	public Long OLD_POLEMPMASTER_NO;

	@Transient
	public Long NEXT_TRANSFER_NO;

	@Transient
	public Long OLD_EMPTYPE;

	@Transient
	public String PROS_TRANSFER_DATE;

	@Transient
	public Long NEW_HR_TYPE_NO;

	@Transient
	public String NEW_HR_TYPE;

	@Transient
	public Long NEW_JOBLOC_NO;

	@Transient
	public String message;

	@Transient
	public String NEW_LINE_NAME;

	@Transient
	public String OLD_LINE_NAME;

	@Transient
	public Double ACTUAL_INCR_AMT;

	@Transient
	public Double ACTUAL_INCR_PER;
	
	@Transient
	public Long MASS_JOBTYPE_NO;
	
	@Transient
	public Long MASS_COMPANY_NO;

	@Transient
	public Long NEW_PIECE_RATE;
	
	@Transient
	public Long NEW_ADD_TITILE_NO;
}
