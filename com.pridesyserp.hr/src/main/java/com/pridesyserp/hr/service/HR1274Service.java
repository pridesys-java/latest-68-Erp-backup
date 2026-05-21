package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrSelGrdOrder;
import com.pridesyserp.hr.jpa.repo.HrSelGrdOrderRepo;
//#IMPORT_SECTION#


@Service
public class HR1274Service {

    @Autowired
    ModelService modelService;

        @Autowired
    HrSelGrdOrderRepo hrSelGrdOrderRepo;

    @Transactional
    public HrSelGrdOrder hrSelGrdOrder(HrSelGrdOrder data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrSelGrdOrderRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrSelGrdOrderRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrSelGrdOrderRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
