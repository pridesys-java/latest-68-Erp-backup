package com.pridesyserp.ac.controller;

import com.pridesyserp.ac.dao.AC1002Dao;
import com.pridesyserp.ac.model.BillProvision;
import com.pridesyserp.ac.model.Config;
import com.pridesyserp.ac.model.Post;
import com.pridesyserp.ac.model.VoucherType;
import com.pridesyserp.ac.model.HeadIdentity;
import com.pridesyserp.ac.model.ConProvisionAccounts;
import com.pridesyserp.ac.model.ConvEmployees;
import com.pridesyserp.ac.model.AccountPolicy;
import com.pridesyserp.ac.model.BillEmployee;
import com.pridesyserp.ac.model.Employee;
import com.pridesyserp.ac.model.VoucherReportConfig;

import com.pridesyserp.ac.service.AC1002Service;
import com.pridesyserp.core.model.AppResponse;

import com.pridesyserp.core.service.AuthService;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

@RestController(value = "AC1002Controller")
@RequestMapping(value = { "/ac/ac1002" }, method = RequestMethod.POST, consumes = { MediaType.APPLICATION_JSON_VALUE,
		MediaType.APPLICATION_FORM_URLENCODED_VALUE })
public class AC1002Controller extends BaseController {

	public static final String VOUCHER_TYPES_ADD = "/save-voucher-types";
	public static final String POSTS_ADD = "/save-posts";
	public static final String HEAD_INDENTITIES_ADD = "/save-head-indentities";
	public static final String CONFIG_ADD = "/save-config";
	public static final String PROV_CONV_ADD = "/save-prov-emp";
	public static final String CONV_EMP_ADD = "/save-conv-emp";
	public static final String BILL_PROV_ADD = "/save-bill-prov";
	public static final String BILL_EMP_ADD = "/save-bill-emp";
	public static final String ACC_POLICY_ADD = "/save-acc-policy";
	public static final String EMP_VOUCHER_LIST_ADD = "/save-emp-voucher-list";
	public static final String REMOVE_POLICY = "/remove-policy";

	private AC1002Dao dao;
	private AC1002Service service;
	private AuthService authService;

	@Autowired
	public AC1002Controller(AC1002Dao _dao, AC1002Service _service, AuthService authService) {
		this.dao = _dao;
		this.service = _service;
		this.authService = authService;

	}

	@RequestMapping(VOUCHER_TYPES_ADD)
	public AppResponse saveVoucherTypes(@RequestBody List<VoucherType> voucherTypes) {
		return AppResponse.build(HttpStatus.OK).body(service.saveVoucherTypes(voucherTypes));
	}

	@RequestMapping(POSTS_ADD)
	public AppResponse savePosts(@RequestBody List<Post> postList) {
		return AppResponse.build(HttpStatus.OK).body(service.savePosts(postList));
	}

	@RequestMapping(HEAD_INDENTITIES_ADD)
	public AppResponse saveHeadidentitys(@RequestBody List<HeadIdentity> headIdentityList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveHeadidentitys(headIdentityList));
	}

	@RequestMapping(CONFIG_ADD)
	public AppResponse saveConfig(@RequestBody Map<String, Object> config) {
		return AppResponse.build(HttpStatus.OK).body(service.saveConfig(config));
	}

	@RequestMapping(PROV_CONV_ADD)
	public AppResponse saveProvConv(@RequestBody List<ConProvisionAccounts> provConvList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveConProAccounts(provConvList));
	}

	@RequestMapping(CONV_EMP_ADD)
	public AppResponse saveConvEmp(@RequestBody List<ConvEmployees> ConvEmployeeList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveConvEmp(ConvEmployeeList));
	}

	@RequestMapping(BILL_PROV_ADD)
	public AppResponse saveBillProv(@RequestBody List<BillProvision> BillProvList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBillProv(BillProvList));
	}

	@RequestMapping(BILL_EMP_ADD)
	public AppResponse saveBillEmp(@RequestBody List<BillEmployee> BillEmp) {
		return AppResponse.build(HttpStatus.OK).body(service.saveBillEmp(BillEmp));
	}

//    @RequestMapping(ACC_POLICY_ADD)
//    public AppResponse saveAccPolicy(@RequestBody List<AccountPolicy> acctPolicyList) {
//        return AppResponse.build(HttpStatus.OK).body(service.saveAccPolicy(acctPolicyList));
//    }
	@RequestMapping(ACC_POLICY_ADD)
	public AppResponse saveAccPolicy(@RequestBody AccountPolicy accPolicy) {
		return AppResponse.build(HttpStatus.OK).body(service.saveAccountPolicy(accPolicy));
	}

	@RequestMapping(EMP_VOUCHER_LIST_ADD)
	public AppResponse saveVoucherEmpList(@RequestBody List<Employee> voucherEmpList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveEmpVoucherList(voucherEmpList));
	}

	@RequestMapping(REMOVE_POLICY)
	public AppResponse delete(@RequestParam("BU_ACC_NO") String buAccNo) {
		return AppResponse.build(HttpStatus.OK).body(dao.removePolicy(buAccNo));
	}

	@RequestMapping("/save-voucher-signature-set-up")
	public AppResponse saveVoucherReportConfig(@RequestBody List<VoucherReportConfig> dataList) {
		return AppResponse.build(HttpStatus.OK).body(service.saveVoucherReportConfig(dataList));
	}

}
