package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrAccdefsize;
import com.pridesyserp.gr.jpa.repo.GrAccdefsizeRepo;
//#IMPORT_SECTION#


@Service
public class GR1110Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrAccdefsizeRepo grAccdefsizeRepo;

    @Transactional
    public GrAccdefsize grAccdefsize(GrAccdefsize data) {
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grAccdefsizeRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grAccdefsizeRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grAccdefsizeRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
