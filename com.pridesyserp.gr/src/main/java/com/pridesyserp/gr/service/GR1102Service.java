package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.gr.jpa.entity.InItem;
import com.pridesyserp.gr.jpa.repo.GrItemRepo;
import com.pridesyserp.gr.jpa.repo.GrStoreitemRepo;
import com.pridesyserp.gr.jpa.repo.GrAccdeflocRepo;
//#IMPORT_SECTION#

@Service
public class GR1102Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrItemRepo grItemRepo;

    @Autowired
    GrStoreitemRepo grStoreitemRepo;

    @Autowired
    GrAccdeflocRepo grAccdeflocRepo;

    @Transactional
    public InItem grInitemSingle(InItem data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grItemRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grItemRepo, data);
        }
        if (data.IN_STOREITEM != null) {
            data.IN_STOREITEM = modelService.saveDtls(grStoreitemRepo, data, data.IN_STOREITEM);
        }
        if (data.GR_ACCDEFLOC != null) {
            data.GR_ACCDEFLOC = modelService.saveDtls(grAccdeflocRepo, data, data.GR_ACCDEFLOC);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grItemRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
