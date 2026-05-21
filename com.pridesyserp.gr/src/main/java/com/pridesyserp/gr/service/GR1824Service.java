/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.gr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1824Dao;
import com.pridesyserp.gr.jpa.entity.GrInvoice;
import com.pridesyserp.gr.jpa.repo.GrInvoiceRepo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class GR1824Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    GrInvoiceRepo masterRepo;
    @Autowired
    GR1824Dao dao;

    @Transactional
    public List<GrInvoice> saveCommercialInvoiceRegister(List<GrInvoice> masterList) {

        return modelService.saveDtls(masterRepo, masterList);
    }

    public List<GrInvoice> procApprove(List<GrInvoice> dataList) {

        for (GrInvoice data : dataList) {

            dao.procApprove(data);

        }

        return dataList;

    }
    
     public Map<String, Object> exceldata(List<GrInvoice> masterList) {
        Map<String, Object> data = new HashMap<>();
        
         return data;
    }

}
