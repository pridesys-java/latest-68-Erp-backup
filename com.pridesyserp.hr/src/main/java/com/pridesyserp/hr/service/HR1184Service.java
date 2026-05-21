/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1179Dao;
import com.pridesyserp.hr.jpa.entity.HrSalBenefitDtl;
import com.pridesyserp.hr.jpa.entity.HrSalBenefitMst;
import com.pridesyserp.hr.jpa.repo.HrSalBenefitDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrSalBenefitMstRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Asif Ahmed on April 10, 2022
 */
@Service
public class HR1184Service {

    @Autowired
    AuthService auth;

    @Autowired
    ModelService modelService;

    @Autowired
    HrSalBenefitMstRepo hrSalBenefitMstRepo;

    @Autowired
    HrSalBenefitDtlRepo hrSalBenefitDtlRepo;

    @Autowired
    HR1179Dao dao;

    @Autowired
    KeyDao keyDao;

    @javax.transaction.Transactional
    public HrSalBenefitMst save(HrSalBenefitMst master) {

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(master);
//            master.SAL_BENEFIT_MST_ID = keyDao.getId("HR_SAL_BENEFIT_MST", "SAL_BENEFIT_MST_ID", master.SAL_BENEFIT_MST_NO, null, null, null, null);
            master = modelService.save(hrSalBenefitMstRepo, master);
        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            master = modelService.save(hrSalBenefitMstRepo, master);
        }
        if (master.DTL_LIST != null) {
            for (HrSalBenefitDtl dtl : master.DTL_LIST) {
                dtl.SAL_BENEFIT_MST_NO = master.pickNo();

                if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
                    modelService.bindAccessInfoWithNoWhenInsert(dtl);
                    dtl = modelService.save(hrSalBenefitDtlRepo, dtl);
                } else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
                    dtl = modelService.save(hrSalBenefitDtlRepo, dtl);
                } else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
//                    hrSalBenefitDtlRepo.deleteById(dtl.SAL_BENEFIT_DTL_NO);
                    hrSalBenefitDtlRepo.deleteSalBenefitEmp(dtl.SAL_BENEFIT_DTL_NO);
                    hrSalBenefitDtlRepo.deleteById(dtl.SAL_BENEFIT_DTL_NO);
                }
            }
        }

        return master;
    }

    @Transactional
    public boolean deleteSalBenefit(Long SAL_BENEFIT_MST_NO) {
        HrSalBenefitMst hrSalBenefitMst = (hrSalBenefitMstRepo.findById(SAL_BENEFIT_MST_NO)).get();
        hrSalBenefitMst.DTL_LIST = hrSalBenefitDtlRepo.findAllByMstNo(SAL_BENEFIT_MST_NO);
        if (hrSalBenefitMst.DTL_LIST != null) {
            for (HrSalBenefitDtl dtl : hrSalBenefitMst.DTL_LIST) {

                hrSalBenefitDtlRepo.deleteSalBenefitEmp(dtl.SAL_BENEFIT_DTL_NO);
                hrSalBenefitDtlRepo.deleteById(dtl.SAL_BENEFIT_DTL_NO);
            }
        }

        return true;
    }

}
