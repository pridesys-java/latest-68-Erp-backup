/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrSaleffecttypesetup;
import com.pridesyserp.hr.jpa.entity.HrSalfactor;
import com.pridesyserp.hr.jpa.entity.HrSalfactorformula;
import com.pridesyserp.hr.jpa.repo.HrSaleffecttypesetupRepo;
import com.pridesyserp.hr.jpa.repo.HrSalfactorRepo;
import com.pridesyserp.hr.jpa.repo.HrSalfactorformulaRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1044Service {
@Autowired
    AuthService auth;
    @Autowired
    HrSaleffecttypesetupRepo masterRepo;

    @Autowired
    HrSalfactorformulaRepo dtlRepo;
    
        @Autowired
        HrSalfactorRepo salfactorRepo;

    @Autowired
    ModelService modelService;


    @Transactional
    public HrSaleffecttypesetup saveSaleffecttypesetup(HrSaleffecttypesetup master) {
        modelService.bindAccessInfoWithNoWhenInsert(master);
        master = modelService.save(masterRepo, master);
        
        if (master.DTL_LIST_TIME_DIVISION_FACTOR != null) {

            for (HrSalfactorformula dtl : master.DTL_LIST_TIME_DIVISION_FACTOR) {
                modelService.bindAccessInfoWithNoWhenInsert(dtl);
                if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
                    dtl.DIV_OR_MULTIPLE = "D";
                    dtl.SALARY_TYPE = "TR";
                    dtl.SALEFFECTTYPESETUP_NO = master.SALEFFECTTYPESETUP_NO;
                    dtl = modelService.save(dtlRepo, dtl);
                } else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
                    dtlRepo.deleteByPk(dtl.SALFACTORFORMULA_NO);
                } else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE)
                {
                    dtl.SALEFFECTTYPESETUP_NO = master.SALEFFECTTYPESETUP_NO;
                    dtl = modelService.save(dtlRepo, dtl);

                }

            }
           
            
           // master.DTL_LIST_TIME_DIVISION_FACTOR = modelService.saveDtls(dtlRepo, master, master.DTL_LIST_TIME_DIVISION_FACTOR);
        }

        if (master.DTL_LIST_TIME_MULTIPLE_FACTOR != null) {

            for (HrSalfactorformula dtl : master.DTL_LIST_TIME_MULTIPLE_FACTOR) {
                modelService.bindAccessInfoWithNoWhenInsert(dtl);
                if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
                    dtl.DIV_OR_MULTIPLE = "M";
                    dtl.SALARY_TYPE = "TR";
                    
                 dtl.SALEFFECTTYPESETUP_NO = master.SALEFFECTTYPESETUP_NO;
                dtl = modelService.save(dtlRepo, dtl);
                } else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
                     dtlRepo.deleteByPk(dtl.SALFACTORFORMULA_NO);
                }
                else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE)
                
                {
                 dtl.SALEFFECTTYPESETUP_NO = master.SALEFFECTTYPESETUP_NO;
                dtl = modelService.save(dtlRepo, dtl);
                }
               

            }

            // master.DTL_LIST_TIME_MULTIPLE_FACTOR = modelService.saveDtls(dtlRepo, master, master.DTL_LIST_TIME_MULTIPLE_FACTOR);
        }

        if (master.DTL_LIST_DAY_DIVISION_FACTOR != null) {
            
            for (HrSalfactorformula dtl : master.DTL_LIST_DAY_DIVISION_FACTOR) {
                modelService.bindAccessInfoWithNoWhenInsert(dtl);
                if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
                    dtl.DIV_OR_MULTIPLE = "D";
                    dtl.SALARY_TYPE = "DR";
                    dtl.SALEFFECTTYPESETUP_NO = master.SALEFFECTTYPESETUP_NO;
                    dtl = modelService.save(dtlRepo, dtl);
                } else if (dtl.SQL_STATE == master.SQL_STATE_DELETE) {
                    dtlRepo.deleteByPk(dtl.SALFACTORFORMULA_NO);

                } else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
                    dtl.SALEFFECTTYPESETUP_NO = master.SALEFFECTTYPESETUP_NO;
                    dtl = modelService.save(dtlRepo, dtl);
                }

                // master.DTL_LIST_DAY_DIVISION_FACTOR = modelService.saveDtls(dtlRepo, master, master.DTL_LIST_DAY_DIVISION_FACTOR);
            }
        }
        if (master.DTL_LIST_DAY_MULTIPLE_FACTOR != null) {

            for (HrSalfactorformula dtl : master.DTL_LIST_DAY_MULTIPLE_FACTOR) {
                modelService.bindAccessInfoWithNoWhenInsert(dtl);
                if (dtl.SQL_STATE == dtl.SQL_STATE_INSERT) {
                    dtl.DIV_OR_MULTIPLE = "M";
                    dtl.SALARY_TYPE = "DR";
                     dtl.SALEFFECTTYPESETUP_NO = master.SALEFFECTTYPESETUP_NO;
                    dtl = modelService.save(dtlRepo, dtl);
                } else if (dtl.SQL_STATE == dtl.SQL_STATE_DELETE) {
                    dtlRepo.deleteByPk(dtl.SALFACTORFORMULA_NO);
                }
                 else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
                    dtl.SALEFFECTTYPESETUP_NO = master.SALEFFECTTYPESETUP_NO;
                    dtl = modelService.save(dtlRepo, dtl);
                }


                // master.DTL_LIST_DAY_DIVISION_FACTOR = modelService.saveDtls(dtlRepo, master, master.DTL_LIST_DAY_DIVISION_FACTOR);
            }
            
           // master.DTL_LIST_DAY_MULTIPLE_FACTOR = modelService.saveDtls(dtlRepo, master, master.DTL_LIST_DAY_MULTIPLE_FACTOR);
        }

        return master;
    }

   

    @Transactional
    public boolean delete(Long setUpNo) {
        dtlRepo.delete(setUpNo);
        masterRepo.deleteById(setUpNo);
       // SALEFFECTTYPESETUP_NO
        return true;
    }
    
    
    @Transactional
    public List<HrSalfactor> saveSalFactors(List<HrSalfactor> masterList) {

        return modelService.saveDtls(salfactorRepo, masterList);
    }

}
