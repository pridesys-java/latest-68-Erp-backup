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
import com.pridesyserp.sa.dao.SA1018Dao;
import com.pridesyserp.sa.jpa.entity.SaMultiCurrencySetup;
import com.pridesyserp.sa.jpa.entity.SaMultiCurrencySetupDtl;
import com.pridesyserp.sa.jpa.repo.SaMultiCurrencySetupDtlRepo;
import com.pridesyserp.sa.jpa.repo.SaMultiCurrencySetupRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
public class SA1018Service {
    
    @Autowired
    AuthService auth;
    
    @Autowired
    ModelService modelService;
    
    @Autowired
    SaMultiCurrencySetupRepo masterRepo;

    @Autowired
    SaMultiCurrencySetupDtlRepo masterRepo2;

    @Autowired
    SpRepo spRepo;

    @Autowired
    SA1018Dao dao;

    @Autowired
    KeyDao keyDao;

    @Autowired
    private CommonService commonService;

    @Transactional
    public Map<String, Object> saveSaMultiCurrencySetup(Map<String, Object> request) {

        Map<String, Object> masterData = modelService.filterByEntity(request, SaMultiCurrencySetup.class);
        ObjectMapper objectMapper = new ObjectMapper();
        SaMultiCurrencySetup master = objectMapper.convertValue(masterData, SaMultiCurrencySetup.class);

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            master = modelService.bindAccessInfoWithNoWhenInsert(master);
            master = modelService.save(masterRepo, master);

            request.put(commonService.getPkName(SaMultiCurrencySetup.class), master.pickNo());
            request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaMultiCurrencySetup.class, masterData);
        }

        if (request.get("SaMultiCurrencySetupDtl") != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(masterRepo2, master,
                    (List<Map<String, Object>>) request.get("SaMultiCurrencySetupDtl"), SaMultiCurrencySetupDtl.class);

            request.put("SaMultiCurrencySetupDtl", dtlList);
        }

        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(master.pickNo());
        }

        return request;
    }
    
    @Transactional
    public boolean delete(Long id) {
           masterRepo.deleteById(id);
        return true;
    }
    
}
