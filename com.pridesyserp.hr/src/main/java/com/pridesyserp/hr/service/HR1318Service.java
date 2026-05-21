package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrLoanDisburseMst;
import com.pridesyserp.hr.jpa.repo.HrLoanDisburseMstRepo;
//#IMPORT_SECTION#


@Service
public class HR1318Service {

    @Autowired
    ModelService modelService;

        @Autowired
    HrLoanDisburseMstRepo hrLoanDisburseMstRepo;

    @Transactional
    public HrLoanDisburseMst hrLoanDisburseMstSingle(HrLoanDisburseMst data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrLoanDisburseMstRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrLoanDisburseMstRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrLoanDisburseMstRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
