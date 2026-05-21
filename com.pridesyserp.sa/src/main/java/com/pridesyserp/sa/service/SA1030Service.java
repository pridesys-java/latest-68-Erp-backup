/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.dao.SA1030Dao;
import com.pridesyserp.sa.jpa.entity.SaBu;
import com.pridesyserp.sa.jpa.entity.SaBuDtl;
import com.pridesyserp.sa.jpa.entity.SaHrBuchecklist;
import com.pridesyserp.sa.jpa.repo.SaBuDtlRepo;
import com.pridesyserp.sa.jpa.repo.SaBuRepo;
import com.pridesyserp.sa.jpa.repo.SaHrBuchecklistRepo;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class SA1030Service {
	private final ModelService modelService;
	private final SaBuRepo masterRepo;
	private final SaBuDtlRepo dtlRepo;
	private final SA1030Dao dao;
	private final CommonService commonService;
	private final SaHrBuchecklistRepo buchecklistRep;

	@Transactional
	public Map<String, Object> saveSaBu(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, SaBu.class);
		ObjectMapper objectMapper = new ObjectMapper();
		SaBu master = objectMapper.convertValue(masterData, SaBu.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);
			dao.updateTree(master);

			request.put(commonService.getPkName(SaBu.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaBu.class, masterData);
		}

		if (request.get("SaBuDtl") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
					(List<Map<String, Object>>) request.get("SaBuDtl"), SaBuDtl.class);

			request.put("SaBuDtl", dtlList);
		}
		if (request.get("HR_BUCHECKLIST") != null) {
			List<Map<String, Object>> dtlList = modelService.saveDtl(buchecklistRep, master,
					(List<Map<String, Object>>) request.get("HR_BUCHECKLIST"), SaHrBuchecklist.class);

			request.put("HR_BUCHECKLIST", dtlList);
		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}

		return request;
	}

	@Transactional
	public boolean delete(Long buNo) {
		dtlRepo.delete(buNo);
		masterRepo.deleteById(buNo);
		return true;
	}

}
