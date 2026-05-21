/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1010Dao;
import com.pridesyserp.in.dao.IN1066Dao;
import com.pridesyserp.in.jpa.entity.InItemsrl;
import com.pridesyserp.in.jpa.entity.InLocation;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import com.pridesyserp.in.jpa.repo.InItemsrlRepo;
import com.pridesyserp.in.jpa.repo.InLocationRepo;
import com.pridesyserp.in.jpa.repo.InTrnRepo;
import com.pridesyserp.in.jpa.repo.InTrndtlRepo;

import lombok.RequiredArgsConstructor;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.Id;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
@RequiredArgsConstructor
public class IN1066Service {

	private final AuthService auth;
	private final InTrnRepo masterRepo;
	private final InTrndtlRepo dtlRepo;
	private final InLocationRepo dtlLocationRepo;
	private final InItemsrlRepo dtlItemsrlRepo;
	private final ModelService modelService;
	private final IN1066Dao dao;
	private final KeyDao keyDao;
	private final CommonService commonService;
	@PersistenceContext
	EntityManager entityManager;

	@Transactional
	public Map<String, Object> save(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, InTrn.class);
		if (request.get("DTL_LIST") != null) {
			masterData.put("DTL_LIST", modelService.getDtlList(request, "DTL_LIST", InTrndtl.class));
		}
		if (request.get("DTL_LIST_LOCATION") != null) {
			masterData.put("DTL_LIST_LOCATION",
					modelService.getDtlList(request, "DTL_LIST_LOCATION", InLocation.class));
		}
		if (request.get("DTL_LIST_ITEM_SRL") != null) {
			masterData.put("DTL_LIST_ITEM_SRL", modelService.getDtlList(request, "DTL_LIST_ITEM_SRL", InItemsrl.class));
		}

		ObjectMapper objectMapper = new ObjectMapper();
		InTrn master = objectMapper.convertValue(masterData, InTrn.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master.TRN_ID = "TRNMCI" + master.TRN_NO;

			master = modelService.save(masterRepo, master);
			entityManager.flush();
			request.put(commonService.getPkName(InTrn.class), master.pickNo());
			request.put("TRN_ID", master.TRN_ID);
			request.put("ISSUED_FLAG", master.ISSUED_FLAG);
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), InTrn.class, masterData);
			entityManager.flush();
		}

		if (request.get("DTL_LIST") != null) {
			List<Map<String, Object>> dtlList = saveTrnDtl(master, (List<Map<String, Object>>) request.get("DTL_LIST"));

			request.put("DTL_LIST", dtlList);
		}
		if (request.get("DTL_LIST_LOCATION") != null) {
			List<Map<String, Object>> locList = saveLocationDtls(master,
					(List<Map<String, Object>>) request.get("DTL_LIST_LOCATION"), InLocation.class);

			request.put("DTL_LIST_LOCATION", locList);
		}
		if (request.get("DTL_LIST_ITEM_SRL") != null) {
			List<Map<String, Object>> srlList = saveSrlDtls(master,
					(List<Map<String, Object>>) request.get("DTL_LIST_ITEM_SRL"), InItemsrl.class);

			request.put("DTL_LIST_ITEM_SRL", srlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.delete(master);
		}
		return request;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveTrnDtl(InTrn master,
			List<Map<String, Object>> dtlList) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, InTrndtl.class);
			InTrndtl dtlTrn = objectMapper.convertValue(dtlData, InTrndtl.class);

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtlTrn.TRN_NO = master.TRN_NO;
				modelService.bindAccessInfoWithNoWhenInsert(dtlTrn);
				dtlTrn = modelService.save(dtlRepo, dtlTrn);
				entityManager.flush();

				dtlTrn.TRN_DATE = master.TRN_DATE;
				dtlTrn.CURR_BU = master.CURR_BU;
				dtlTrn.REF_COMPANY_NO = master.REF_COMPANY_NO;
				dtlTrn.TRN_BU = master.TRN_BU;
				dtlTrn.PRM_FROM_COMPANY_NO=master.COMPANY_NO;
				dao.in1066TrndPostInsert(dtlTrn);

				data.put(commonService.getPkName(InTrndtl.class), dtlTrn.pickNo());
				data.put("TRN_NO", master.TRN_NO);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

			} else if ((dtlTrn.SQL_STATE == Model.SQL_STATE_UPDATE)) {

				commonService.updateBySqlQueryForDynamicJson(dtlTrn.pickTableName(), InTrndtl.class, dtlData);
				entityManager.flush();

				dtlTrn.TRN_DATE = master.TRN_DATE;
				dtlTrn.CURR_BU = master.CURR_BU;
				dtlTrn.REF_COMPANY_NO = master.REF_COMPANY_NO;
				dtlTrn.TRN_BU = master.TRN_BU;
				dtlTrn.PRM_FROM_COMPANY_NO=master.COMPANY_NO;
				dao.in1066TrndPostUpdate(dtlTrn);
			}

			if (dtlTrn.SQL_STATE == Model.SQL_STATE_DELETE) {
				dao.in1066TrndPreDelete(dtlTrn);
				dtlRepo.deleteById(dtlTrn.TRND_NO);
			}

			responseList.add(data);
		}

		return responseList;
	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveSrlDtls(InTrn master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InItemsrl dtlSrl = objectMapper.convertValue(dtlData, InItemsrl.class);

			if (dtlSrl.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtlSrl);
				dtlSrl = modelService.save(dtlItemsrlRepo, dtlSrl);
				entityManager.flush();
				dao.in1066ItemsrlPostInsert(master, dtlSrl);

				data.put(commonService.getPkName(entityClass), dtlSrl.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlSrl.pickTableName(), entityClass, dtlData);
				entityManager.flush();
				responseList.add(data);
			} else if (dtlSrl.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlItemsrlRepo.deleteById(dtlSrl.pickNo());
			}
		}

		return responseList;

	}

	@Transactional
	private <M extends Model, N extends Model> List<Map<String, Object>> saveLocationDtls(InTrn master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			InLocation dtlLoc = objectMapper.convertValue(dtlData, InLocation.class);

			if (dtlLoc.SQL_STATE == Model.SQL_STATE_INSERT) {
				modelService.bindAccessInfoWithNoWhenInsert(dtlLoc);
				dtlLoc = modelService.save(dtlLocationRepo, dtlLoc);

				data.put(commonService.getPkName(entityClass), dtlLoc.pickNo());
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtlLoc.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtlLoc.pickTableName(), entityClass, dtlData);
				responseList.add(data);
			} else if (dtlLoc.SQL_STATE == Model.SQL_STATE_DELETE) {
				dtlLocationRepo.deleteById(dtlLoc.pickNo());
			}
		}

		return responseList;
	}

	@Transactional
	public List<Map<String, Object>> saveLocation(List<Map<String, Object>> request) {
		return modelService.saveDtl(dtlLocationRepo, request, InLocation.class);
	}

	@Transactional
	public List<Map<String, Object>> saveItemSrl(List<Map<String, Object>> request) {
		return modelService.saveDtl(dtlItemsrlRepo, request, InItemsrl.class);
	}

	@Transactional
	public boolean deleteByTrnNo(Long trnNo) {
		dtlLocationRepo.deleteByTrnNo(trnNo);
		dtlItemsrlRepo.deleteByTrnNo(trnNo);
		dtlRepo.deleteByTrnNo(trnNo);
		masterRepo.deleteById(trnNo);

		return true;
	}

	@Transactional
	public boolean deleteByTrndNo(Long trndNo) {
		dtlLocationRepo.delete(trndNo);
		dtlItemsrlRepo.delete(trndNo);
		dtlRepo.deleteById(trndNo);

		return true;
	}

}
