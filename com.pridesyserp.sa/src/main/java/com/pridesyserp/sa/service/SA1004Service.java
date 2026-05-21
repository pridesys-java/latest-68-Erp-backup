/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.jpa.entity.SaLookup;
import com.pridesyserp.sa.jpa.entity.SaLookupdtl;
import com.pridesyserp.sa.jpa.entity.SaRole;
import com.pridesyserp.sa.jpa.entity.SaRoledtl;
import com.pridesyserp.sa.jpa.repo.SaRoleRepo;
import com.pridesyserp.sa.jpa.repo.SaRoledtlRepo;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
@Service
public class SA1004Service {
    

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    SaRoleRepo masterRepo;
    @Autowired
    SaRoledtlRepo dtlRepo;
    @Autowired
    private CommonService commonService;


    @org.springframework.transaction.annotation.Transactional
    public Map<String, Object> save(Map<String, Object> request) {

        Map<String, Object> masterData = modelService.filterByEntity(request, SaRole.class);
        ObjectMapper objectMapper = new ObjectMapper();
        SaRole master = objectMapper.convertValue(masterData, SaRole.class);

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            master = modelService.bindAccessInfoWithNoWhenInsert(master);
            master = modelService.save(masterRepo, master);

            request.put(commonService.getPkName(SaRole.class), master.pickNo());
            request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaRole.class, masterData);
        }

        if (request.get("DTL_LIST") != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master,
                    (List<Map<String, Object>>) request.get("DTL_LIST"), SaRoledtl.class);

            request.put("DTL_LIST", dtlList);
        }

        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(master.pickNo());
        }

        return request;
    }


    @Transactional
    public boolean delete(Long roleNo) {
        dtlRepo.delete(roleNo);
        masterRepo.deleteById(roleNo);
        return true;
        //ROLE_NO
    }

    

}
