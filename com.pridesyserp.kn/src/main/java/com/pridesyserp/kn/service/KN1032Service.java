package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.kn.jpa.entity.KnConfig;
import com.pridesyserp.kn.jpa.repo.KnConfigRepo;
//#IMPORT_SECTION#




@Service
public class KN1032Service {

    @Autowired
    ModelService modelService;

        @Autowired
    KnConfigRepo knConfigRepo;


        @Transactional
    public KnConfig knConfigSingle(KnConfig data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knConfigRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knConfigRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knConfigRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#



} 
