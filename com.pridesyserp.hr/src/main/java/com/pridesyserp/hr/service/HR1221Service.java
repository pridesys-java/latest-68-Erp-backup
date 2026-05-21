package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1221Dao;
import com.pridesyserp.hr.jpa.entity.HrPromtransFile;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.hr.jpa.entity.HrPromtransreq;
import com.pridesyserp.hr.jpa.repo.HrPromtransFileRepo;
import com.pridesyserp.hr.jpa.repo.HrPromtransreqRepo;
//#IMPORT_SECTION#

@Service
public class HR1221Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrPromtransreqRepo hrPromtransreqRepo;

    @Autowired
    KeyDao keyDao;

    @Autowired
    HR1221Dao hr1221Dao;

    @Autowired
    HrPromtransFileRepo hrPromtransFileRepo;

    @Transactional
    public HrPromtransreq savePromotionTransferReq(HrPromtransreq data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPromtransreqRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);

            data.PROMTRANSREQ_ID = keyDao.getId(data.pickTableName(), "PROMTRANSREQ_ID", data.EMP_NO);
            data = modelService.save(hrPromtransreqRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPromtransreqRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Transactional
    public HrPromtransFile saveFileNote(HrPromtransFile data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPromtransFileRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);

//            data.PROMTRANS_FILE_ID = keyDao.getId(data.pickTableName(), "PROMTRANSREQ_ID", data.EMP_NO);
//            data.PROMTRANS_FILE_ID = hr1221Dao.getPromTransFileId();
            data.PROMTRANS_FILE_ID = hr1221Dao.getPromTransFileId();
            data = modelService.save(hrPromtransFileRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPromtransFileRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
