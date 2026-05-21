package com.pridesyserp.sl.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1042Dao;
import com.pridesyserp.sl.jpa.entity.SlCollection;
import com.pridesyserp.sl.jpa.entity.SlInItemsrl;
import com.pridesyserp.sl.jpa.entity.SlInTrn;
import com.pridesyserp.sl.jpa.entity.SlInTrndtl;
import com.pridesyserp.sl.jpa.repo.SlCollectionRepo;
import com.pridesyserp.sl.jpa.repo.SlInItemsrlRepo;
import com.pridesyserp.sl.jpa.repo.SlInTrnRepo;
import com.pridesyserp.sl.jpa.repo.SlInTrndtlRepo;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class Sl1042Service {

	@Autowired
	private ModelService modelService;

	@Autowired
	private SlInTrnRepo masterRepo;

	@Autowired
	private SlInTrndtlRepo dtlRepo;

	@Autowired
	private SlInItemsrlRepo itemsrlRepo;

	@Autowired
	SlCollectionRepo collectionRepo;

	@Autowired
	SpRepo spRepo;

	@Autowired
	SL1042Dao dao;

	@Autowired
	private CommonService commonService;

	@PersistenceContext
	private EntityManager entityManager;

	@Transactional
	public Map<String, Object> slInTrnSingle(Map<String, Object> request) {
		Long pVoucherFlag = 0L;
		if (request.get("PROVISION_VOUCHER_FLAG") != null) {
			pVoucherFlag = Long.parseLong(request.get("PROVISION_VOUCHER_FLAG").toString());
		}

		Map<String, Object> masterData = modelService.filterByEntity(request, SlInTrn.class);
		if (request.get("IN_TRNDTL") != null) {
			masterData.put("IN_TRNDTL", modelService.getDtlList(request, "IN_TRNDTL", SlInTrndtl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		SlInTrn master = objectMapper.convertValue(masterData, SlInTrn.class);

		Long sqlState = 0L;

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			sqlState = Model.SQL_STATE_INSERT;
			modelService.bindAccessInfoWithNoWhenInsert(master);
			Map<String, Object> trnIdAndTrnType = dao.getTrnIdAndTrnType(master);

			if (trnIdAndTrnType != null && trnIdAndTrnType.get("P_OUT_TRN_ID") != null) {
				master.TRN_ID = trnIdAndTrnType.get("P_OUT_TRN_ID").toString();
			} else {
				throw new IllegalArgumentException("TRN_ID not found from stored procedure PG_SL1042_GENERATE_TRNID");
			}

			if (trnIdAndTrnType != null && trnIdAndTrnType.get("P_OUT_SALES_TYPE") != null) {
				master.SALES_TYPE = trnIdAndTrnType.get("P_OUT_SALES_TYPE").toString();
			}
			if (pVoucherFlag != 0L) {
				Map<String, Object> param = new HashMap<>();
				param.put("p_seq", "S_BM_SI_NO");
				Number getDocNo = spRepo.callFunctionNumber("f_pkno_sequence", param);
				master.GEN_DOC_NO = Long.parseLong(getDocNo.toString());
			}
			
			master = modelService.save(masterRepo, master);
			if (pVoucherFlag != 0L) {
				dao.inTrnPostInsert(master);
			}
			request.put(commonService.getPkName(SlInTrn.class), master.pickNo());
			request.put("TRN_ID", master.TRN_ID);
			request.put("SALES_TYPE", master.SALES_TYPE);
			request.put("GEN_DOC_NO", master.GEN_DOC_NO);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			if (pVoucherFlag != 0L) {
				dao.inTrnPreUpdate(master);
			}

			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SlInTrn.class, masterData);

			if (pVoucherFlag != 0L) {
				dao.inTrnPostUpdate(master);
			}
		}

		if (master.IN_TRNDTL != null) {
			List<Map<String, Object>> dtlList = saveTrnDtls(master,
					(List<Map<String, Object>>) request.get("IN_TRNDTL"), SlInTrndtl.class, pVoucherFlag);

			request.put("IN_TRNDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			if (pVoucherFlag != 0L) {
				dao.inTrnPreDelete(master);
			}

			masterRepo.deleteById(master.pickNo());
		}

		if (sqlState == Model.SQL_STATE_INSERT) {
//			entityManager.flush();
			if (pVoucherFlag != 0L) {
				dao.inTrnVoucherPost(master);
			}
		}

		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveTrnDtls(SlInTrn master,
			List<Map<String, Object>> dtlList, Class<N> entityClass, Long pVoucherFlag) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			SlInTrndtl dtl = objectMapper.convertValue(dtlData, SlInTrndtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl = modelService.save(dtlRepo, dtl);
				entityManager.flush();
				dao.inTrnDtlPostInsert(dtl, master, pVoucherFlag);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("TRN_NO", dtl.TRN_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				dao.inTrnDtlPostUpdate(dtl, pVoucherFlag);
				responseList.add(data);
			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.inTrnDtlPreDelete(master, dtl, pVoucherFlag);
				dtlRepo.delete(dtl);
			}
		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> slInItemsrlList(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(itemsrlRepo, request, SlInItemsrl.class);
		return response;

	}

	@Transactional
	public List<Map<String, Object>> saveSlCollection(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(collectionRepo, request, SlCollection.class);
		return response;
	}

}
