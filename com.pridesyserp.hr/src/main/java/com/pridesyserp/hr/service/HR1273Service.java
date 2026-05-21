package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service;
import com.pridesyserp.hr.jpa.entity.HrNocOrder;
import com.pridesyserp.hr.jpa.repo.HrNocOrderRepo;
import com.pridesyserp.hr.jpa.repo.HrNocOrderLccRepo;
//#IMPORT_SECTION#


@Service
public class HR1273Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrNocOrderRepo hrNocOrderRepo;

    @Autowired
    HrNocOrderLccRepo hrNocOrderLccRepo;

    @Transactional
    public HrNocOrder saveNocOrder(HrNocOrder data) {
        
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrNocOrderRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoAndIdWhenInsert(data);
            data = modelService.save(hrNocOrderRepo, data);
        }
        if(data.DTL_LIST != null){
            data.DTL_LIST = modelService.saveDtls(hrNocOrderLccRepo, data, data.DTL_LIST);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrNocOrderRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
