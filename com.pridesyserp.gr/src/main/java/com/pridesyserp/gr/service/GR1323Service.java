package com.pridesyserp.gr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.gr.dao.GR1323Dao;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.gr.jpa.entity.GrOrderacc;
import com.pridesyserp.gr.jpa.repo.GrOrderaccRepo;
import com.pridesyserp.gr.jpa.entity.GrOrderacc;
import com.pridesyserp.gr.jpa.repo.GrOrderaccRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderacccolorRepo;
import com.pridesyserp.gr.jpa.repo.GrOrderaccpoRepo;
//#IMPORT_SECTION#

@Service
public class GR1323Service {

    @Autowired
    ModelService modelService;
    
    @Autowired
    GR1323Dao dao;

    @Autowired
    GrOrderaccRepo grOrderaccRepo;

    @Autowired
    GrOrderacccolorRepo grOrderacccolorRepo;

    @Autowired
    GrOrderaccpoRepo grOrderaccpoRepo;

    @Transactional
    public GrOrderacc grOrderaccSingle(GrOrderacc data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(grOrderaccRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grOrderaccRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grOrderaccRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Transactional
    public GrOrderacc grOrderaccColorSingle(GrOrderacc data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            dao.updateGrOrderacc(data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(grOrderaccRepo, data);
        }
        if (data.GR_ORDERACCCOLOR != null) {
            data.GR_ORDERACCCOLOR = modelService.saveDtls(grOrderacccolorRepo, data, data.GR_ORDERACCCOLOR);
        }
        if (data.GR_ORDERACCPO != null) {
            data.GR_ORDERACCPO = modelService.saveDtls(grOrderaccpoRepo, data, data.GR_ORDERACCPO);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            grOrderaccRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
