package com.pridesyserp.kn.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.kn.jpa.entity.GrBuyerstyle;
import com.pridesyserp.kn.jpa.repo.KnBuyerstyleRepo;
import com.pridesyserp.kn.jpa.entity.GrBuyerstyle;
import com.pridesyserp.kn.jpa.repo.KnBuyerstyleRepo;
//#IMPORT_SECTION#



@Service
public class KN1050Service {

    @Autowired
    ModelService modelService;

        @Autowired
    KnBuyerstyleRepo knBuyerstyleRepo;

    @Transactional
    public List<GrBuyerstyle> grBuyerstyleList(List<GrBuyerstyle> data) {
        return modelService.saveDtls(knBuyerstyleRepo, data);
    }

        @Transactional
    public GrBuyerstyle grBuyerstyleSingle(GrBuyerstyle data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(knBuyerstyleRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(knBuyerstyleRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            knBuyerstyleRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#


} 
