/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1099Dao;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import com.pridesyserp.hr.jpa.repo.HrIncrementRepo;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1099Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrIncrementRepo masterRepo;

    @Autowired
    HR1099Dao dao;

    @Transactional
    public List<HrIncrement> saveIncrement(List<HrIncrement> masterList) {

        for (HrIncrement data : masterList) {

            if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
                Map result = dao.processIncrementInsert(data);
                data.OUT_REF = ParserUtils.getString(result, "P_OUT_REF");
                data.OUT_STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");
                data.OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");
                result = dao.processPostInsert(data);
                data.POST_OUT_REF = ParserUtils.getString(result, "P_OUT_REF");
                data.POST_OUT_STATUS = ParserUtils.getLong(result, "P_OUT_STATUS");
                data.POST_OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");

            } else if (data.SQL_STATE == Model.SQL_STATE_DELETE) {

                dao.processPreDelete(data);
                masterRepo.deleteById(data.INCREMENT_NO);
                dao.processPostDelete(data);
            }
        }
        return masterList;
    }
    
    
    

    public List<HrIncrement> processIncrement(List<HrIncrement> masterList) {

        for (HrIncrement data : masterList) {

            dao.processApplyDdefIncrement(data);

        }
        return masterList;
    }
    
    public List<HrIncrement> processMassDelete(List<HrIncrement> masterList) {

        for (HrIncrement data : masterList) {

            dao.processMassDelete(data);

        }
        return masterList;
    }

}
