package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.gr.jpa.entity.GrLocalAgent;
import com.pridesyserp.gr.jpa.repo.GrLocalAgentRepo;
//#IMPORT_SECTION#

@Service
public class GR1194Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrLocalAgentRepo grLocalAgentRepo;

    @Transactional
    public GrLocalAgent grLocalAgentSingle(GrLocalAgent data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grLocalAgentRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grLocalAgentRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grLocalAgentRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
