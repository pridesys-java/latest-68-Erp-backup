package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrAppsetLastLayer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.hr.jpa.repo.HcAppsetLastLayerRepo;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HR1316Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HcAppsetLastLayerRepo hcAppsetLastLayerRepo;

    @Transactional
    public HrAppsetLastLayer hrAppsetLastLayerSingle(HrAppsetLastLayer data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hcAppsetLastLayerRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hcAppsetLastLayerRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hcAppsetLastLayerRepo.deleteById(data.pickNo());
        }
        return data;
    }

}
