package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1182Dao;
import com.pridesyserp.hr.jpa.entity.HrLoanadvreq;
import com.pridesyserp.hr.jpa.repo.HrLoanadvreqRepo;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author rajuan
 */
@Service
public class HR1182Service {

    @Autowired
    ModelService modelService;

    @Autowired
    private KeyDao keyDao;

    @Autowired
    HrLoanadvreqRepo masterRepo;

    @Autowired
    HR1182Dao dao;

    @Transactional
    public HrLoanadvreq saveLoanRequsition(HrLoanadvreq master) {

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {

            modelService.bindAccessInfoWithNoWhenInsert(master);
            master.LOANADVREQ_ID = keyDao.getId(master.pickTableName(), "LOANADVREQ_ID", master.EMP_NO, master.LOANADVREQ_DATE);
        }

        master = modelService.save(masterRepo, master);

        return master;
    }

    @Transactional
    public boolean deleteMaster(Long id) {

        masterRepo.deleteById(id); //LOANADVREQ_NO
        return true;
    }

    @Transactional
    public String sendOtp(Map<String, Object> data) {

        return dao.sendOtp(data);
    }

    @Transactional
    public String verifyOTP(Map<String, Object> data) {

        return dao.verifyOTP(data);

    }

    @Transactional
    public String subUnsubLoanReq(Map<String, Object> data) {
        return dao.subUnsubLoanReq(data);
    }

}
