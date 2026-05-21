package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrAppsetTemplate;
import com.pridesyserp.hr.jpa.repo.HrAppsetTemplateRepo;
import com.pridesyserp.hr.jpa.repo.HrAppsetTemplatedtlRepo;
//#IMPORT_SECTION#


@Service
public class HR1183Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrAppsetTemplateRepo hrAppsetTemplateRepo;

    @Autowired
    HrAppsetTemplatedtlRepo hrAppsetTemplatedtlRepo;

    @Transactional
    public HrAppsetTemplate hr_appset_template(HrAppsetTemplate data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrAppsetTemplateRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrAppsetTemplateRepo, data);
        }
        if(data.HR_APPSET_TEMPLATEDTL != null){  // if error, add @Transient public List<ChildModel> DTL_LIST; in master model
            data.HR_APPSET_TEMPLATEDTL = modelService.saveDtls(hrAppsetTemplatedtlRepo, data, data.HR_APPSET_TEMPLATEDTL);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrAppsetTemplateRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
