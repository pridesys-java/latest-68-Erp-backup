/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1036Dao;
import com.pridesyserp.in.jpa.entity.InCondition;
import com.pridesyserp.in.jpa.entity.InContractattach;
import com.pridesyserp.in.jpa.entity.InItemcost;
import com.pridesyserp.in.jpa.entity.InLcCostdist;
import com.pridesyserp.in.jpa.entity.InOthercondition;
import com.pridesyserp.in.jpa.entity.InPurconacc;
import com.pridesyserp.in.jpa.entity.InPurcondocument;
import com.pridesyserp.in.jpa.entity.InPurconinsurance;
import com.pridesyserp.in.jpa.entity.InPurcontract;
import com.pridesyserp.in.jpa.entity.InPurcontractaddicol;
import com.pridesyserp.in.jpa.entity.InPurcontractdtl;
import com.pridesyserp.in.jpa.entity.InPurcontractlcm;
import com.pridesyserp.in.jpa.repo.InConditionRepo;
import com.pridesyserp.in.jpa.repo.InContractattachRepo;
import com.pridesyserp.in.jpa.repo.InItemcostRepo;
import com.pridesyserp.in.jpa.repo.InLcCostdistRepo;
import com.pridesyserp.in.jpa.repo.InOtherconditionRepo;
import com.pridesyserp.in.jpa.repo.InPurconaccRepo;
import com.pridesyserp.in.jpa.repo.InPurcondocumentRepo;
import com.pridesyserp.in.jpa.repo.InPurconinsuranceRepo;
import com.pridesyserp.in.jpa.repo.InPurcontractRepo;
import com.pridesyserp.in.jpa.repo.InPurcontractaddicolRepo;
import com.pridesyserp.in.jpa.repo.InPurcontractdtlRepo;
import com.pridesyserp.in.jpa.repo.InPurcontractlcmRepo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1036Service {

	@Autowired
	AuthService auth;

	@Autowired
	ModelService modelService;

	@Autowired
	InPurcontractRepo masterRepo;

	@Autowired
	InPurcontractdtlRepo dtlRepo;

	@Autowired
	InPurcondocumentRepo dtlInPurcondocumentRepo;

	@Autowired
	InConditionRepo conditionRepo;

	@Autowired
	InContractattachRepo dtlIInContractattachRepo;

	@Autowired
	InItemcostRepo dtlIInItemcostRepo;

	@Autowired
	InLcCostdistRepo dtlIInLcCostdistRepo;

	@Autowired
	InOtherconditionRepo dtlInOtherconditionRepo;

	@Autowired
	InPurconaccRepo dtlInPurconaccRepo;

	@Autowired
	InPurconinsuranceRepo purconinsuranceRepo;

	@Autowired
	InPurcontractlcmRepo purcontractlcmRepo;

	@Autowired
	InPurcontractaddicolRepo purcontractaddicolRepo;

	@Autowired
	IN1036Dao dao;

	@Autowired
	private KeyDao keyDao;

	@Autowired
	private CommonService commonService;

	@PersistenceContext
	EntityManager entityManager;

	@Transactional
	public Map<String, Object> savePurContact(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InPurcontract.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InPurcontractdtl.class));
		}
		if (request.get("DTL_LIST_CONTRACTATTACH") != null) {
			masterData.put("DTL_LIST_CONTRACTATTACH",
					modelService.getDtlList(request, "DTL_LIST_CONTRACTATTACH", InContractattach.class));
		}
		if (request.get("DTL_LIST_COSTDIST") != null) {
			masterData.put("DTL_LIST_COSTDIST",
					modelService.getDtlList(request, "DTL_LIST_COSTDIST", InLcCostdist.class));
		}
		if (request.get("DTL_LIST_OTHER_CONDITION") != null) {
			masterData.put("DTL_LIST_OTHER_CONDITION",
					modelService.getDtlList(request, "DTL_LIST_OTHER_CONDITION", InOthercondition.class));
		}
		if (request.get("DTL_LIST_PURCONDOCUMENT") != null) {
			masterData.put("DTL_LIST_PURCONDOCUMENT",
					modelService.getDtlList(request, "DTL_LIST_PURCONDOCUMENT", InPurcondocument.class));
		}
		if (request.get("DTL_LIST_ITEMCOST") != null) {
			masterData.put("DTL_LIST_ITEMCOST",
					modelService.getDtlList(request, "DTL_LIST_ITEMCOST", InItemcost.class));
		}
		if (request.get("DTL_LIST_PURCONACC") != null) {
			masterData.put("DTL_LIST_PURCONACC",
					modelService.getDtlList(request, "DTL_LIST_PURCONACC", InPurconacc.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InPurcontract master = objectMapper.convertValue(masterData, InPurcontract.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InPurcontract.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPurcontract.class, masterData);
		}

		if (master.AMENDMENT_NO == null) {
			master.AMENDMENT_NO = 0L;
		}
		master.VALUE = master.PURCONTRACT_NO;
		master.DOC = master.PURDOCUMENT_ID + ": " + master.AMENDMENT_NO;

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = saveInPurcontractdtlDtls(master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InPurcontractdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.DTL_LIST_CONTRACTATTACH != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlIInContractattachRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_CONTRACTATTACH"), InContractattach.class);

			request.put("DTL_LIST_CONTRACTATTACH", dtlList);

		}

		if (master.DTL_LIST_COSTDIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlIInLcCostdistRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_COSTDIST"), InLcCostdist.class);

			request.put("DTL_LIST_COSTDIST", dtlList);

		}

		if (master.DTL_LIST_OTHER_CONDITION != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlInOtherconditionRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_OTHER_CONDITION"), InOthercondition.class);

			request.put("DTL_LIST_OTHER_CONDITION", dtlList);

		}

		if (master.DTL_LIST_PURCONDOCUMENT != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlInPurcondocumentRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_PURCONDOCUMENT"), InPurcondocument.class);

			request.put("DTL_LIST_PURCONDOCUMENT", dtlList);

		}

		if (master.DTL_LIST_ITEMCOST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlIInItemcostRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_ITEMCOST"), InItemcost.class);

			request.put("DTL_LIST_ITEMCOST", dtlList);

		}

		if (master.DTL_LIST_PURCONACC != null) {

			List<Map<String, Object>> dtlList = saveDtls(master,
					(List<Map<String, Object>>) request.get("DTL_LIST_PURCONACC"), InPurconacc.class);

			request.put("DTL_LIST_PURCONACC", dtlList);
		}

		return request;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(InPurcontract master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InPurconacc dtl = objectMapper.convertValue(dtlData, InPurconacc.class);

			dtl.ORIG_SQL_STAE = dtl.SQL_STATE;

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.PURCONTRACT_NO = master.pickNo();
				dtl = modelService.save(dtlInPurconaccRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("PURCONTRACT_NO", dtl.PURCONTRACT_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlInPurconaccRepo.delete(dtl);
			}

			if (dtl.ORIG_SQL_STAE == dtl.SQL_STATE_INSERT) {
				dao.procPurContactAcc(dtl);

			}

		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveInPurcontractdtlDtls(InPurcontract master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InPurcontractdtl dtl = objectMapper.convertValue(dtlData, InPurcontractdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.PURCONTRACT_NO = master.pickNo();
				dtl = modelService.save(dtlRepo, dtl);
				
				entityManager.flush();
				
				dao.purcontractdtlPostInsert(dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.delete(dtl);
			}

		}

		return responseList;
	}

	@Transactional
	public boolean delete(Long purContactNo) {
		dtlRepo.delete(purContactNo);
		dtlIInContractattachRepo.delete(purContactNo);
		dtlIInItemcostRepo.delete(purContactNo);
		dtlInPurcondocumentRepo.delete(purContactNo);
		dtlIInLcCostdistRepo.delete(purContactNo);
		dtlInOtherconditionRepo.delete(purContactNo);
		dtlInPurconaccRepo.delete(purContactNo);
		masterRepo.deleteById(purContactNo);
		return true;
		// PURCONTRACT_NO
	}

	@Transactional
	public boolean deleteDtl(Long purContactDtlNo) {

		dtlIInItemcostRepo.deleteDtl(purContactDtlNo);
		dtlRepo.deleteById(purContactDtlNo);
		return true;
		// PURCONTDTL_NO
	}

	@Transactional
	public Map saveSuppOffUpdatet(InPurcontract master) {
		Map result = dao.saveSuppOffUpdatet(master);
		return result;

	}

	@Transactional
	public Map saveProcessApprove(InPurcontract master) {

		Map result = dao.saveProcessApprove(master);
		return result;

	}

	@Transactional
	public boolean updateInactiveStat(Long purContactNo, Long inactiveStat) {

		masterRepo.updateInactiveStat(purContactNo, inactiveStat);
		return true;
		// PURCONTRACT_NO
	}

	@Transactional
	public Map savePostVoucher(InPurcontract master) {
		Map result = dao.savePostVoucher(master);
		return result;

	}

	public Map getSupOffItem(InPurcontract master) {

		Map result = dao.getSupOffItem(master);

		return result;

	}

	@Transactional
	public List<Map<String, Object>> saveLcCostDist(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlIInLcCostdistRepo, request, InLcCostdist.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveOtherCondition(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlInOtherconditionRepo, request,
				InOthercondition.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveInCondition(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(conditionRepo, request, InCondition.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> savePurDocument(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(dtlInPurcondocumentRepo, request,
				InPurcondocument.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveItemCost(List<Map<String, Object>> request) {
		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : request) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, InItemcost.class);
			InItemcost dtl = objectMapper.convertValue(dtlData, InItemcost.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.ITEMCOST_NO = keyDao.getPk("IN_ITEMCOST_NO", "ITEMCOST_NO", null);
				modelService.bindAccessInfo(dtl);
				dtl = modelService.save(dtlIInItemcostRepo, dtl);

				data.put("ITEMCOST_NO", dtl.ITEMCOST_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), InItemcost.class, dtlData);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlIInItemcostRepo.delete(dtl);
			}
		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveInPurconinsurance(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(purconinsuranceRepo, request,
				InPurconinsurance.class);
		return response;
	}

	public List<Map<String, Object>> saveInPurcontractlcm(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(purcontractlcmRepo, request, InPurcontractlcm.class);
		return response;
	}

	public List<Map<String, Object>> saveInPurcontractaddicol(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(purcontractaddicolRepo, request,
				InPurcontractaddicol.class);
		return response;
	}
}
