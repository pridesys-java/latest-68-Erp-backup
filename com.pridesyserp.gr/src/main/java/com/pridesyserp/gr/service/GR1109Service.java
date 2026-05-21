package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.gr.jpa.entity.GrCnfAgent;
import com.pridesyserp.gr.jpa.repo.GrCnfAgentRepo;
//#IMPORT_SECTION#


@Service
public class GR1109Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrCnfAgentRepo grCnfAgentRepo;

    @Transactional
    public GrCnfAgent grCnfAgent(GrCnfAgent data) {
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grCnfAgentRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grCnfAgentRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grCnfAgentRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
