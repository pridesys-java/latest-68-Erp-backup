package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1002Dao;
import com.pridesyserp.in.jpa.entity.InPurReqApproval;
import com.pridesyserp.in.jpa.entity.InPurreq;
import com.pridesyserp.in.jpa.entity.InPurreqdtl;
import com.pridesyserp.in.jpa.entity.InPurreqsupplier;
import com.pridesyserp.in.jpa.entity.InReqdtlSrl;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.entity.InWorkorder;
import com.pridesyserp.in.jpa.entity.InWorkorderdtl;
import com.pridesyserp.in.jpa.repo.InPurReqApprovalRepo;
import com.pridesyserp.in.jpa.repo.InPurreqRepo;
import com.pridesyserp.in.jpa.repo.InPurreqdtlRepo;
import com.pridesyserp.in.jpa.repo.InPurreqsupplierRepo;

import lombok.RequiredArgsConstructor;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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
public class IN1002Service {
	private final AuthService auth;
	private final ModelService modelService;
	private final InPurreqRepo masterRepo;
	private final InPurreqdtlRepo dtlRepo;
	private final InPurreqsupplierRepo purReqSupplierRepo;
	private final KeyDao keyDao;
	private final InPurreqsupplierRepo dtlSupplierRepo;
	private final InPurReqApprovalRepo purReqApprovalRepo;
	private final IN1002Dao dao;
	private final CommonService commonService;

	@PersistenceContext
	EntityManager entityManager;

	// @Transactional
	public Map<String, Object> saveInPurreq(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InPurreq.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InPurreq master = objectMapper.convertValue(masterData, InPurreq.class);
		Long autoGenId = masterRepo.autoGeneratePreqId();

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			String companyAlias = masterRepo.getCompanyAlias(auth.getCompanyNo());
			String activeFlag = masterRepo.getActiveFlag();
			String pReqId = null;
			int i = 0;

			Object reqDtlList = request.get("DTL_LIST");
			if (reqDtlList != null && reqDtlList instanceof List && !((List<?>) reqDtlList).isEmpty()
					&& autoGenId == 1) {

				List<Map<String, Object>> dtlListResponse = new ArrayList<>();
				List<Map<String, Object>> dtlList = (List<Map<String, Object>>) request.get("DTL_LIST");
				master = inPurreqPreInsert(master);
				String id = master.PREQ_ID;

				for (Map<String, Object> data : dtlList) {

					master.PREQ_NO = null;
					master.PREQ_NO = masterRepo.getPkNo();
					i = i + 1;
					master.PREQ_ID = id + "/" + i;

					Long itemWiseApproval = masterRepo.itemWiseApproval();

					if (data.get("ITEM_TYPE") != null && Long.parseLong(data.get("ITEM_TYPE").toString()) > 0
							&& itemWiseApproval > 0) {
						master.ITEM_TYPE = 1L;
					} else {
						master.ITEM_TYPE = 0L;
					}

					/* Master insert */
					master = modelService.save(masterRepo, master);

					/* Dtl insert start */
					Long count = masterRepo.getItem(master.PREQ_NO);
					Map<String, Object> dtlData = modelService.filterByEntity(data, InPurreqdtl.class);
					InPurreqdtl dtl = objectMapper.convertValue(dtlData, InPurreqdtl.class);
					if (count == null && dtl.ITEM_NO != null) {
						dtl.PREQ_NO = master.PREQ_NO;
						dtl.PREQDTL_NO = null;
						dtl.PREQDTL_NO = dtlRepo.getDtlPkNo();

						dtl = dao.purreqdtlPreInsert(master, dtl);
						dtl.GROUP_NO = master.GROUP_NO;
						dtl = modelService.save(dtlRepo, dtl);

						data.put("PREQ_NO", dtl.PREQ_NO);
						data.put(commonService.getPkName(InPurreqdtl.class), dtl.pickNo());
						data.put("SQL_STATE", Model.SQL_STATE_UPDATE);
						dtlListResponse.add(data);
					}
					/* Dtl insert end */

					request.put(commonService.getPkName(InPurreq.class), master.pickNo());
					request.put("CUR_NO", master.CUR_NO);
					request.put("EXCHANGE_RATE", master.EXCHANGE_RATE);
					request.put("PREQ_STAT", master.PREQ_STAT);
					request.put("START_DATE", master.START_DATE);
					request.put("PREQ_ID", master.PREQ_ID);
					request.put("STATUS_NO", master.STATUS_NO);
					request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
					request.put("DTL_LIST", dtlListResponse);
				}
			} else {
				master = modelService.bindAccessInfoWithNoWhenInsert(master);
				master = inPurreqPreInsert(master);
				master = modelService.save(masterRepo, master);

				request.put(commonService.getPkName(InPurreq.class), master.pickNo());
				request.put("CUR_NO", master.CUR_NO);
				request.put("EXCHANGE_RATE", master.EXCHANGE_RATE);
				request.put("PREQ_STAT", master.PREQ_STAT);
				request.put("START_DATE", master.START_DATE);
				request.put("PREQ_ID", master.PREQ_ID);
				request.put("STATUS_NO", master.STATUS_NO);
				request.put("SQL_STATE", Model.SQL_STATE_UPDATE);
			}

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {

			Map result = dao.in1002PurreqPreUpdate(master);
			//String sqlDate = result.get("P_OUT_START_DATE") != null ? result.get("P_OUT_START_DATE").toString() : null;
			
			Timestamp ts = (Timestamp) result.get("P_OUT_START_DATE");
			LocalDate localDate = ts.toLocalDateTime().toLocalDate();
			String startDate = localDate.toString();
			masterData.put("START_DATE", startDate);

			try {
				commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPurreq.class, masterData);
			} catch (Exception e) {
				System.out.println(e.getMessage());
			}

			request.put("START_DATE", null);
		}

		if (request.get("DTL_LIST") != null && (master.SQL_STATE != Model.SQL_STATE_INSERT || autoGenId != 1)) {
			List<Map<String, Object>> dtlList = saveInPurreqdtl(master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InPurreqdtl.class);
			request.put("DTL_LIST", dtlList);
		}

		if (request.get("DTL_LIST_SUPPLIER") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlSupplierRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST_SUPPLIER"), InPurreqsupplier.class);
			request.put("DTL_LIST_SUPPLIER", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}

		return request;

	}

	private <M extends Model, N extends Model> List<Map<String, Object>> saveInPurreqdtl(InPurreq master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InPurreqdtl dtl = objectMapper.convertValue(dtlData, InPurreqdtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.PREQ_NO = master.PREQ_NO;
				dtl = dao.purreqdtlPreInsert(master, dtl);

				dtl = modelService.save(dtlRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("dtl.PREQ_NO", dtl.PREQ_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				dtl = dao.purreqdtlPreUpdate(master, dtl, dtlData);
				modelService.save(dtlRepo, dtl);/*
												 * Note: for procedure return P_OUT_LAST_PUR_DATE which not update by
												 * common update
												 */

				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlRepo.deleteById(dtl.pickNo());
			}
		}

		return responseList;
	}

	public InPurreq checkNull(InPurreq master) {

		if (master.PREQ_DATE == null) {
			throw new IllegalArgumentException("Requisition Date cannot be blank!");
		}
		if (master.RECEIVE_STORE_NO == null) {
			throw new IllegalArgumentException("Receive Store  cannot be blank!");
		}
		if (master.PREQ_TO == null) {
			throw new IllegalArgumentException("Requisition To cannot be blank!");
		}
		if (master.REQ_BY == null) {
			throw new IllegalArgumentException("Required By cannot be blank, select one from list!");
		}

		return master;
	}

	@Transactional
	public Map procSubmitPurReq(Map<String, Object> data) {
		return dao.procSubmitPurReq(data);
	}

	@Transactional
	public void procPostInsert(Map<String, Object> data) {
		try {
			// check if already exist in child approval table
			boolean isExist = dao.checkIfChildExist(data);

			if (isExist == false) {
				dao.procPostInsert(data);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Transactional
	public InPurreq updateReqStat(InPurreq master) {

		masterRepo.updateReqStat(master.PREQ_NO, master.PREQ_STAT);

		return master;
	}

	@Transactional
	public boolean deletePreq(Long pReqNo) {

		List approvalList = purReqApprovalRepo.findAllByPreqNo(pReqNo);

		if (!approvalList.isEmpty()) {
			purReqApprovalRepo.deleteByPreqNo(pReqNo);
			entityManager.flush();
		}

		dtlSupplierRepo.delete(pReqNo);
		entityManager.flush();

		dtlRepo.delete(pReqNo);
		entityManager.flush();

		masterRepo.deleteById(pReqNo);
		return true;
	}

	@Transactional
	public Map procApproval(InPurreq master) {
		Map result = dao.procApproval(master);
		return result;

	}

	@Transactional
	public List<Map<String, Object>> saveApprovalList(List<Map<String, Object>> requestList) {
		ObjectMapper objectMapper = new ObjectMapper();
		Map<String, Object> request = requestList.get(0);
		Map<String, Object> masterData = modelService.filterByEntity(request, InPurReqApproval.class);

		InPurReqApproval inPurReqApproval = objectMapper.convertValue(masterData, InPurReqApproval.class);
		List approvalNoList = purReqApprovalRepo.findAllByPreqNo(inPurReqApproval.PREQ_NO);

		if (!approvalNoList.isEmpty()) {
			approvalNoList.forEach(approvalNo -> {
				purReqApprovalRepo.deleteByApprovalNo(Long.parseLong(approvalNo.toString()));
			});
		}

		List<Map<String, Object>> response = modelService.saveDtl(purReqApprovalRepo, requestList,
				InPurReqApproval.class);
		return response;
	}

	@Transactional
	public Map<String, Object> savePurchaseRequisition(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InPurreq.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InPurreqdtl.class));
		}
		if (request.get("DTL_LIST_SUPPLIER") != null) {
			masterData.put("DTL_LIST_SUPPLIER",
					modelService.getDtlList(request, "DTL_LIST_SUPPLIER", InPurreqsupplier.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InPurreq master = objectMapper.convertValue(masterData, InPurreq.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.PREQ_ID = keyDao.getId("IN_PURREQ", "PREQ_ID", null, null, "P", "4");
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(InPurreq.class), master.pickNo());
			request.put("PREQ_ID", master.PREQ_ID);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InPurreq.class, masterData);
		}

		if (master.DTL_LIST != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InPurreqdtl.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.DTL_LIST_SUPPLIER != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(purReqSupplierRepo, master,
					(List<Map<String, Object>>) request.get("DTL_LIST"), InPurreqsupplier.class);

			request.put("DTL_LIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			master = modelService.save(masterRepo, master);
		}

		return request;
	}

	public List<Map<String, Object>> getInLastPurchaseList(List<Map<String, Object>> masterList) {
		List<Map<String, Object>> resultList = new ArrayList<>();

		for (Map<String, Object> data : masterList) {

			data = dao.getInLastPurchaseList(data);
			resultList.add(data);
		}
		return resultList;

	}

	private InPurreq inPurreqPreInsert(InPurreq master) {

		Map result = dao.in1002PurreqPreInsert(master);

		// Currency No
		master.CUR_NO = result.get("P_OUT_CUR_NO") != null ? Long.parseLong(result.get("P_OUT_CUR_NO").toString())
				: null;

		// Exchange Rate
		master.EXCHANGE_RATE = result.get("P_OUT_EXCHANGE_RATE") != null
				? Double.parseDouble(result.get("P_OUT_EXCHANGE_RATE").toString())
				: null;

		// PR Status
		master.PREQ_STAT = result.get("P_OUT_PREQ_STAT") != null ? result.get("P_OUT_PREQ_STAT").toString() : null;

		if (result.get("P_OUT_START_DATE") != null) {
			Object dbDate = result.get("P_OUT_START_DATE");

			if (dbDate instanceof java.sql.Timestamp) {

				java.sql.Timestamp ts = (java.sql.Timestamp) dbDate;
				master.START_DATE = new java.sql.Date(ts.getTime());

			} else {

				// Fallback for String value: "2026-01-06 06:00:00.0"
				String dateString = dbDate.toString();
				DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.S");

				LocalDateTime ldt = LocalDateTime.parse(dateString, formatter);
				master.START_DATE = java.sql.Date.valueOf(ldt.toLocalDate());
			}
		}

		// PR ID
		master.GROUP_NO = result.get("P_OUT_GROUP_NO") != null ? Long.parseLong(result.get("P_OUT_GROUP_NO").toString())
				: null;

		master.PREQ_ID = result.get("P_OUT_PREQ_ID") != null ? result.get("P_OUT_PREQ_ID").toString() : null;

		// Status No
		master.STATUS_NO = result.get("P_OUT_STATUS_NO") != null
				? Double.parseDouble(result.get("P_OUT_STATUS_NO").toString())
				: null;

		return master;
	}

//	private InPurreq inPurreqPreInsert(InPurreq master) {
//		Map result = dao.in1002PurreqPreInsert(master);
//		master.CUR_NO = result.get("P_OUT_CUR_NO") != null ? Long.parseLong(result.get("P_OUT_CUR_NO").toString())
//				: null;
//		master.EXCHANGE_RATE = result.get("P_OUT_EXCHANGE_RATE") != null
//				? Double.parseDouble(result.get("P_OUT_EXCHANGE_RATE").toString())
//				: null;
//		master.PREQ_STAT = result.get("P_OUT_PREQ_STAT") != null ? result.get("P_OUT_PREQ_STAT").toString() : null;
//		String dateString = result.get("P_OUT_START_DATE") != null ? result.get("P_OUT_START_DATE").toString() : null;
//		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//		LocalDate localDate = LocalDate.parse(dateString, formatter);
//		Date sqlDate = Date.valueOf(localDate);
//		master.START_DATE = sqlDate;
//
//		master.PREQ_ID = result.get("P_OUT_PREQ_ID") != null ? result.get("P_OUT_PREQ_ID").toString() : null;
//		master.STATUS_NO = result.get("P_OUT_STATUS_NO") != null
//				? Double.parseDouble(result.get("P_OUT_STATUS_NO").toString())
//				: null;
//
//		return master;
//	}

}
