/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.kn.jpa.entity.InItem;
import com.pridesyserp.kn.jpa.repo.KnItemRepo;
import com.pridesyserp.kn.jpa.repo.KnStoreitemRepo;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.kn.jpa.repo.KnAccdeflocRepo;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Service
public class KN1034Service {
    
    @Autowired
    ModelService modelService;

    @Autowired
    KnItemRepo KnItemRepo;

    @Autowired
    KnStoreitemRepo KnStoreitemRepo;

    @Autowired
    KnAccdeflocRepo knAccdeflocRepo;

    @Transactional
    public InItem grInitemSingle(InItem data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(KnItemRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(KnItemRepo, data);
        }
        if (data.IN_STOREITEM != null) {
            data.IN_STOREITEM = modelService.saveDtls(KnStoreitemRepo, data, data.IN_STOREITEM);
        }
        if (data.GR_ACCDEFLOC != null) {
            data.GR_ACCDEFLOC = modelService.saveDtls(knAccdeflocRepo, data, data.GR_ACCDEFLOC);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            KnItemRepo.deleteById(data.pickNo());
        }
        return data;
    }
    
    
    
}
