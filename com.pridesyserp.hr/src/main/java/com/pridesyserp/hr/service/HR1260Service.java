package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.HrPensionAllowDed;
import com.pridesyserp.hr.jpa.repo.HrPensionAllowDedRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionAllowDedDtlRepo;
//#IMPORT_SECTION#

@Service
public class HR1260Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrPensionAllowDedRepo hrPensionAllowDedRepo;

    @Autowired
    HrPensionAllowDedDtlRepo hrPensionAllowDedDtlRepo;

    @Transactional
    public HrPensionAllowDed hrPensionAllowDed(HrPensionAllowDed data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPensionAllowDedRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPensionAllowDedRepo, data);
        }
        if (data.HrPensionAllowDedDtl != null) {  
            data.HrPensionAllowDedDtl = modelService.saveDtls(hrPensionAllowDedDtlRepo, data, data.HrPensionAllowDedDtl);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPensionAllowDedRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
