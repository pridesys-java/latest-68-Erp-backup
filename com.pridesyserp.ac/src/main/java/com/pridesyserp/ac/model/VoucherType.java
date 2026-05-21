/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.model;

import java.util.List;

/**
 *
 * @author pridesys
 */
public class VoucherType extends Model {

	public String VTYPE_NO;
	public String TYPE_NAME;
	public String ALIAS;
	public String V_TYPE;
	public String DESCR;
	public Long V_DEFAULT;
	public Long AUTOGEN_FLAG;
	public Long GEN_FLAG;
	public String GEN_TYPE;
	public Long SQL_STATE;
	// public List<VoucherDtl> voucherDtlList;
	public static String VTYPE_NUMBER;
	public List<Employee> employeeList;
	public String ID_FORMAT;

}
