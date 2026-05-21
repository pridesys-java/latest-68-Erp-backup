package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrSpecialAwardSetup;
import com.pridesyserp.hr.jpa.repo.HrSpecialAwardSetupRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author masum
 */
@Service
public class HR1207Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrSpecialAwardSetupRepo hrSpecialAwardSetupRepo;

    @Transactional
    public List<HrSpecialAwardSetup> saveSpecialAwardSetup(List<HrSpecialAwardSetup> dataList) {

        for (HrSpecialAwardSetup master : dataList) {

            if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
                master = modelService.save(hrSpecialAwardSetupRepo, master);
            }
            if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
                modelService.bindAccessInfoWithNoWhenInsert(master);
                master = modelService.save(hrSpecialAwardSetupRepo, master);
            }
            if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
                hrSpecialAwardSetupRepo.deleteById(master.SP_AWARD_SETUP_NO);
            }

        }

        return dataList;
    }
}
