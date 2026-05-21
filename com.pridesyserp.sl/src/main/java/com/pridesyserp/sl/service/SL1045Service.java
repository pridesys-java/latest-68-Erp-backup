/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1045Dao;
import com.pridesyserp.sl.jpa.entity.AcBankdtl;
import com.pridesyserp.sl.jpa.entity.InItemCompPolSetup;
import com.pridesyserp.sl.jpa.entity.InItemCompPolTrancSetup;
import com.pridesyserp.sl.jpa.entity.InItemGroupCompPolSetup;
import com.pridesyserp.sl.jpa.entity.SlAgingperiod;
import com.pridesyserp.sl.jpa.entity.SlBank;
import com.pridesyserp.sl.jpa.entity.SlBankdtl;
import com.pridesyserp.sl.jpa.entity.SlConfig;
import com.pridesyserp.sl.jpa.entity.SlCustOpenBal;
import com.pridesyserp.sl.jpa.entity.SlCustomer;
import com.pridesyserp.sl.jpa.entity.SlCustomerBu;
import com.pridesyserp.sl.jpa.entity.SlCustomerContactPersonDtl;
import com.pridesyserp.sl.jpa.entity.SlCustomerType;
import com.pridesyserp.sl.jpa.entity.SlCustomerbank;
import com.pridesyserp.sl.jpa.entity.SlCusttype;
import com.pridesyserp.sl.jpa.entity.SlCusttypeDiscountPol;
import com.pridesyserp.sl.jpa.entity.SlCusttypeinstpol;
import com.pridesyserp.sl.jpa.entity.SlCusttypeprice;
import com.pridesyserp.sl.jpa.entity.SlInstpol;
import com.pridesyserp.sl.jpa.entity.SlItemprice;
import com.pridesyserp.sl.jpa.entity.SlItemrateChanges;
import com.pridesyserp.sl.jpa.entity.SlItemrateChangesdtl;
import com.pridesyserp.sl.jpa.entity.SlSalesType;
import com.pridesyserp.sl.jpa.entity.SlSalesrep;
import com.pridesyserp.sl.jpa.entity.SlSalestypeSalesAcc;
import com.pridesyserp.sl.jpa.repo.AcBankdtlRepo;
import com.pridesyserp.sl.jpa.repo.InItemCompPolSetupRepo;
import com.pridesyserp.sl.jpa.repo.InItemCompPolTrancSetupRepo;
import com.pridesyserp.sl.jpa.repo.InItemGroupCompPolSetupRepo;
import com.pridesyserp.sl.jpa.repo.SlAgingperiodRepo;
import com.pridesyserp.sl.jpa.repo.SlBankRepo;
import com.pridesyserp.sl.jpa.repo.SlBankdtlRepo;
import com.pridesyserp.sl.jpa.repo.SlConfigRepo;
import com.pridesyserp.sl.jpa.repo.SlCustOpenBalRepo;
import com.pridesyserp.sl.jpa.repo.SlCustomerBuRepo;
import com.pridesyserp.sl.jpa.repo.SlCustomerContactPersonDtlRepo;
import com.pridesyserp.sl.jpa.repo.SlCustomerRepo;
import com.pridesyserp.sl.jpa.repo.SlCustomerTypeRepo;
import com.pridesyserp.sl.jpa.repo.SlCustomerbankRepo;
import com.pridesyserp.sl.jpa.repo.SlCusttypeDiscountPolRepo;
import com.pridesyserp.sl.jpa.repo.SlCusttypeRepo;
import com.pridesyserp.sl.jpa.repo.SlCusttypeinstpolRepo;
import com.pridesyserp.sl.jpa.repo.SlCusttypepriceRepo;
import com.pridesyserp.sl.jpa.repo.SlInstpolRepo;
import com.pridesyserp.sl.jpa.repo.SlItempriceRepo;
import com.pridesyserp.sl.jpa.repo.SlItemrateChangesRepo;
import com.pridesyserp.sl.jpa.repo.SlItemrateChangesdtlRepo;
import com.pridesyserp.sl.jpa.repo.SlSalesTypeRepo;
import com.pridesyserp.sl.jpa.repo.SlSalesrepRepo;
import com.pridesyserp.sl.jpa.repo.SlSalestypeSalesAccRepo;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO SL_CUSTTYPEPRICEHISTORY
 */
@Service
public class SL1045Service {

	AuthService auth;
	@Autowired
	ModelService modelService;
	@Autowired
	SlCusttypeRepo masterRepo;
	@Autowired
	SlCusttypeDiscountPolRepo custtypeDiscountPolRepo;
	@Autowired
	SlCusttypepriceRepo custtypepriceRepo;

	@Autowired
	SlCusttypeinstpolRepo custtypeinstpolRepo;

	@Autowired
	SlAgingperiodRepo agingperiodRepo;
	@Autowired
	SlCustomerRepo customerRepo;

	@Autowired
	SlCustomerContactPersonDtlRepo customerContactPersonDtlRepo;

	@Autowired
	SlCustomerbankRepo customerbankRepo;

	@Autowired
	SlCustomerTypeRepo customerTypeRepo;

	@Autowired
	SlCustOpenBalRepo custOpenBalRepo;
	@Autowired
	SlCustomerBuRepo customerBuRepo;

	@Autowired
	SlConfigRepo configRepo;

	@Autowired
	SlItempriceRepo itemPriceRepo;

	@Autowired
	SlInstpolRepo instpolRepo;

	@Autowired
	SlSalesrepRepo salesrepRepo;

	@Autowired
	SlSalestypeSalesAccRepo salestypeSalesAccRepo;

	@Autowired
	SlSalesTypeRepo salesTypeRepo;

	@Autowired
	AcBankdtlRepo bankdtlRepo;

	@Autowired
	InItemCompPolSetupRepo itemCompPolSetupRepo;

	@Autowired
	InItemGroupCompPolSetupRepo itemGroupCompPolSetupRepo;

	@Autowired
	InItemCompPolTrancSetupRepo itemCompPolTrancSetupRepo;

	@Autowired
	SlBankRepo bankRepo;

	@Autowired
	SlBankdtlRepo slBankdtlRepo;

	@Autowired
	SlItemrateChangesRepo itemrateChangesRepo;
	@Autowired
	SlItemrateChangesdtlRepo itemrateChangesdtlRepo;

	@Autowired
	KeyDao keyDao;

	@Autowired
	SL1045Dao dao;

	@Autowired
	private CommonService commonService;

	@Transactional
	public Map<String, Object> saveConfig(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlConfig.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SlConfig master = objectMapper.convertValue(masterData, SlConfig.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(configRepo, master);

			request.put(commonService.getPkName(SlConfig.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlConfig.class, masterData);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			configRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public Map<String, Object> saveSlCusttype(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlCusttype.class);
		if (request.get("DTL_LIST_CUSTTYPEINSTPOL") != null) {
			masterData.put("DTL_LIST_CUSTTYPEINSTPOL",
					modelService.getDtlList(request, "DTL_LIST_CUSTTYPEINSTPOL", SlCusttypeinstpol.class));
		}
		if (request.get("DTL_LIST_AGINGPERIOD") != null) {
			masterData.put("DTL_LIST_AGINGPERIOD",
					modelService.getDtlList(request, "DTL_LIST_AGINGPERIOD", SlAgingperiod.class));
		}
		if (request.get("DTL_LIST_CUSTTYPEPRICE") != null) {
			masterData.put("DTL_LIST_CUSTTYPEPRICE",
					modelService.getDtlList(request, "DTL_LIST_CUSTTYPEPRICE", SlCusttypeprice.class));
		}
		if (request.get("DTL_LIST_CUSTTYPE_DISCOUNT_POL") != null) {
			masterData.put("DTL_LIST_CUSTTYPE_DISCOUNT_POL",
					modelService.getDtlList(request, "DTL_LIST_CUSTTYPE_DISCOUNT_POL", SlCusttypeDiscountPol.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlCusttype master = objectMapper.convertValue(masterData, SlCusttype.class);

		master.ORIG_SQL_STATE = master.SQL_STATE;

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlCusttype.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlCusttype.class, masterData);
		}

		if (master.DTL_LIST_CUSTTYPEINSTPOL != null) {

			List<Map<String, Object>> dtlList = modelService.saveDtl(custtypeinstpolRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_CUSTTYPEINSTPOL"), SlCusttypeinstpol.class);

			request.put("DTL_LIST_CUSTTYPEINSTPOL", dtlList);
		}

		if (master.DTL_LIST_AGINGPERIOD != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(agingperiodRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_AGINGPERIOD"), SlAgingperiod.class);

			request.put("DTL_LIST_AGINGPERIOD", dtlList);
		}

		if (master.DTL_LIST_CUSTTYPEPRICE != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(custtypepriceRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_CUSTTYPEPRICE"), SlCusttypeprice.class);

			request.put("DTL_LIST_CUSTTYPEPRICE", dtlList);
		}

		if (master.DTL_LIST_CUSTTYPE_DISCOUNT_POL != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(custtypeDiscountPolRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_CUSTTYPE_DISCOUNT_POL"),
					SlCusttypeDiscountPol.class);

			request.put("DTL_LIST_CUSTTYPE_DISCOUNT_POL", dtlList);
		}

		if (master.ORIG_SQL_STATE == Model.SQL_STATE_INSERT) {

			dao.procPostCustType(master);
		}

		if (master.ORIG_SQL_STATE == Model.SQL_STATE_UPDATE) {

			dao.procPostUpdtType(master);

		}
		return request;
	}

	@Transactional
	public Map<String, Object> saveCustomer(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlCustomer.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", SlCustomerContactPersonDtl.class));
		}
		if (request.get("DTL_LIST_BANK") != null) {
			masterData.put("DTL_LIST_BANK", modelService.getDtlList(request, "DTL_LIST_BANK", SlCustomerbank.class));
		}
		if (request.get("DTL_LIST_TYPE") != null) {
			masterData.put("DTL_LIST_TYPE", modelService.getDtlList(request, "DTL_LIST_TYPE", SlCustomerType.class));
		}
		if (request.get("DTL_LIST_CUSTOMER_BU") != null) {
			masterData.put("DTL_LIST_CUSTOMER_BU",
					modelService.getDtlList(request, "DTL_LIST_CUSTOMER_BU", SlCustomerBu.class));
		}
		if (request.get("DTL_LIST_CUST_OPEN_BAL") != null) {
			masterData.put("DTL_LIST_CUST_OPEN_BAL",
					modelService.getDtlList(request, "DTL_LIST_CUST_OPEN_BAL", SlCustOpenBal.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlCustomer master = objectMapper.convertValue(masterData, SlCustomer.class);

		master.ORIG_SQL_STATE = master.SQL_STATE;

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(SlCustomer.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlCustomer.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(customerContactPersonDtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlCustomerContactPersonDtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.DTL_LIST_BANK != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(customerbankRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_BANK"), SlCustomerbank.class);

			request.put("DTL_LIST_BANK", dtlList);
		}

		if (master.DTL_LIST_TYPE != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(customerTypeRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_TYPE"), SlCustomerType.class);

			request.put("DTL_LIST_TYPE", dtlList);
		}

		if (master.DTL_LIST_CUSTOMER_BU != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(customerBuRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_CUSTOMER_BU"), SlCustomerBu.class);

			request.put("DTL_LIST_CUSTOMER_BU", dtlList);
		}

		if (master.DTL_LIST_CUST_OPEN_BAL != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(custOpenBalRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_CUST_OPEN_BAL"), SlCustOpenBal.class);

			request.put("DTL_LIST_CUST_OPEN_BAL", dtlList);
		}

		if (master.ORIG_SQL_STATE == Model.SQL_STATE_INSERT) {

			dao.procPostInsert(master);

		}

		if (master.ORIG_SQL_STATE == Model.SQL_STATE_UPDATE) {

			dao.procPostupdate(master);

		}

		return request;
	}

	@Transactional
	public List<Map<String, Object>> saveItemPrice(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(itemPriceRepo, request, SlItemprice.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveInstPol(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(instpolRepo, request, SlInstpol.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveSalesErp(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(salesrepRepo, request, SlSalesrep.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveSalesType(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(salesTypeRepo, request, SlSalesType.class);
		return response;

	}

	@Transactional
	public List<Map<String, Object>> saveSalesTypeSaleAcc(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(salestypeSalesAccRepo, request,
				SlSalestypeSalesAcc.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveBankDtl(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(bankdtlRepo, request, AcBankdtl.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveCompolSetUp(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(itemCompPolSetupRepo, request,
				InItemCompPolSetup.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveItemGroupSetUp(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(itemGroupCompPolSetupRepo, request,
				InItemGroupCompPolSetup.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveItemComPolTrancSetup(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(itemCompPolTrancSetupRepo, request,
				InItemCompPolTrancSetup.class);
		return response;
	}

	@Transactional
	public Map<String, Object> saveSlBank(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SlBank.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", SlBankdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlBank master = objectMapper.convertValue(masterData, SlBank.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(bankRepo, master);

			request.put(commonService.getPkName(SlBank.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlBank.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(slBankdtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlBankdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			bankRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public Map<String, Object> saveSlItemrateChanges(Map<String, Object> request) {
		Map<String, Object> masterData = modelService.filterByEntity(request, SlBank.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", SlItemrateChangesdtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlItemrateChanges master = objectMapper.convertValue(masterData, SlItemrateChanges.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(itemrateChangesRepo, master);

			request.put(commonService.getPkName(SlBank.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlItemrateChanges.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(itemrateChangesdtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), SlItemrateChangesdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			itemrateChangesRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public boolean deleteCustomer(Long customerNo) {
		customerContactPersonDtlRepo.delete(customerNo);
		customerbankRepo.delete(customerNo);
		customerTypeRepo.delete(customerNo);
		custOpenBalRepo.delete(customerNo);
		customerBuRepo.delete(customerNo);
		masterRepo.deleteById(customerNo);
		return true;
	}
}
