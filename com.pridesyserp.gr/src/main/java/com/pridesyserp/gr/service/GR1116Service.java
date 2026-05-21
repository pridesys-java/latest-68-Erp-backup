package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrParts;
import com.pridesyserp.gr.jpa.repo.GrPartsRepo;
//#IMPORT_SECTION#


@Service
public class GR1116Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrPartsRepo grPartsRepo;

    @Transactional
    public GrParts grParts(GrParts data) {
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grPartsRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grPartsRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grPartsRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
