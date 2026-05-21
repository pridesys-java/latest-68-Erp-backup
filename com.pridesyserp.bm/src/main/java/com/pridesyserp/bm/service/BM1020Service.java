/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.bm.service;

import com.pridesyserp.bm.dao.BM1020Dao;
import com.pridesyserp.bm.jpa.entity.BmCurrencyRate;
import com.pridesyserp.bm.jpa.repo.CurrencyRateRepo;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BM1020Service {
    
    @Autowired
    AuthService auth;
    
    @Autowired
    ModelService modelService;
    
    @Autowired
    CurrencyRateRepo masterRepo;

    @Autowired
    SpRepo spRepo;

    @Autowired
    BM1020Dao dao;

    @Autowired
    KeyDao keyDao;
    
    public List<BmCurrencyRate> saveBmCurrencyRate(List<BmCurrencyRate> data) {
        data.forEach(eData ->{
        if (eData.SQL_STATE == Model.SQL_STATE_UPDATE) {
            eData = modelService.save(masterRepo, eData);
        }
        if (eData.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(eData);
            eData = modelService.save(masterRepo, eData);
        }
        //if (data.hrBuDtl != null){
        //    data.hrBuDtl = modelService.saveDtls(hrBuDtlRepo,data,data.hrBuDtl);
        //}

        if (eData.SQL_STATE == Model.SQL_STATE_DELETE) {
             masterRepo.deleteById(eData.pickNo());
        }}
    );
        return data;
    }

    @Transactional
    public boolean delete(Long id) {
           masterRepo.deleteById(id);
        return true;
    }
    
}
