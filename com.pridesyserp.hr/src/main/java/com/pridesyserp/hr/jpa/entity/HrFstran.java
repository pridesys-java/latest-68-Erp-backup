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
@Table(name = "HR_FSTRAN")
public class HrFstran extends Model {

	@Id
	@Column(updatable = false)
	public Long FSTRAN_NO;

	@Column
	public Long FS_FOR;

	@Column
	public Long FS_BY;

	@Column
	public Date FS_DATE;

	@Column
	public String DESCR;

	@Column
	public Long FS_NO;

	@Column
	public Date NOTICE_DATE;

	@Column
	public Date RELEASE_DATE;

	@Column
	public Date FS_EFF_DATE;

	@Column
	public Date BILL_GEN_DATE;

	@Column
	public Long PAID_FLG;

	@Column
	public Double FS_PAID_AMT;

	@Column
	public Long PAID_FLAG;

	@Column
	public Double PAYABLE_AMT;

	@Column
	public String FSTRAN_STATUS;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long APPROVE_BY;

	@Column
	public Double STATUS_NO;

	@Column
	public Double NEXT_STATUS_NO;

	@Column
	public Long APPSET_NO;

	@Column
	public Double PF_CONT_OWN_AMT;

	@Column
	public Double PF_CONT_COMP_AMT;

	@Column
	public Double PF_PROFIT_OWN_AMT;

	@Column
	public Double PF_PROFIT_COMP_AMT;

	@Transient
	public Long EMP_NO;

	@Transient
	public Long ACTIVE_STAT;

	@Transient
	public Long OLD_ACTIVE_STAT;

	@Transient
	public String EMP_NAME_ID;

	@Transient
	public String FS_NAME;

	@Transient
	public String FS_FOR_NAME;

	@Transient
	public String FS_BY_NAME;

	@Transient
	public Date LAST_ATTN_DATE;

	@Transient
	public Date JOIN_DATE;

	@Transient
	public List<HrFstrandtl> HR_FSTRANDTL;

	@Transient
	public List<HrFstrnSalaryDue> HR_FSTRAN_SALARY_DUE;

	@Transient
	public List<HrFstrnSalaryDue> HR_EMP_EXITCHECKLIST;

}
