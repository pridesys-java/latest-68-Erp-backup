package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrPrlTran;
import com.pridesyserp.hr.jpa.repo.HrPrlTranRepo;
//#IMPORT_SECTION#


@Service
public class HR1199Service {

    @Autowired
    ModelService modelService;

        @Autowired
    HrPrlTranRepo hrPrlTranRepo;

    @Transactional
    public HrPrlTran hrPrlTran(HrPrlTran data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPrlTranRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPrlTranRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPrlTranRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
