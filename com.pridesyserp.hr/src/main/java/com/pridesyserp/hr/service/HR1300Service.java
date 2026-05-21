package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import com.pridesyserp.hr.jpa.entity.HrExamcenter;
import com.pridesyserp.hr.jpa.repo.HrExamcenterRepo;
//#IMPORT_SECTION#

@Service
public class HR1300Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrExamcenterRepo hrExamcenterRepo;

    @Transactional
    public HrExamcenter saveExamCenter(HrExamcenter data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrExamcenterRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrExamcenterRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrExamcenterRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
