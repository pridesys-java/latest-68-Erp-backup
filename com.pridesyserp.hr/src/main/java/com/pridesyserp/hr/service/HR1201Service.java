/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.common.HrCommonRepo;
import com.pridesyserp.hr.jpa.entity.HrPension;
import com.pridesyserp.hr.jpa.entity.HrPensionApproval;
import com.pridesyserp.hr.jpa.entity.HrPensionNominee;
import com.pridesyserp.hr.jpa.repo.HrPensionApprovalRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionNomineeRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionRepo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Asif Ahmed on April 12, 2022
 */
@Service
public class HR1201Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrPensionRepo hrPensionRepo;

    @Autowired
    HrPensionApprovalRepo hrPensionApprovalRepo;

    @Autowired
    HrPensionNomineeRepo hrPensionNomineeRepo;

    @Autowired
    HrCommonRepo hrCommonRepo;

    @Autowired
    KeyDao keyDao;

    @Transactional
    public HrPension save(HrPension master) {

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(master);
            master.PENSION_ID = keyDao.getId(master.pickTableName(), "PENSION_ID", master.EMP_NO);
            master.STATUS_NO = 1L;
            master.APP_PROCESSTYPE_NO = 5081000001L; 
            master = modelService.save(hrPensionRepo, master);
            Map<String,Object> params =new HashMap<>();
            params.put("empNo", master.EMP_NO);
            if (master.PENSION_NO != null) {
                List<HrPensionApproval> hrPenAppData = hrCommonRepo.getAllPensionApprovalTemplate(params);
                System.out.println(hrPenAppData);
                if (!hrPenAppData.isEmpty()) {
                    for (HrPensionApproval penApp : hrPenAppData) {
                        penApp.PENSION_NO = master.PENSION_NO;
                        penApp.SQL_STATE = Model.SQL_STATE_INSERT;
//                        penApp.APPROVAL_NO = 
                        modelService.bindAccessInfoWithNoWhenInsert(penApp);
                        penApp = modelService.save(hrPensionApprovalRepo, penApp);
                    }
                }
            }
        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            master = modelService.save(hrPensionRepo, master);
        }

        if (master.NOMINEE_LIST != null) {
            for (HrPensionNominee nominee : master.NOMINEE_LIST) {

                if (nominee.SQL_STATE == Model.SQL_STATE_INSERT) {
                    modelService.bindAccessInfoWithNoWhenInsert(nominee);
                    nominee.PENSION_NO = master.pickNo();
//                    nominee.ELEMENT_POL_DTL_ID = dtl.pickNo().toString();
//                    dtl.ELEMENT_POL_DTL_ID = keyDao.getId("HR_ELEMENT_POL_DTL", "ELEMENT_POL_DTL_ID", dtl.ELEMENT_POL_DTL_NO, null, null, null);
                    nominee = modelService.save(hrPensionNomineeRepo, nominee);
                } else if (nominee.SQL_STATE == Model.SQL_STATE_UPDATE) {
                    nominee = modelService.save(hrPensionNomineeRepo, nominee);
                } else if (nominee.SQL_STATE == Model.SQL_STATE_DELETE) {
//                    hrElementPolDtlRepo.deleteSalBenefitEmp(dtl.SAL_BENEFIT_DTL_NO);
                    hrPensionNomineeRepo.deleteById(nominee.PENSION_NOMINEE_NO);
                }
            }
        }

        return master;
    }

    @Transactional
    public boolean deletePayrollElement(String type, Long id) {

        if (type.equals("PENSION_DELETE")) {
            List<HrPensionNominee> nomineeList = hrPensionNomineeRepo.findAllNominees(id);
            if (!nomineeList.isEmpty()) {
//                for (HrPensionNominee nominee : nomineeList) {
                hrPensionNomineeRepo.deleteByPensionNo(id);
//                    hrPensionRepo.deleteById(nominee.PENSION_NO);
//                }
            }
            
            List<HrPensionApproval> penAppList = hrPensionApprovalRepo.findAllPensionApproval(id);
            if (!penAppList.isEmpty()) {
//                for (HrPensionNominee nominee : nomineeList) {
                hrPensionApprovalRepo.deleteAllPensionApprovalByPensionNo(id);
//                    hrPensionRepo.deleteById(nominee.PENSION_NO);
//                }
            }


            hrPensionRepo.deleteById(id);
            return true;
        } else if (type.equals("NOMINEEE_DELETE")) {
            hrPensionNomineeRepo.deleteById(id);
            return true;
        }
        return false;
    }

}
