/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.jpa.entity.SaBenefit;
import com.pridesyserp.sa.jpa.entity.SaBenefitDirect;
import com.pridesyserp.sa.jpa.entity.SaBenefitForcast;
import com.pridesyserp.sa.jpa.entity.SaBenefitIndirect;
import com.pridesyserp.sa.jpa.entity.SaFactorSetup;
import com.pridesyserp.sa.jpa.repo.SaBenefitDirectRepo;
import com.pridesyserp.sa.jpa.repo.SaBenefitForcastRepo;
import com.pridesyserp.sa.jpa.repo.SaBenefitIndirectRepo;
import com.pridesyserp.sa.jpa.repo.SaBenefitRepo;

import lombok.RequiredArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Service
@RequiredArgsConstructor
public class SA1039Service {

	private final ModelService modelService;
	private final KeyDao keyDao;
	private final SaBenefitRepo masterRepo;
	private final SaBenefitDirectRepo directRepo;
	private final SaBenefitIndirectRepo indirectRepo;
	private final SaBenefitForcastRepo forcastRepo;
	private final CommonService commonService;

	@Transactional
	public Map<String, Object> saveSaBenefit(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaBenefit.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaBenefit master = objectMapper.convertValue(masterData, SaBenefit.class);

		if (request.get("SaBenefitDirect") != null) {
			List<Map<String, Object>> list = saveDirectList(master,
					(List<Map<String, Object>>) request.get("SaBenefitDirect"), SaBenefitDirect.class);

			request.put("SaBenefitDirect", list);
		}
		if (request.get("SaBenefitIndirect") != null) {
			List<Map<String, Object>> list = saveIndirectList(master,
					(List<Map<String, Object>>) request.get("SaBenefitIndirect"), SaBenefitIndirect.class);

			request.put("SaBenefitIndirect", list);
		}
		if (request.get("SaBenefitForcast") != null) {
			List<Map<String, Object>> list = saveForCastList(master,
					(List<Map<String, Object>>) request.get("SaBenefitForcast"), SaBenefitForcast.class);

			request.put("SaBenefitForcast", list);
		}

		commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaBenefit.class, masterData);

		return request;
	}

	public <M extends Model, N extends Model> List<Map<String, Object>> saveDirectList(SaBenefit master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			SaBenefitDirect dtl = objectMapper.convertValue(dtlData, SaBenefitDirect.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.BENEFIT_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.DIRECT_ID = keyDao.getId("SA_ERPBENEFIT_DIRECT", "DIRECT_ID", 1L);

				dtl = modelService.save(directRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("BENEFIT_NO", dtl.BENEFIT_NO);
				data.put("DIRECT_ID", dtl.DIRECT_ID);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				directRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}

	public <M extends Model, N extends Model> List<Map<String, Object>> saveIndirectList(SaBenefit master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			SaBenefitIndirect dtl = objectMapper.convertValue(dtlData, SaBenefitIndirect.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.BENEFIT_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.INDIRECT_ID = keyDao.getId("SA_ERPBENEFIT_INDIRECT", "INDIRECT_ID", 1L);

				dtl = modelService.save(indirectRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("BENEFIT_NO", dtl.BENEFIT_NO);
				data.put("INDIRECT_ID", dtl.INDIRECT_ID);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				indirectRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}

	public <M extends Model, N extends Model> List<Map<String, Object>> saveForCastList(SaBenefit master,
			List<Map<String, Object>> dtlList, Class<N> entityClass) {

		List<Map<String, Object>> responseList = new ArrayList<>();
		ObjectMapper objectMapper = new ObjectMapper();

		for (Map<String, Object> data : dtlList) {
			Map<String, Object> dtlData = modelService.filterByEntity(data, entityClass);
			SaBenefitForcast dtl = objectMapper.convertValue(dtlData, SaBenefitForcast.class);

			if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
				dtl.BENEFIT_NO = master.pickNo();
				modelService.bindAccessInfoWithNoWhenInsert(dtl);
				dtl.FORECAST_ID = keyDao.getId("SA_ERPBENEFIT_FORECAST", "FORECAST_ID", 1L);
				dtl = modelService.save(forcastRepo, dtl);

				data.put(commonService.getPkName(entityClass), dtl.pickNo());
				data.put("BENEFIT_NO", dtl.BENEFIT_NO);
				data.put("FORECAST_ID", dtl.FORECAST_ID);
				data.put("SQL_STATE", Model.SQL_STATE_UPDATE);

				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
				commonService.updateBySqlQueryForDynamicJson(dtl.pickTableName(), entityClass, dtlData);
				responseList.add(data);

			} else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
				forcastRepo.deleteById(dtl.pickNo());
			}

		}

		return responseList;
	}

}
