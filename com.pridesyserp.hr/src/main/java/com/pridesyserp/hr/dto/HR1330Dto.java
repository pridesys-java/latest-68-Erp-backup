/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.dto;

import java.sql.Date;

/**
 *
 * @author LENOVO
 */
public class HR1330Dto extends Model {

	public Double CHEQUE_AMT;
	public Double CASH_AMT;
	public Long SALARY_NO;
	public Long CHK_PAID;
	public Date PAID_DATE;
	public Date ST_DATE;
	public Date END_DATE;
	public Long EMP_NO;
	public String DESCR;
	public Long PS_NODE_ID;
	
	public String EMP_NAME_ID;
	public String JOBTITLE;
	public Date SALEND_DATE;
	public Date SALSTART_DATE;
	public Date TRAN_DATE;
	public Double PAYABLE_AMT_CASH;
	public Double PAYABLE_AMT_CHECK;
	public Long PAID_FLAG;

}
