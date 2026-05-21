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
import com.pridesyserp.hr.dao.HR1203Dao;
import com.pridesyserp.hr.jpa.entity.HrBillAllowDedPol;
import com.pridesyserp.hr.jpa.entity.HrElementPolDtl;
import com.pridesyserp.hr.jpa.entity.HrElementPolMst;
import com.pridesyserp.hr.jpa.repo.HrBillAllowDedPolRepo;
import com.pridesyserp.hr.jpa.repo.HrElementPolDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrElementPolMstRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Asif Ahmed on April 12, 2022
 */
@Service
public class HR1203Service {

    @Autowired
    AuthService auth;

    @Autowired
    ModelService modelService;

    @Autowired
    HrElementPolMstRepo hrElementPolMstRepo;

    @Autowired
    HrElementPolDtlRepo hrElementPolDtlRepo;

    @Autowired
    HrBillAllowDedPolRepo hrBillAllowDedPolRepo;

    @Autowired
    HR1203Dao dao;

    @Autowired
    KeyDao keyDao;

    @Transactional
    public HrElementPolMst save(HrElementPolMst master) {

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(master);
            master.ELEMENT_POL_MST_ID = master.pickNo().toString();
//            master.ELEMENT_POL_MST_ID = keyDao.getId("HR_ELEMENT_POL_MST", "ELEMENT_POL_MST_ID", master.pickNo(), null, null, null);
            master.LOOKUPDTL_NO = 10970006L;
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

//                    dtl.ELEMENT_POL_DTL_ID = keyDao.getId("HR_ELEMENT_POL_DTL", "ELEMENT_POL_DTL_ID", dtl.ELEMENT_POL_DTL_NO, null, null, null);
                    dtl = modelService.save(hrElementPolDtlRepo, dtl);
                } else if (dtl.SQL_STATE == Model.SQL_STATE_UPDATE) {
                    dtl = modelService.save(hrElementPolDtlRepo, dtl);
                } else if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
//                    hrElementPolDtlRepo.deleteSalBenefitEmp(dtl.SAL_BENEFIT_DTL_NO);
                    hrElementPolDtlRepo.deleteById(dtl.ELEMENT_POL_DTL_NO);
                }

                if (dtl.DTL_LIST_DED_POLICY != null) {

                    for (HrBillAllowDedPol billAllowDedPolicy : dtl.DTL_LIST_DED_POLICY) {

                        if (billAllowDedPolicy.SQL_STATE == Model.SQL_STATE_INSERT) {

                            modelService.bindAccessInfoWithNoWhenInsert(billAllowDedPolicy);
                            billAllowDedPolicy.ELEMENT_POL_DTL_NO = dtl.pickNo();
                            billAllowDedPolicy.BILL_ALLOW_DED_POL_ID = billAllowDedPolicy.pickNo().toString();
//                            billAllowDedPolicy.BILL_ALLOW_DED_POL_ID = keyDao.getId("HR_BILL_ALLOW_DED_POL", "BILL_ALLOW_DED_POL_ID", billAllowDedPolicy.BILL_ALLOW_DED_POL_NO, null, null, null);
                            billAllowDedPolicy = modelService.save(hrBillAllowDedPolRepo, billAllowDedPolicy);
                        } else if (billAllowDedPolicy.SQL_STATE == Model.SQL_STATE_UPDATE) {

                            billAllowDedPolicy = modelService.save(hrBillAllowDedPolRepo, billAllowDedPolicy);
                        } else if (billAllowDedPolicy.SQL_STATE == Model.SQL_STATE_DELETE) {

//                    hrElementPolDtlRepo.deleteSalBenefitEmp(dtl.SAL_BENEFIT_DTL_NO);
                            hrBillAllowDedPolRepo.deleteById(billAllowDedPolicy.BILL_ALLOW_DED_POL_NO);
                        }
                    }
                }
            }
        }

        return master;
    }

    @Transactional
    public boolean deletePayrollElement(String type, Long id) {
        if (type.equals("MASTER_POLICY")) {

            List<HrElementPolDtl> dtls = hrElementPolDtlRepo.findAllPolicies(id);
            if (dtls != null) {
                for (HrElementPolDtl dtl : dtls) {
                    hrBillAllowDedPolRepo.deleteByDtlNo(dtl.ELEMENT_POL_DTL_NO);
                    hrElementPolDtlRepo.delete(dtl.ELEMENT_POL_DTL_NO);
                }
            }
            hrElementPolMstRepo.deleteById(id);
        } else if (type.equals("DETAIL_POLICY")) {
            List<HrBillAllowDedPol> dedDtls = hrBillAllowDedPolRepo.findAllDedPolicies(id);
            if (dedDtls != null) {
                for (HrBillAllowDedPol dtl : dedDtls) {
                    hrBillAllowDedPolRepo.deleteByDtlNo(dtl.ELEMENT_POL_DTL_NO);
                    hrElementPolDtlRepo.delete(dtl.ELEMENT_POL_DTL_NO);
                }
            }

            hrElementPolDtlRepo.deleteById(id);
        } else if (type.equals("DED_POLICY")) {
            hrBillAllowDedPolRepo.deleteById(id);
        }
        return true;
    }

}
