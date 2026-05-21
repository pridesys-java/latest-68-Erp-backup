package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_TRANSFER_REQ")
public class HrTransferReq extends Model {

	@Id
	@NotNull
	@Column(updatable = false)
	public Long TRANSFER_REQ_NO;

	@Column
	public Long EMP_NO;

	@Column
	public String TRANSFER_TYPE;

	@Column
	public Date TRANSFER_DATE;

	@Column
	public Long NEW_COMPANY_NO;

	@Column
	public Long NEW_HR_TYPE;

	@Column
	public Long NEW_EMP_TYPE;

	@Column
	public Long NEW_JOBTYPE_NO;

	@Column
	public Long NEW_BUNO;

	@Column
	public Long NEW_LINE_NO;

	@Column
	public Long NEW_JOBLOC_NO;

	@Column
	public Long NEW_DEFAULT_SHIFT_NO;

	@Column
	public Long NEW_ATTN_POL_NO;

	@Column
	public Long NEW_JOBTITLE;

	@Column
	public Long NEW_SCALE_NO;

	@Column
	public Long NEW_BASIC;

	@Column
	public Long NEW_GROSS;

	@Column
	public String ACTUAL_INCR_ON;

	@Column
	public Long INCR_AMT;

	@Column
	public String REMARKS;

	@Column
	public Long REQ_BY;

	@Column
	public Date REQ_DATE;

	@Column
	public Long APPROVE_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long STATUS_NO;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public Long OLD_COMPANY_NO;

	@Column
	public Long OLD_HR_TYPE;

	@Column
	public Long OLD_EMP_TYPE;

	@Column
	public Long OLD_JOBTYPE_NO;

	@Column
	public Long OLD_BUNO;

	@Column
	public Long OLD_LINE_NO;

	@Column
	public Long OLD_JOBLOC_NO;

	@Column
	public Long OLD_DEFAULT_SHIFT_NO;

	@Column
	public Long OLD_ATTN_POL_NO;

	@Column
	public Long OLD_JOBTITLE;

	@Column
	public Long OLD_SCALE_NO;

	@Column
	public Long OLD_BASIC;

	@Column
	public Long OLD_GROSS;

	@Column
	public String TRANSFER_REQ_ID;

	@Column
	public String REQ_STATUS;

	@Column
	public Long CHK_NO_LINE;

	@Column
	public String UPSCALE_TYPE;

}
