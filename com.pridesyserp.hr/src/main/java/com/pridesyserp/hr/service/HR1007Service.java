/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1007Dao;
import com.pridesyserp.hr.dto.HR1007Dto;
import com.pridesyserp.hr.jpa.entity.HrLoanCollection;
import com.pridesyserp.hr.jpa.entity.HrLoanadv;
import com.pridesyserp.hr.jpa.repo.HrLoanCollectionRepo;
import com.pridesyserp.hr.jpa.repo.HrLoanadvRepo;
import com.pridesyserp.hr.jpa.repo.HrLoanadvledgerRepo;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1007 loan /Advance
 */
@Service
public class HR1007Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    HrLoanadvRepo masterRepo;

    @Autowired
    HrLoanadvledgerRepo dtlRepo;

    @Autowired
    SpRepo spRepo;

    @Autowired
    HR1007Dao dao;

    @Autowired
    KeyDao keyDao;

    @Transactional
    public HrLoanadv saveLoanAdv(HrLoanadv master) {
        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
        modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
        master = modelService.save(masterRepo, master);
        }
        if (master.DTL_LIST != null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }
        if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            master = modelService.save(masterRepo, master);
        }
        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(master.pickNo());
        }
        return master;
    }

    @Transactional
    public boolean delete(Long loanAdvNo) {
        dtlRepo.delete(loanAdvNo);
        masterRepo.deleteById(loanAdvNo);
        return true;
        //LOANADV_NO
    }

    @Transactional
    public Map createInstalment(HR1007Dto data) {
        Map result = dao.createInstalment(data);
        return result;

    }
    
    @Transactional
    public Map closeCalculation(HR1007Dto data) {
        Map result = dao.closeCalculation(data);
                data.P_COLLECTION_AMT_OUT = (Long) result.get("P_COLLECTION_AMT_OUT");
                data.P_COLLECTION_INT_AMT_OUT = (Long) result.get("P_COLLECTION_INT_AMT_OUT");
                data.P_REMAINING_INTEREST_OUT = (Long) result.get("P_REMAINING_INTEREST_OUT");
                data.P_OUT_MSG = result.get("P_OUT_MSG").toString();
        return result;

    }
    
    @Transactional
    public Map closeCalculationPrl(HR1007Dto data) {
        Map result = dao.closeCalculationPrl(data);
                data.P_COLLECTION_AMT_OUT = (Long) result.get("P_COLLECTION_AMT_OUT");
                data.P_COLLECTION_INT_AMT_OUT = (Long) result.get("P_COLLECTION_INT_AMT_OUT");
                data.P_REMAINING_INTEREST_OUT = (Long) result.get("P_REMAINING_INTEREST_OUT");
                data.P_OUT_MSG = result.get("P_OUT_MSG").toString();
        return result;

    }

    @Autowired
    HrLoanCollectionRepo hrLoanCollectionRepo;

    @Transactional
    public HrLoanCollection SecondInstalment(HrLoanCollection data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE && data.TRANSECTION_TYPE == 2) {
            data = modelService.save(hrLoanCollectionRepo, data);   
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT && data.TRANSECTION_TYPE == 2) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data.LOAN_COLLECTION_ID = keyDao.getId("HR_LOAN_COLLECTION", "LOAN_COLLECTION_ID", data.pickNo());
            data = modelService.save(hrLoanCollectionRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE && data.TRANSECTION_TYPE == 2) {
            hrLoanCollectionRepo.deleteById(data.pickNo());
        }
        return data;
    }
    
    @Transactional
    public HrLoanCollection Collection (HrLoanCollection data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE && data.TRANSECTION_TYPE == 1) {
            data = modelService.save(hrLoanCollectionRepo, data);   
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT && data.TRANSECTION_TYPE == 1) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data.LOAN_COLLECTION_ID = keyDao.getId("HR_LOAN_COLLECTION", "LOAN_COLLECTION_ID", data.pickNo());
            data = modelService.save(hrLoanCollectionRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE && data.TRANSECTION_TYPE == 1) {
            hrLoanCollectionRepo.deleteById(data.pickNo());
        }
        return data;
    }
    
    @Transactional
    public HrLoanCollection ForwardPrl (HrLoanCollection data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE && data.TRANSECTION_TYPE == 3) {
            data = modelService.save(hrLoanCollectionRepo, data);   
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT && data.TRANSECTION_TYPE == 3) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data.LOAN_COLLECTION_ID = keyDao.getId("HR_LOAN_COLLECTION", "LOAN_COLLECTION_ID", data.pickNo());
            data = modelService.save(hrLoanCollectionRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE && data.TRANSECTION_TYPE == 3) {
            hrLoanCollectionRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
