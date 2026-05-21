package com.pridesyserp.hr.dto;

import java.util.List;

import com.pridesyserp.hr.jpa.entity.HrEmppayrolldtl;

public class HR1124Dto extends Model {

	public Long EMP_NO;

	public String EMP_ID;

	public String EMP_NAME_ID;

	public String JOBTITLE;

	public String GRADE_STEP;
	
	public Long ACTIVE_STAT;
	
	public Double GROSS;

	public Long CASH;

	public Long CHEQUE;

	public Long EMPPAYROLL_NO;

	public Long COMPANY_NO;

	public String MESSAGE;
	
	public List<HrEmppayrolldtl> DTL_LIST;

}
