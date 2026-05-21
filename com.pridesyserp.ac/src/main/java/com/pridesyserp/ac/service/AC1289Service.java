/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1289Dao;
import com.pridesyserp.ac.jpa.entity.AcEmpCostcenter;
import com.pridesyserp.ac.jpa.repo.AcEmpCostcenterRepo;
import com.pridesyserp.ac.model.EmpCostcenter;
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
public class AC1289Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    AcEmpCostcenterRepo masterRepo;
    @Autowired
       private AC1289Dao dao;

    @Transactional
    public List<AcEmpCostcenter> saveCostCenter1(List<AcEmpCostcenter> masterList) {

        for (AcEmpCostcenter data : masterList) {

            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(masterRepo, data);

        }

       return modelService.saveDtls(masterRepo, masterList);
     ///   return masterList;
    }
    
   
    @Transactional
    public List<EmpCostcenter> save(List<EmpCostcenter> dataList) {
        List<EmpCostcenter> resultdata = new ArrayList<>();
        for (EmpCostcenter data : dataList) {
            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.COMPANY_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
            // dao.saveVoucherTypes(vType);

            EmpCostcenter datasave = dao.saveAcEmpCostcenter(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }

}
