package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service;
import com.pridesyserp.hr.jpa.entity.HrPrlOrder;
import com.pridesyserp.hr.jpa.repo.HrPrlOrderRepo;
import com.pridesyserp.hr.jpa.repo.HrPrlOrderdtlRepo;
//#IMPORT_SECTION#


@Service
public class HR1248Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrPrlOrderRepo hrPrlOrderRepo;

    @Autowired
    HrPrlOrderdtlRepo hrPrlOrderdtlRepo;

    @Transactional
    public HrPrlOrder savePrlOrder(HrPrlOrder data) {
        
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPrlOrderRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoAndIdWhenInsert(data);
            data = modelService.save(hrPrlOrderRepo, data);
        }
        if(data.DTL_LIST != null){
            data.DTL_LIST = modelService.saveDtls(hrPrlOrderdtlRepo, data, data.DTL_LIST);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPrlOrderRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
