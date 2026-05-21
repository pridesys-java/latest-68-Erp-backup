/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ac.dao.AC1321Dao;
import com.pridesyserp.ac.jpa.entity.AcMultiCurrencySetup;
import com.pridesyserp.ac.jpa.entity.AcMultiCurrencySetupDtl;
import com.pridesyserp.ac.jpa.repo.AcMultiCurrencySetupDtlRepo;
import com.pridesyserp.ac.jpa.repo.AcMultiCurrencySetupRepo;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AC1321Service {
    
    @Autowired
    AuthService auth;
    
    @Autowired
    ModelService modelService;
    
    @Autowired
    AcMultiCurrencySetupRepo masterRepo;

    @Autowired
    AcMultiCurrencySetupDtlRepo masterRepo2;

    @Autowired
    SpRepo spRepo;

    @Autowired
    AC1321Dao dao;

    @Autowired
    KeyDao keyDao;
    
    @Autowired
    private CommonService commonService;

    @Transactional
	public Map<String, Object> saveAcMultiCurrencySetup(Map<String, Object> request) {

		Map<String, Object> masterData = modelService.filterByEntity(request, AcMultiCurrencySetup.class);
		ObjectMapper objectMapper = new ObjectMapper();
		AcMultiCurrencySetup master = objectMapper.convertValue(masterData, AcMultiCurrencySetup.class);

		if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
			modelService.bindAccessInfoWithNoWhenInsert(master);
			master = modelService.save(masterRepo, master);

			request.put(commonService.getPkName(AcMultiCurrencySetup.class), master.pickNo());
			request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

		} else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
			commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), AcMultiCurrencySetup.class, masterData);
		}

		if (request.get("AcMultiCurrencySetupDtl") != null) {

			List<Map<String, Object>> dtlList = modelService.saveDtl(masterRepo2, master, (List<Map<String, Object>>) request.get("AcMultiCurrencySetupDtl"),
					AcMultiCurrencySetupDtl.class);

			request.put("AcMultiCurrencySetupDtl", dtlList);

		}

		if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
			masterRepo.deleteById(master.pickNo());
		}
		return request;

	}
    
//    public AcMultiCurrencySetup saveAcMultiCurrencySetup(AcMultiCurrencySetup data) {
//
//        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
//            data = modelService.save(masterRepo, data);
//        }
//        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
//            modelService.bindAccessInfoWithNoWhenInsert(data);
//            data = modelService.save(masterRepo, data);
//        }
//        if (!data.AcMultiCurrencySetupDtl.isEmpty() && data.AcMultiCurrencySetupDtl.size()>0){
//            data.AcMultiCurrencySetupDtl = modelService.saveDtls(masterRepo2,data,data.AcMultiCurrencySetupDtl);
//        }
//
//        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
//             masterRepo.deleteById(data.pickNo());
//        }
//        return data;
//    }
    
    @Transactional
    public boolean delete(Long id) {
           masterRepo.deleteById(id);
        return true;
    }
    
}
