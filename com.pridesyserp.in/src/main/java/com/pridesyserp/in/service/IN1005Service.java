package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1005Dao;
import com.pridesyserp.in.jpa.entity.InItemcost;
import com.pridesyserp.in.jpa.entity.InWoapproval;
import com.pridesyserp.in.jpa.entity.InWorkorder;
import com.pridesyserp.in.jpa.entity.InWorkorderAddCharge;
import com.pridesyserp.in.jpa.entity.InWorkorderdtl;
import com.pridesyserp.in.jpa.entity.InWorkorderdtlitems;
import com.pridesyserp.in.jpa.entity.InWoterm;
import com.pridesyserp.in.jpa.entity.InWotermSetup;
import com.pridesyserp.in.jpa.entity.InWotermTemplate;
import com.pridesyserp.in.jpa.entity.InWotermTemplatedtl;
import com.pridesyserp.in.jpa.repo.InItemcostRepo;
import com.pridesyserp.in.jpa.repo.InWoapprovalRepo;
import com.pridesyserp.in.jpa.repo.InWorkorderAddChargeRepo;
import com.pridesyserp.in.jpa.repo.InWorkorderRepo;
import com.pridesyserp.in.jpa.repo.InWorkorderdtlRepo;
import com.pridesyserp.in.jpa.repo.InWorkorderdtlitemsRepo;
import com.pridesyserp.in.jpa.repo.InWotermRepo;
import com.pridesyserp.in.jpa.repo.InWotermSetupRepo;
import com.pridesyserp.in.jpa.repo.InWotermTemplateRepo;
import com.pridesyserp.in.jpa.repo.InWotermTemplatedtlRepo;

import lombok.RequiredArgsConstructor;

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
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class IN1005Service {

	private final ModelService modelService;
	private final InWorkorderRepo masterRepo;
	private final InWorkorderdtlRepo dtlRepo;
	private final InWotermRepo woTermRepo;
	private final InItemcostRepo dtlItemcostRepo;
	private final InWoapprovalRepo approvalRepo;
	private final InWotermTemplateRepo wotermTemplateRepo;
	private final InWotermTemplatedtlRepo wotermTemplateDtlRepo;
	private final InWotermSetupRepo wotermSetupRepo;
	private final InWorkorderAddChargeRepo woAddChargeRepo;
	private final InWorkorderdtlitemsRepo inWorkorderdtlitemsRepo;
	private final KeyDao keyDao;
	private final IN1005Dao dao;
	private final CommonService commonService;
	private final InWorkorderAddChargeRepo workorderAddChargeRepo;

	@PersistenceContext
	EntityManager entityManager;

//	@Transactional
//	public Map<String, Object> saveInWorkOrder(Map<String, Object> request) {
//
//		Map<String, Object> masterData = modelService.filterByEntity(request, InWorkorder.class);
//		if (request.get("DTL_LIST") != null) {
//			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InWorkorderdtl.class));
//		}
//
//		if (request.get("DTL_LIST_WO_TERM") != null) {
//			masterData.put("DTL_LIST_WO_TERM", modelService.getDtlList(request, "DTL_LIST_WO_TERM", InWoterm.class));
//		}
//
//		if (request.get("DTL_LIST_ITEM_COST") != null) {
//			masterData.put("DTL_LIST_ITEM_COST",
//					modelService.getDtlList(request, "DTL_LIST_ITEM_COST", InItemcost.class));
//		}
//
//		ObjectMapper objectMapper = new ObjectMapper();
//		InWorkorder master = objectMapper.convertValue(masterData, InWorkorder.class);
//
//		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
//			modelService.bindAccessInfoWithNoWhenInsert(master);
//
//			Map<String, Object> map = new HashMap<String, Object>();
//			map.put("P_WO_TYPE", master.WO_TYPE);
//			map.put("P_SUPPLIER_NO", master.SUPPLIER_NO);
//			map.put("P_WO_DATE", master.WO_DATE);
//			map.put("P_COMPANY_NO", auth.getCompanyNo());
//
//			String gengatepassId = spRepo.callFunctionString("K_PURCHASE", "F_GEN_WO_ID", map);
//			master.WO_ID = gengatepassId;
//
//			master = modelService.save(masterRepo, master);
//
//			request.put(commonService.getPkName(InWorkorder.class), master.pickNo());
//			request.put("WO_ID", master.WO_ID);
//			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
//
//		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
//			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InWorkorder.class, masterData);
//		}
//
//		if (master.DTL_LIST != null) {
//			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
//					(List<Map<String, Object>>) request.get("DTL_LIST"), InWorkorderdtl.class);
//
//			request.put("DTL_LIST", dtlList);
//		}
//
//		if (master.DTL_LIST_WO_TERM != null) {
//			List<Map<String, Object>> dtlList = modelService.saveDtl(wotermRepo, master,
//					(List<Map<String, Object>>) request.get("DTL_LIST_WO_TERM"), InWoterm.class);
//
//			request.put("DTL_LIST_WO_TERM", dtlList);
//		}
//
//		if (master.DTL_LIST_ITEM_COST != null) {
//			List<Map<String, Object>> dtlList = modelService.saveDtl(itemcostRepo, master,
//					(List<Map<String, Object>>) request.get("DTL_LIST_ITEM_COST"), InItemcost.class);
//
//			request.put("DTL_LIST_ITEM_COST", dtlList);
//		}
//
//		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
//			master = modelService.save(masterRepo, master);
//		}
//
//		return request;
//	}

	@Transactional
	public Map<String, Object> workOrderMasterDtlSave(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InWorkorder.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InWorkorder master = objectMapper.convertValue(masterData, InWorkorder.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			master.WO_ID = keyDao.getId("IN_WORKORDER", "WO_ID", master.SUPPLIER_NO, null, null, master.WO_TYPE,
					master.WO_DATE, null, null);

			master = modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InWorkorder.class), master.pickNo());
			request.put("WO_ID", master.WO_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InWorkorder.class, masterData);
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveDtls(request, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InWorkorderdtl.class);

			request.put("DTL_LIST", dtlList);

		}

		if (request.get("DTL_LIST_ITEM_COST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlItemcostRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_ITEM_COST"), InItemcost.class);

			request.put("DTL_LIST_ITEM_COST", dtlList);

		}

		if (request.get("WO_TERMS") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(woTermRepo, master,
					(List<Map<String, Object>>) request.get("WO_TERMS"), InWoterm.class);

			request.put("WO_TERMS", dtlList);

		}
		
		if (request.get("IN_WORKORDER_ADD_CHARGE") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(workorderAddChargeRepo, master,
					(List<Map<String, Object>>) request.get("IN_WORKORDER_ADD_CHARGE"), InWorkorderAddCharge.class);

			request.put("IN_WORKORDER_ADD_CHARGE", dtlList);

		}

		return request;
	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveDtls(Map<String, Object> request,
			InWorkorder master, List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InWorkorderdtl dtl = objectMapper.convertValue(dtlData, InWorkorderdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.WO_NO = master.pickNo();

				Map result = dao.workorderdtlPreInsert(request, data);

				if (result.get("P_OUT_UNIT_PRICE") != null) {
					dtl.UNIT_PRICE = Double.parseDouble(result.get("P_OUT_UNIT_PRICE").toString());
				}
				if (result.get("P_OUT_PACK_RATE") != null) {
					dtl.PACK_RATE = Double.parseDouble(result.get("P_OUT_PACK_RATE").toString());
				}
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(dtlRepo, dtl);
				entityManager.flush();
				dao.procPostInsertWoDtl(request, master, dtl, data);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("WO_NO", dtl.WO_NO);
				data.put("UNIT_PRICE", dtl.UNIT_PRICE);
				data.put("PACK_RATE", dtl.PACK_RATE);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				Map result = dao.workorderdtlPreUpdate(request, data);

				if (result.get("P_OUT_UNIT_PRICE") != null) {
					dtlData.put("UNIT_PRICE", Double.parseDouble(result.get("P_OUT_UNIT_PRICE").toString()));
					data.put("UNIT_PRICE", Double.parseDouble(result.get("P_OUT_UNIT_PRICE").toString()));
				}
				if (result.get("P_OUT_PACK_RATE") != null) {
					dtlData.put("PACK_RATE", Double.parseDouble(result.get("P_OUT_PACK_RATE").toString()));
					data.put("PACK_RATE", Double.parseDouble(result.get("P_OUT_PACK_RATE").toString()));
				}
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				dao.procPostUpdateWoDtl(request, master, dtl);

				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.preDeleteWoDtl(master, dtl);
				dtlRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveInWotermSetup(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(wotermSetupRepo, request, InWotermSetup.class);
		return response;
	}

	@Transactional
	public List<Map<String, Object>> saveInWoterm(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(woTermRepo, request, InWoterm.class);
		return response;
	}

	@Transactional
	public boolean deleteWorkOrder(Long woNo) {

		dao.PreDeleteWoMaster(woNo);

		List approvalList = approvalRepo.findAllApprovalNoByWoNo(woNo);

		if (!approvalList.isEmpty()) {
			approvalRepo.deleteByWoNo(woNo);
		}
		woTermRepo.deleteByWo(woNo);
		dtlItemcostRepo.deleteByWo(woNo);
		dtlRepo.delete(woNo);
		masterRepo.deleteById(woNo);
		return true;
	}

	@Transactional
	public Map<String, Object> saveInWotermTemplate(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InWotermTemplate.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InWotermTemplatedtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InWotermTemplate master = objectMapper.convertValue(masterData, InWotermTemplate.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(wotermTemplateRepo, master);

			request.put(commonService.getPkName(InWotermTemplate.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InWotermTemplate.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(wotermTemplateDtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InWotermTemplatedtl.class);

			request.put("DTL_LIST", dtlList);

		}
		return request;
	}

	@Transactional
	public boolean deleteWoTermTemplate(Long templateNo) {
		wotermTemplateDtlRepo.delete(templateNo);
		wotermTemplateRepo.deleteById(templateNo);
		return true;
	}

	@Transactional
	public boolean deleteByWo(Long woNo) {
		woTermRepo.deleteByWo(woNo);
		return true;
	}

	@Transactional
	public List<Map<String, Object>> saveInWoChargeAdd(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(woAddChargeRepo, request, InWorkorderAddCharge.class);
		return response;
	}

	@Transactional
	public Map procGetVatTaxVal(InWorkorderdtl data) {
		Map result = dao.procGetVatTaxVal(data);
		return result;
	}

	@Transactional
	public void procPostInsert(Long WO_NO, Long BU_NO) {

		// check if already exist in child approval table
		Map<String, Object> data = new HashMap<>();

		data.put("WO_NO", WO_NO);
		data.put("BU_NO", BU_NO);

		boolean isExist = dao.checkIfChildExist(data);

		if (isExist == false) {
			dao.procPostInsert(data);
		}
	}

	@Transactional
	public Map procSubmit(Map<String, Object> data) {

		return dao.procSubmit(data);
	}

	@Transactional
	public List<Map<String, Object>> saveApprovalList(List<Map<String, Object>> woApprovalList) {
		Map<String, Object> masterData = modelService.filterByEntity(woApprovalList.get(0), InWoapproval.class);
		ObjectMapper objectMapper = new ObjectMapper();
		InWoapproval inWoApproval = objectMapper.convertValue(masterData, InWoapproval.class);

		List approvalNoList = approvalRepo.findAllApprovalNoByWoNo(inWoApproval.WO_NO);

		if (!approvalNoList.isEmpty()) {
			approvalNoList.forEach(approvalNo -> {
				approvalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
			});
		}

		List<Map<String, Object>> response = modelService.saveDtl(approvalRepo, woApprovalList, InWoapproval.class);
		return response;

	}

	@Transactional
	public List<Map<String, Object>> saveWoDtlItems(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(inWorkorderdtlitemsRepo, request,
				InWorkorderdtlitems.class);
		return response;
	}

}
