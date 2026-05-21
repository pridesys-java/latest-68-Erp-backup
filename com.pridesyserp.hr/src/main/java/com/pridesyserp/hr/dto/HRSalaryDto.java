/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dto;

import java.sql.Clob;
import java.sql.Date;
import java.util.Map;

/**
 *
 * @author Sarker
 */
public class HRSalaryDto extends Model {

	public Long EMP_NO;

	public Long JOBTITLE_NO;

	public Long BU_NO;

	public Long SHIFT_NO;

	public Long EMP_TYPE_NO;

	public Long OT_EXCLUDE;

	public Long HR_TYPE_NO;

	public Long SCALE_NO;

	public Long JOB_TYPE_NO;

	public Date START_DATE;
	public Date END_DATE;

	public String DESCR;

	public Long SALARY_NO;
	public Long EMPLOYEE_NO;

	public Long G_EMP_NO;
	public Long G_USER_NO;
	public String G_USER_TYPE;
	public Long G_COMPANY_NO;

	public String EMP_NAME_ID;
	public String JOBTITLE;
	public Date SALEND_DATE;

	public Long STATUS;
	public String MSG;
	public Long PROCESS_TIME;

	public Clob P_CLOB_IN;
	public Long P_CTRL_CHK_NEW_COPY;
	public Long P_CTRL_CHK_SKIP;
	public Long P_OT_EXCLUDE;
	public Date P_CTRL_START_DATE;
	public Date P_CTRL_END_DATE;

	public String P_OUT_CODE;
	public String P_OUT_MSG;
	public String P_OUT_TASK_NAME;
	public String P_CTRL_PROCESS_START_TIME;
	public Map result;
	public String P_REMARKS;

}
