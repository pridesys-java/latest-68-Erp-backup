package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrSelGrd;
import com.pridesyserp.hr.jpa.repo.HrSelGrdRepo;
//#IMPORT_SECTION#


@Service
public class HR1265Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrSelGrdRepo hrSelGrdRepo;
    
    @Autowired
    KeyDao keyDao;

    @Transactional
    public HrSelGrd saveGrade(HrSelGrd data) {
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrSelGrdRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            
            data.SEL_GRD_ID = keyDao.getId(data.pickTableName(), "SEL_GRD_ID", data.EMP_NO);   
            data = modelService.save(hrSelGrdRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrSelGrdRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#

} 
