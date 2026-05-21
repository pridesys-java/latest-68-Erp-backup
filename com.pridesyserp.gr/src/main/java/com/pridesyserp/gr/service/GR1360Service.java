package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.gr.jpa.entity.GrOrderacc;
import com.pridesyserp.gr.jpa.repo.GrOrderaccRepo;
import com.pridesyserp.gr.jpa.repo.GrAccCountrywiseCodeRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderacc;
import com.pridesyserp.gr.jpa.repo.GrOrderaccRepo;
//#IMPORT_SECTION#

@Service
public class GR1360Service {

    @Autowired
    ModelService modelService;

    @Autowired
    GrOrderaccRepo grOrderaccRepo;

    @Autowired
    GrAccCountrywiseCodeRepo grAccCountrywiseCodeRepo;

    @Transactional
    public GrOrderacc grOrderaccSingle(GrOrderacc data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grOrderaccRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grOrderaccRepo, data);
        }
        if (data.GR_ACC_COUNTRYWISE_CODE != null) {
            data.GR_ACC_COUNTRYWISE_CODE = modelService.saveDtls(grAccCountrywiseCodeRepo, data, data.GR_ACC_COUNTRYWISE_CODE);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grOrderaccRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
