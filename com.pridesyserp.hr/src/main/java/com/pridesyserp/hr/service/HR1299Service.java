package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrEdulevel;
import com.pridesyserp.hr.jpa.repo.HrEdulevelRepo;
//#IMPORT_SECTION#


@Service
public class HR1299Service {

    @Autowired
    ModelService modelService;

        @Autowired
    HrEdulevelRepo hrEdulevelRepo;

    @Transactional
    public HrEdulevel saveClassSetup(HrEdulevel data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrEdulevelRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrEdulevelRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrEdulevelRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
