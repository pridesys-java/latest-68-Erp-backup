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
import com.pridesyserp.hr.dao.HR1177Dao;
import com.pridesyserp.hr.jpa.entity.HrElementPolDtl;
import com.pridesyserp.hr.jpa.entity.HrElementPolMst;
import com.pridesyserp.hr.jpa.entity.HrElementPolPayroll;
import com.pridesyserp.hr.jpa.repo.HrElementPolDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrElementPolMstRepo;
import com.pridesyserp.hr.jpa.repo.HrElementPolPayrollRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Asif Ahmed on April 12, 2022
 */
@Service
public class HR1177Service {

    @Autowired
    AuthService auth;

    @Autowired
    ModelService modelService;

    @Autowired
    HrElementPolMstRepo hrElementPolMstRepo;

    @Autowired
    HrElementPolDtlRepo hrElementPolDtlRepo;

    @Autowired
    HrElementPolPayrollRepo hrElementPolPayrollRepo;

    @Autowired
    HR1177Dao dao;

    @Autowired
    KeyDao keyDao;

    @Transactional
    public HrElementPolMst save(HrElementPolMst master) {

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(master);
            master.ELEMENT_POL_MST_ID = master.pickNo().toString();
            master.LOOKUPDTL_NO = 10970003L;
//            master.SAL_BENEFIT_MST_ID = keyDao.getId("HR_SAL_BENEFIT_MST", "SAL_BENEFIT_MST_ID", master.SAL_BENEFIT_MST_NO, null, null, null, null);
            master = modelService.save(hrElementPolMstRepo, master);
        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            master = modelService.save(hrElementPolMstRepo, master);
        }

        if (master.DTL_LIST != null) {
            for (HrElementPolDtl dtl : master.DTL_LIST) {

                if (dtl.SQL_STATE == Model.SQL_STATE_INSERT) {
                    modelService.bindAccessInfoWithNoWhenInsert(dtl);
                    dtl.ELEMENT_POL_MST_NO = master.pickNo();
                    dtl.ELEMENT_POL_DTL_ID = dtl.pickNo().toString();
                    dtl = modelService.save(hrElementPolDtlRepo, dtl);
                } else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
                    dtl = modelService.save(hrElementPolDtlRepo, dtl);
                } else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
//                    hrElementPolDtlRepo.deleteSalBenefitEmp(dtl.SAL_BENEFIT_DTL_NO);
                    hrElementPolDtlRepo.deleteById(dtl.ELEMENT_POL_DTL_NO);
                }

                if (dtl.DTL_LIST_PAYROLL != null) {
                    for (HrElementPolPayroll dtlPayroll : dtl.DTL_LIST_PAYROLL) {

                        if (dtlPayroll.SQL_STATE == Model.SQL_STATE_INSERT) {
                            modelService.bindAccessInfoWithNoWhenInsert(dtlPayroll);
                            dtlPayroll.ELEMENT_POL_DTL_NO = dtl.pickNo();
                            dtlPayroll.PAYROLL_ELE_POL_ID = dtlPayroll.pickNo().toString();
                            dtlPayroll = modelService.save(hrElementPolPayrollRepo, dtlPayroll);
                        } else if (dtlPayroll.SQL_STATE == Model.SQL_STATE_UPDATE) {
                            dtlPayroll = modelService.save(hrElementPolPayrollRepo, dtlPayroll);
                        } else if (dtlPayroll.SQL_STATE == Model.SQL_STATE_DELETE) {
//                    hrElementPolDtlRepo.deleteSalBenefitEmp(dtl.SAL_BENEFIT_DTL_NO);
                            hrElementPolPayrollRepo.deleteById(dtlPayroll.ELEMENT_POL_DTL_NO);
                        }
                    }
                }
            }
        }

        return master;
    }

    @Transactional
    public boolean deletePayrollElement(String type, Long id) {
        if (type.equals("MASTER_ELEMENT")) {

            List<HrElementPolDtl> dtls = hrElementPolDtlRepo.findAllPolicies(id);
            if (dtls != null) {
                for (HrElementPolDtl dtl : dtls) {
                    hrElementPolPayrollRepo.deleteByDtlNo(dtl.ELEMENT_POL_DTL_NO);
                    hrElementPolDtlRepo.delete(dtl.ELEMENT_POL_DTL_NO);
                }
            }
            hrElementPolMstRepo.deleteById(id);
        } else if (type.equals("DETAIL_ELEMENT")) {
            List<HrElementPolPayroll> elementsDetails = hrElementPolPayrollRepo.findAllElementPolicies(id);
            if (elementsDetails != null) {
                for (HrElementPolPayroll element : elementsDetails) {
                    hrElementPolPayrollRepo.deleteByDtlNo(element.ELEMENT_POL_DTL_NO);
//                    hrElementPolDtlRepo.delete(element.ELEMENT_POL_DTL_NO);
                }
            }
            hrElementPolDtlRepo.deleteById(id);

        } else if (type.equals("PAYROLL_ELEMENT")) {
            hrElementPolPayrollRepo.deleteById(id);
        }


        return true;
    }

}
