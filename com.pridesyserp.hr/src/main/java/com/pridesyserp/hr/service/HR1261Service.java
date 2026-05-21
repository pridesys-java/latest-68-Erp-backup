package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrNoc;
import com.pridesyserp.hr.jpa.repo.HrNocFamilyRepo;
import com.pridesyserp.hr.jpa.repo.HrNocRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HR1261Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrNocRepo masterRepo;

    @Autowired
    HrNocFamilyRepo dtlRepo;

    @Autowired
    KeyDao keyDao;

    @Transactional
    public HrNoc saveNoc(HrNoc data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(masterRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);

            data.NOC_ID = keyDao.getId(data.pickTableName(), "NOC_ID", data.EMP_NO);
            data = modelService.save(masterRepo, data);
        }

        if (data.DTL_LIST != null) {

            data.DTL_LIST = modelService.saveDtls(dtlRepo, data, data.DTL_LIST);
        }

        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(data.pickNo());
        }
        return data;
    }
}
