/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ac.dao.AC1002Dao;
import com.pridesyserp.ac.jpa.entity.AcConfig;
import com.pridesyserp.ac.model.ConProvisionAccounts;
import com.pridesyserp.ac.model.VoucherType;
import com.pridesyserp.ac.model.Post;
import com.pridesyserp.ac.model.HeadIdentity;
import com.pridesyserp.ac.model.Config;
import com.pridesyserp.ac.model.Employee;
import com.pridesyserp.ac.model.ConvEmployees;
import com.pridesyserp.ac.model.BillProvision;
import com.pridesyserp.ac.model.AccountPolicy;
import com.pridesyserp.ac.model.AccountPolicyDtl;
import com.pridesyserp.ac.model.BillEmployee;
import com.pridesyserp.ac.model.VoucherReportConfig;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;

import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author pridesys
 */
@Service
@RequiredArgsConstructor
public class AC1002ServiceImpl implements AC1002Service {

	private final AuthService authService;
	private final AC1002Dao dao;
	private final ModelService modelService;
	private final CommonService commonService;

	@Override
	@Transactional
	public List<VoucherType> saveVoucherTypes(List<VoucherType> voucherTypes) {
		List<VoucherType> resultVoucherType = new ArrayList<>();
		for (VoucherType vType : voucherTypes) {
			vType.SS_CREATOR = authService.getUserNo();
			vType.SS_OG_NO = authService.getCompanyNo();
			vType.COMPANY_NO = authService.getCompanyNo();
			vType.SS_MODIFIER = authService.getUserNo();
			// dao.saveVoucherTypes(vType);

			VoucherType vTypes = dao.saveVoucherTypes(vType);
			if (vTypes.SQL_STATE != KEY.SQL_DELETE) {
				resultVoucherType.add(vTypes);
			}

		}
		return resultVoucherType;
	}

	@Override
	@Transactional
	public List<HeadIdentity> saveHeadidentitys(List<HeadIdentity> headIdentityList) {
		List<HeadIdentity> resultHeadIdentity = new ArrayList<>();
		for (HeadIdentity headidentity : headIdentityList) {
			headidentity.SS_CREATOR = authService.getUserNo();
			headidentity.SS_OG_NO = authService.getCompanyNo();
			headidentity.COMPANY_NO = authService.getCompanyNo();
			headidentity.SS_MODIFIER = authService.getUserNo();

			HeadIdentity headid = dao.saveHeadidentitys(headidentity);
			if (headid.SQL_STATE != KEY.SQL_DELETE) {
				resultHeadIdentity.add(headid);
			}
		}
		return resultHeadIdentity;
	}

	@Transactional
	public List<Post> savePosts(List<Post> PostList) {
		List<Post> resultPost = new ArrayList<>();

		for (Post posType : PostList) {
			posType.SS_CREATOR = authService.getUserNo();
			posType.SS_OG_NO = authService.getCompanyNo();
			posType.COMPANY_NO = authService.getCompanyNo();
			posType.SS_MODIFIER = authService.getUserNo();

			Post post = dao.savePosts(posType);
			if (post.SQL_STATE != KEY.SQL_DELETE) {
				resultPost.add(post);
			}
		}
		return resultPost;
	}

//    @Transactional
//    public Config saveConfig(Config config) {
//        config.SS_CREATOR = authService.getUserNo();
//        config.SS_OG_NO = authService.getCompanyNo();
//        config.SS_MODIFIER = authService.getUserNo();
//        config.COMPANY_NO = authService.getCompanyNo();
//
//        if (config.SQL_STATE != KEY.SQL_DELETE) {
//            config = dao.saveConfig(config);
//        }
//
//        return config;
//    }

	@Transactional
	public Map<String, Object> saveConfig(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, AcConfig.class);
		ObjectMapper objectMapper = new ObjectMapper();
		AcConfig config = objectMapper.convertValue(masterData, AcConfig.class);

		masterData.put("SS_CREATOR", authService.getUserNo());
		masterData.put("SS_OG_NO", authService.getCompanyNo());
//		masterData.put("SS_MODIFIER", authService.getUserNo());
		masterData.put("COMPANY_NO", authService.getCompanyNo());

		if (config.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(config.pickTableName(), AcConfig.class, masterData);
		}

		return request;

	}

	@Transactional
	public List<Employee> saveVoucherList(List<Employee> employeeList) {
		List<Employee> resulEmployeeList = new ArrayList<>();
		for (Employee employee : employeeList) {
			employee.SS_CREATOR = authService.getUserNo();
			employee.SS_OG_NO = authService.getCompanyNo();
			employee.COMPANY_NO = authService.getCompanyNo();
			employee.SS_MODIFIER = authService.getUserNo();
			employee.VTYPE_NO = VoucherType.VTYPE_NUMBER;
			Employee emp = dao.saveVoucherList(employee);
			if (emp.SQL_STATE != KEY.SQL_DELETE) {
				resulEmployeeList.add(emp);
			}

		}
		return resulEmployeeList;
	}

	@Transactional
	public List<ConProvisionAccounts> saveConProAccounts(List<ConProvisionAccounts> conProAccounts) {
		List<ConProvisionAccounts> resultconProAccounts = new ArrayList<>();
		for (ConProvisionAccounts conProAccountList : conProAccounts) {
			conProAccountList.SS_CREATOR = authService.getUserNo();
			conProAccountList.SS_OG_NO = authService.getCompanyNo();
			conProAccountList.COMPANY_NO = authService.getCompanyNo();
			conProAccountList.SS_MODIFIER = authService.getUserNo();
			ConProvisionAccounts conpa = dao.saveConProvAcc(conProAccountList);
			if (conpa.SQL_STATE != KEY.SQL_DELETE) {
				resultconProAccounts.add(conpa);
			}

//dao.saveVoucherList(voucherList);
		}
		return resultconProAccounts;
	}

	@Transactional
	public List<ConvEmployees> saveConvEmp(List<ConvEmployees> convEmployees) {
		List<ConvEmployees> resultconvEmployees = new ArrayList<>();
		for (ConvEmployees convEmployeesList : convEmployees) {
			convEmployeesList.SS_CREATOR = authService.getUserNo();
			convEmployeesList.SS_OG_NO = authService.getCompanyNo();
			convEmployeesList.COMPANY_NO = authService.getCompanyNo();
			convEmployeesList.SS_MODIFIER = authService.getUserNo();
			// resultconvEmployees.add(dao.saveConvEmp(convEmployeesList));
			// dao.saveVoucherList(voucherList);

			ConvEmployees conemp = dao.saveConvEmp(convEmployeesList);
			if (conemp.SQL_STATE != KEY.SQL_DELETE) {
				// resultconvEmployees.add(dao.saveConvEmp(conemp));
				resultconvEmployees.add(conemp);
			}
		}
		return resultconvEmployees;
	}

	@Transactional
	public List<BillProvision> saveBillProv(List<BillProvision> billProvision) {
		List<BillProvision> resultbillProvision = new ArrayList<>();
		for (BillProvision billProvisionList : billProvision) {
			billProvisionList.SS_CREATOR = authService.getUserNo();
			billProvisionList.SS_OG_NO = authService.getCompanyNo();
			billProvisionList.COMPANY_NO = authService.getCompanyNo();
			billProvisionList.SS_MODIFIER = authService.getUserNo();
			// resultbillProvision.add(dao.saveBillProv(billProvisionList));
			// dao.saveVoucherList(voucherList);
			BillProvision billprov = dao.saveBillProv(billProvisionList);
			if (billprov.SQL_STATE != KEY.SQL_DELETE) {
				// resultbillProvision.add(dao.saveBillProv(billprov));
				resultbillProvision.add(billprov);
			}

		}
		return resultbillProvision;
	}

	@Transactional
	public List<BillEmployee> saveBillEmp(List<BillEmployee> billEmployee) {
		List<BillEmployee> resultbillEmployeeList = new ArrayList<>();
		for (BillEmployee billEmployeeList : billEmployee) {
			billEmployeeList.SS_CREATOR = authService.getUserNo();
			billEmployeeList.SS_OG_NO = authService.getCompanyNo();
			billEmployeeList.COMPANY_NO = authService.getCompanyNo();
			billEmployeeList.SS_MODIFIER = authService.getUserNo();

			BillEmployee billemp = dao.saveBillEmp(billEmployeeList);
			if (billemp.SQL_STATE != KEY.SQL_DELETE) {

				resultbillEmployeeList.add(billemp);
			}

		}
		return resultbillEmployeeList;
	}

	@Transactional
	public List<AccountPolicyDtl> saveAccPolicyDtls(List<AccountPolicyDtl> acctPolicyDtl) {
		List<AccountPolicyDtl> resultacctPolicyDtl = new ArrayList<>();
		for (AccountPolicyDtl acctPolicyDtlList : acctPolicyDtl) {
			acctPolicyDtlList.SS_CREATOR = authService.getUserNo();
			acctPolicyDtlList.SS_OG_NO = authService.getCompanyNo();
			acctPolicyDtlList.COMPANY_NO = authService.getCompanyNo();
			acctPolicyDtlList.SS_MODIFIER = authService.getUserNo();
			acctPolicyDtlList.BU_ACC_NO = AccountPolicy.BU_ACC_NUMBER;
			AccountPolicyDtl accpoldtl = dao.saveAccPolicyDtls(acctPolicyDtlList);
			if (accpoldtl.SQL_STATE != KEY.SQL_DELETE) {

				resultacctPolicyDtl.add(accpoldtl);
			}

		}
		return resultacctPolicyDtl;
	}

	@Transactional

	public List<AccountPolicy> saveAccPolicy(List<AccountPolicy> acctPolicy) {
		for (AccountPolicy accType : acctPolicy) {

			accType.SS_CREATOR = authService.getUserNo();
			accType.SS_OG_NO = authService.getCompanyNo();
			accType.SS_MODIFIER = authService.getUserNo();

			AccountPolicy accTypes = dao.saveAccPolicy(accType);

			if (accTypes.SQL_STATE != KEY.SQL_DELETE) {
				dao.saveAccPolicy(accTypes);
			}

			if (accTypes.SQL_STATE == KEY.SQL_DELETE) {
				// dao.removePolicyDtls(accType.BU_ACC_NO);
				// dao.removePolicy(accType.BU_ACC_NO);

			}

			if (accTypes.acctPolicyDtl != null) {

				accTypes.acctPolicyDtl = this.saveAccPolicyDtls(accTypes.acctPolicyDtl);
			}
		}

		return acctPolicy;

	}

	@Override
	@Transactional
	public AccountPolicy saveAccountPolicy(AccountPolicy accountPolicy) {
		accountPolicy.SS_CREATOR = authService.getUserNo();
		accountPolicy.SS_OG_NO = authService.getCompanyNo();
		accountPolicy.SS_MODIFIER = authService.getUserNo();
		accountPolicy.COMPANY_NO = authService.getCompanyNo();

		if (accountPolicy.SQL_STATE != KEY.SQL_DELETE) {

			accountPolicy = dao.saveAccPolicy(accountPolicy);
		}

		if (accountPolicy.acctPolicyDtl != null) {
			accountPolicy.acctPolicyDtl = this.saveAccPolicyDtls(accountPolicy.acctPolicyDtl);
		}

		return accountPolicy;
	}

	@Transactional
	public List<Employee> saveEmpVoucherList(List<Employee> employeeList) {
		List<Employee> resulEmployeeList = new ArrayList<>();
		for (Employee employee : employeeList) {
			employee.SS_CREATOR = authService.getUserNo();
			employee.SS_OG_NO = authService.getCompanyNo();
			employee.COMPANY_NO = authService.getCompanyNo();
			employee.SS_MODIFIER = authService.getUserNo();
			// employee.VTYPE_NO = VoucherType.VTYPE_NUMBER;
			Employee emp = dao.saveVoucherList(employee);
			if (emp.SQL_STATE != KEY.SQL_DELETE) {
				resulEmployeeList.add(emp);
			}

		}
		return resulEmployeeList;
	}

	@Transactional
	public List<VoucherReportConfig> saveVoucherReportConfig(List<VoucherReportConfig> dataList) {
		List<VoucherReportConfig> resulList = new ArrayList<>();
		for (VoucherReportConfig data : dataList) {
			data.SS_CREATOR = authService.getUserNo();
			data.SS_OG_NO = authService.getCompanyNo();
			data.COMPANY_NO = authService.getCompanyNo();
			data.SS_MODIFIER = authService.getUserNo();
			VoucherReportConfig saveData = dao.saveVoucherReportConfig(data);
			if (data.SQL_STATE != KEY.SQL_DELETE) {
				resulList.add(saveData);
			}

		}
		return resulList;
	}
}
