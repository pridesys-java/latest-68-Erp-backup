package com.pridesyserp.fs.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.fs.dao.Fs1001Dao;
import com.pridesyserp.fs.jpa.entity.InItemsrl;
import com.pridesyserp.fs.jpa.entity.InTrn;
import com.pridesyserp.fs.jpa.entity.InTrndtl;
import com.pridesyserp.fs.jpa.entity.SlCollection;
import com.pridesyserp.fs.jpa.repo.FsCollectionRepo;
import com.pridesyserp.fs.jpa.repo.FsInItemsrlRepo;
import com.pridesyserp.fs.jpa.repo.FsInTrnRepo;
import com.pridesyserp.fs.jpa.repo.FsInTrndtlRepo;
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
public class Fs1001Service {

	@Autowired
	private ModelService modelService;

	@Autowired
	private FsInTrnRepo masterRepo;

	@Autowired
	private FsInTrndtlRepo dtlRepo;

	@Autowired
	private FsInItemsrlRepo itemsrlRepo;

	@Autowired
	private FsCollectionRepo collectionRepo;

	@Autowired
	SpRepo spRepo;

	@Autowired
	Fs1001Dao dao;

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

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);

		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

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
			Map<String, Object> param = new HashMap<>();
			param.put("p_seq", "S_BM_SI_NO");
			Number getDocNo = spRepo.callFunctionNumber("f_pkno_sequence", param);
			master.GEN_DOC_NO = Long.parseLong(getDocNo.toString());

			master = modelService.save(masterRepo, master);

			try {
				entityManager.flush();
			} catch (Exception e) {
				Throwable cause = e;
				while (cause != null) {
					if (cause instanceof java.sql.SQLException) {
						java.sql.SQLException sqlEx = (java.sql.SQLException) cause;
						String oracleMsg = "ORA-" + (sqlEx.getErrorCode() * -1) + ": " + sqlEx.getMessage();
						throw new IllegalArgumentException(oracleMsg);
					}
					cause = cause.getCause();
				}

				throw new IllegalArgumentException(e.getMessage());
			}

			dao.inTrnPostInsert(master);

			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("TRN_ID", master.TRN_ID);
			request.put("SALES_TYPE", master.SALES_TYPE);
			request.put("GEN_DOC_NO", master.GEN_DOC_NO);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {

			dao.inTrnPreUpdate(master);

			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);

			dao.inTrnPostUpdate(master);

		}

		if (request.get("IN_TRNDTL") != null) {
			List<Map<String, Object>> dtlList = saveTrnDtls(master,
					(List<Map<String, Object>>) request.get("IN_TRNDTL"), InTrndtl.class, pVoucherFlag);

			request.put("IN_TRNDTL", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {

			dao.inTrnPreDelete(master);

			masterRepo.deleteById(master.pickNo());
		}

		if (sqlState == Model.SQL_STATE_INSERT) {

			dao.inTrnVoucherPost(master);

		}

		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveTrnDtls(InTrn master,
			List<Map<String, Object>> dtlList, Class<N> entityClass, Long pVoucherFlag) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InTrndtl dtl = objectMapper.convertValue(dtlData, InTrndtl.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				
				dao.inTrnDtlPreInsert(master, dtl);
				
				dtl = modelService.save(dtlRepo, dtl);
				
				try {
					entityManager.flush();
				} catch (Exception e) {
					Throwable cause = e;
					while (cause != null) {
						if (cause instanceof java.sql.SQLException) {
							java.sql.SQLException sqlEx = (java.sql.SQLException) cause;
							String oracleMsg = "ORA-" + (sqlEx.getErrorCode() * -1) + ": " + sqlEx.getMessage();
							throw new IllegalArgumentException(oracleMsg);
						}
						cause = cause.getCause();
					}

					throw new IllegalArgumentException(e.getMessage());
				}

				dao.inTrnDtlPostInsert(dtl, master, pVoucherFlag);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("TRN_NO", dtl.TRN_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				
				dao.inTrnDtlPreUpdate(master, dtl);
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				try {
					entityManager.flush();
				} catch (Exception e) {
					Throwable cause = e;
					while (cause != null) {
						if (cause instanceof java.sql.SQLException) {
							java.sql.SQLException sqlEx = (java.sql.SQLException) cause;
							String oracleMsg = "ORA-" + (sqlEx.getErrorCode() * -1) + ": " + sqlEx.getMessage();
							throw new IllegalArgumentException(oracleMsg);
						}
						cause = cause.getCause();
					}

					throw new IllegalArgumentException(e.getMessage());
				}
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
		List<Map<String, Object>> response = modelService.saveDtl(itemsrlRepo, request, InItemsrl.class);
		return response;

	}

	@Transactional
	public List<Map<String, Object>> saveSlCollection(List<Map<String, Object>> request) {
		List<Map<String, Object>> response = modelService.saveDtl(collectionRepo, request, SlCollection.class);
		return response;
	}

	public List<Map> getSlSalesType() {
		List<Map> result = masterRepo.getSlSalesType();
		return result;
	}

}
