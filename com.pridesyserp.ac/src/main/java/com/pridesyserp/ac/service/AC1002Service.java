/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.AccountPolicy;
import com.pridesyserp.ac.model.AccountPolicyDtl;
import com.pridesyserp.ac.model.BillEmployee;

import com.pridesyserp.ac.model.BillProvision;
import com.pridesyserp.ac.model.Config;
import com.pridesyserp.ac.model.HeadIdentity;
import com.pridesyserp.ac.model.VoucherType;
import com.pridesyserp.ac.model.Post;
import com.pridesyserp.ac.model.Employee;
import com.pridesyserp.ac.model.ConProvisionAccounts;
import com.pridesyserp.ac.model.ConvEmployees;
import com.pridesyserp.ac.model.VoucherReportConfig;

import java.util.List;
import java.util.Map;

/**
 *
 * @author pridesys
 */
public interface AC1002Service {

	List<VoucherType> saveVoucherTypes(List<VoucherType> voucherTypes);

	List<Post> savePosts(List<Post> postList);

	List<HeadIdentity> saveHeadidentitys(List<HeadIdentity> headIdentityType);

//    Config saveConfig(Config config);
	Map<String, Object> saveConfig(Map<String, Object> config);

	List<Employee> saveVoucherList(List<Employee> employeeList);

	List<ConProvisionAccounts> saveConProAccounts(List<ConProvisionAccounts> conProvAccountsrListType);

	List<ConvEmployees> saveConvEmp(List<ConvEmployees> convEmployees);

	List<BillProvision> saveBillProv(List<BillProvision> billProvision);

	List<BillEmployee> saveBillEmp(List<BillEmployee> billEmployee);
	// AccountPolicy saveAccPolicy(AccountPolicy acctPolicy);
	// List<AccountPolicy> saveAccPolicy(List<AccountPolicy> acctPolicy;

	List<AccountPolicy> saveAccPolicy(List<AccountPolicy> acctPolicyList);

	List<AccountPolicyDtl> saveAccPolicyDtls(List<AccountPolicyDtl> acctPolicyDtl);

	AccountPolicy saveAccountPolicy(AccountPolicy accountPolicy);

	List<Employee> saveEmpVoucherList(List<Employee> employeeList);

	List<VoucherReportConfig> saveVoucherReportConfig(List<VoucherReportConfig> dataList);
}
