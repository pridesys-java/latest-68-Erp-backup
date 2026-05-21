/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1013Dao;
import com.pridesyserp.ac.model.CostCenter;
import com.pridesyserp.ac.model.CostCompany;
import com.pridesyserp.ac.model.CostModule;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;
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
public class AC1013Service 
{
@Autowired
    AuthService auth;

    @Autowired
    private AC1013Dao dao;

    @Transactional
    public CostCenter saveCostCenter(CostCenter data) {
      
        data.SS_CREATOR = auth.getUserNo();
        data.SS_OG_NO = auth.getCompanyNo();
        data.COMPANY_NO = auth.getCompanyNo();
        data.SS_MODIFIER = auth.getUserNo();

        if (data.SQL_STATE != KEY.SQL_DELETE) {
            data = dao.saveCostCenter(data);
        }

        if (data.DTL_LIST != null) {
            data.DTL_LIST = this.saveCostCompany(data.DTL_LIST, data.COST_NO);
        }
        
          if (data.MODULE_DTL_LIST != null) {
            data.MODULE_DTL_LIST = this.saveCostModule(data.MODULE_DTL_LIST, data.COST_NO);
        }

        return data;
    }

    public List<CostCompany> saveCostCompany(List<CostCompany> dataList, Long costNo) {
        List<CostCompany> resultdata = new ArrayList<>();
        for (CostCompany data : dataList) {
            data.COST_NO = costNo;
            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.SS_COMPANY_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
            CostCompany datasave = dao.saveCostCompany(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }
    
    
     public List<CostModule> saveCostModule(List<CostModule> dataList, Long costNo) {
        List<CostModule> resultdata = new ArrayList<>();
        for (CostModule data : dataList) {
            data.COST_NO = costNo;
            data.SS_CREATOR = auth.getUserNo();
            data.SS_OG_NO = auth.getCompanyNo();
            data.COMPANY_NO = auth.getCompanyNo();
            data.SS_MODIFIER = auth.getUserNo();
            CostModule datasave = dao.saveCostModule(data);

            if (datasave.SQL_STATE != KEY.SQL_DELETE) {
                resultdata.add(datasave);
            }

        }
        return resultdata;
    }

 @Transactional
    public String deleteCostCenter(String costNo) {
        dao.CostCenterDelete(costNo);

        return "";
    }
     
    @Transactional
    public List getCostCenter(CostCenter data) {
       List result= dao.getCostCenter(data);

        return result;
    }
     
    
     
    }


