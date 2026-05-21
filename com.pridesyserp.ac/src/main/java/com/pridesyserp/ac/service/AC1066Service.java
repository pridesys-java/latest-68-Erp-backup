/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1066Dao;
import com.pridesyserp.ac.jpa.entity.AcParticular;
import com.pridesyserp.ac.jpa.repo.AcParticularRepo;
import com.pridesyserp.ac.model.Particular;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class AC1066Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    AcParticularRepo masterRepo;
    
      @Autowired
       private AC1066Dao dao;

    @Transactional
    public List<AcParticular> saveParticular(List<AcParticular> masterList) {
//
//        for (AcParticular data : masterList) {
//
//            modelService.bindAccessInfoWithNoWhenInsert(data);
//            data = modelService.save(masterRepo, data);
//
//        }

        return modelService.saveDtls(masterRepo, masterList);
       // return masterList;
    }
    
    @Transactional
    public List<Particular> save(List<Particular> dataList) {
        List<Particular> resultdata = new ArrayList<>();
        for (Particular data : dataList) {
            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.COMPANY_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
            // dao.saveVoucherTypes(vType);

            Particular datasave = dao.saveParticular(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }

}
