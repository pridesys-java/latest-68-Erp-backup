package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrLoanCat;
import com.pridesyserp.hr.jpa.repo.HrLoanCatRepo;
import com.pridesyserp.hr.jpa.repo.HrLoanCatdtlRepo;
//#IMPORT_SECTION#


@Service
public class HR1209Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrLoanCatRepo hrLoanCatRepo;

    @Autowired
    HrLoanCatdtlRepo hrLoanCatdtlRepo;

    @Transactional
    public HrLoanCat hrLoanCat(HrLoanCat data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrLoanCatRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrLoanCatRepo, data);
        }
        if(data.HR_LOAN_CATDTL != null){  // if error, add @Transient public List<ChildModel> DTL_LIST; in master model
            data.HR_LOAN_CATDTL = modelService.saveDtls(hrLoanCatdtlRepo, data, data.HR_LOAN_CATDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrLoanCatRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
