package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="HR_PENSION_ALLOW_DED_DTL") 
public class HrPensionAllowDedDtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long PENSION_ALLOW_DED_DTL_NO;

	@Column
	public Long PENSION_ALLOW_DED_NO;

	@Column
	public Long PPO_NO;

	@Column
	public Long ALLOW_DED_AMT;

	@Column
	public Long AMT;

	@Column
	public Long PCT;

	@Column
	public String PCT_ON;

	@Column
	public Long MAX_AMT;

	@Column
	public Long MIN_AMT;

	@Column
	public Long CASH_RATIO;

	@Column
	public Long CHEQUE_RATIO;

	@Column
	public Long CASH_AMT;

	@Column
	public Long CHEQUE_AMT;

	@Column
	public Long BASIC;

	@Column
	public Long GROSS;

	@Column
	public Long NO_OF_HOUR;

	@Column
	public Long NO_OF_DAY;

	@Column
	public Long NO_OF_MONTH;

	@Column
	public String REMARKS;

	@Column
	public Long DED_AMT;

	@Column
	public Long PAID_AMT;

	//#IMPORT_SECTION#
} 
