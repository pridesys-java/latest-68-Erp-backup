/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrServiceUser;
import com.pridesyserp.hr.jpa.entity.HrServiceaprvDtl;
import com.pridesyserp.hr.jpa.entity.HrServiceaprvMst;
import com.pridesyserp.hr.jpa.repo.HrServiceUserRepo;
import com.pridesyserp.hr.jpa.repo.HrServiceaprvDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrServiceaprvMstRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HR1147Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrServiceaprvMstRepo masterRepo;

    @Autowired
    HrServiceaprvDtlRepo dtlRepo;

    @Autowired
    HrServiceUserRepo serviceUserRepo;

    @Autowired
    ModelService modelService;

    @Transactional
    public HrServiceaprvMst saveItems(HrServiceaprvMst master) {

        modelService.bindAccessInfoWithNoWhenInsert(master);
        master = modelService.save(masterRepo, master);

        if (master.DTL_LIST != null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
            
            for (HrServiceaprvDtl dtl : master.DTL_LIST) {
                
                if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
                    serviceUserRepo.deleteById(dtl.pickNo());
                } else {
                    modelService.saveDtls(serviceUserRepo, dtl, dtl.DTL_LIST);
                }
                
            }
            
        }
        return master;
    }
    
    @Transactional
    public List<HrServiceaprvMst> saveItems2(List<HrServiceaprvMst> masterList) {

        for (HrServiceaprvMst hrServiceaprvMs : masterList) {

            modelService.bindAccessInfoWithNoWhenInsert(hrServiceaprvMs);
            hrServiceaprvMs = modelService.save(masterRepo, hrServiceaprvMs);
            if (hrServiceaprvMs.DTL_LIST != null) {
                hrServiceaprvMs.DTL_LIST = modelService.saveDtls(dtlRepo, hrServiceaprvMs, hrServiceaprvMs.DTL_LIST);

                for (HrServiceaprvDtl DTL : hrServiceaprvMs.DTL_LIST) {

                    modelService.saveDtls(serviceUserRepo, DTL, DTL.DTL_LIST);
                }

            }

        }
        return masterList;
    }

    @Transactional
    public List<HrServiceUser> saveServiceUser(List<HrServiceUser> masterList) {

        return modelService.saveDtls(masterRepo, masterList);
    }

    @Transactional
    public HrServiceaprvMst save(HrServiceaprvMst master) {
        modelService.bindAccessInfoWithNoWhenInsert(master);
        master = modelService.save(masterRepo, master);
        if (master.DTL_LIST != null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }
        return master;
    }

    @Transactional
    public boolean delete(Long serviceprvNo) {
        serviceUserRepo.delete(serviceprvNo);
        dtlRepo.delete(serviceprvNo);
        masterRepo.deleteById(serviceprvNo);
        return true;
    }
    
      @Transactional
    public boolean deleteServiceApprove(Long serviceaprvDtlNo) {
        serviceUserRepo.deleteUserService(serviceaprvDtlNo);
        dtlRepo.deleteById(serviceaprvDtlNo);
      //SERVICEAPRVDTL_NO
        return true;
    }
    
    @Transactional
     public List<HrServiceaprvMst> delete(List<HrServiceaprvMst> masterList) {
        Long serviceprvNo = null;
        for (HrServiceaprvMst hrServiceaprvMs : masterList) {

            serviceUserRepo.delete(hrServiceaprvMs.SERVICEAPRVDTL_NO);
          
            serviceprvNo = hrServiceaprvMs.SERVICEAPRV_NO;
        }
        dtlRepo.delete(serviceprvNo);
        masterRepo.deleteById(serviceprvNo);
        return masterList;

    }
}
