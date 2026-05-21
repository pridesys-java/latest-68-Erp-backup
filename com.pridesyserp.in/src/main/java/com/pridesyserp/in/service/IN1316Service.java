/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1316Dao;
import com.pridesyserp.in.jpa.entity.InPurgroupDtl;
import com.pridesyserp.in.jpa.repo.InPurgroupDtlRepo;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
//#IMPORT_SECTION#

@Service
public class IN1316Service {

    @Autowired
    AuthService auth;

    @Autowired
    ModelService modelService;

    @Autowired
    IN1316Dao in1316dao;

    @Autowired
    InPurgroupDtlRepo inPurgroupDtlRepo;

    @Transactional
    public String save(List<Map<String, Object>> dtlList) {

//        List<Map<String, Object>> updatedParams = dtlList.stream()
//                .map(p -> {
//                    Map<String, Object> updatedDetail = new HashMap<>(p);
//                    return updatedDetail;
//                })
//                .collect(Collectors.toList());

        dtlList.forEach(in1316dao::saveDtl);

        return "200";
    }
    
    @Transactional
    public String delete(InPurgroupDtl inPurgroupDtl) {
        
        if(inPurgroupDtl.SQL_STATE == Model.SQL_STATE_DELETE) {
            inPurgroupDtlRepo.deleteById(inPurgroupDtl.pickNo());
        }
        
        return "200";
    }

    //#API_SECTION#
}
