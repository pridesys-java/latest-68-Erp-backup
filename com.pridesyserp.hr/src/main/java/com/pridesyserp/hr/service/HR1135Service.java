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
import com.pridesyserp.hr.jpa.entity.HrSaLookupdtl;
import com.pridesyserp.hr.jpa.entity.HrSaThana;
import com.pridesyserp.hr.jpa.entity.HrSaUnion;
import com.pridesyserp.hr.jpa.repo.HrSaLookupdtlRepo;
import com.pridesyserp.hr.jpa.repo.HrSaPostOfficeRepo;
import com.pridesyserp.hr.jpa.repo.HrSaThanaRepo;
import com.pridesyserp.hr.jpa.repo.HrSaUnionRepo;
import com.pridesyserp.hr.jpa.repo.HrSaVillageRepo;

import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 *
 * HR_1135 Demographic Information
 */
@Service
public class HR1135Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrSaLookupdtlRepo lookupdtlRepo;
    @Autowired
    HrSaThanaRepo thanaRepo;
    @Autowired
    HrSaPostOfficeRepo postOfficeRepo;

    @Autowired
    HrSaUnionRepo unionRepo;   


    @Autowired
    HrSaVillageRepo villageRepo;

    @Autowired
    ModelService modelService;
    
      @Autowired
    private KeyDao keyDao;

  

    @Transactional
    public List<HrSaLookupdtl> save(List<HrSaLookupdtl> masterList) {

        for (HrSaLookupdtl saLookupdtl : masterList) {

            if (saLookupdtl.SQL_STATE == Model.SQL_STATE_INSERT) {
                saLookupdtl.LOOKUPDTL_NO = keyDao.getPk(saLookupdtl.pickTableName(), "LOOKUPDTL_NO", "1001");

            }

            saLookupdtl = modelService.save(lookupdtlRepo, saLookupdtl);

            if (saLookupdtl.DTL_THANA_LIST != null) {

                for (HrSaThana dtlThana : saLookupdtl.DTL_THANA_LIST) {
                    modelService.bindAccessInfoWithNoWhenInsert(dtlThana);
                    dtlThana = modelService.save(thanaRepo, dtlThana);
                    if (dtlThana.DTL_PO_LIST!=null) {
                        dtlThana.DTL_PO_LIST = modelService.saveDtls(postOfficeRepo, dtlThana, dtlThana.DTL_PO_LIST);
                    }

                    if (dtlThana.DTL_UNION_LIST!=null) {
                        dtlThana.DTL_UNION_LIST = modelService.saveDtls(unionRepo, dtlThana, dtlThana.DTL_UNION_LIST);
                        for (HrSaUnion dtlUnion : dtlThana.DTL_UNION_LIST) {
                            if (dtlUnion.DTL_VILLAGE_LIST != null) {
                                dtlUnion.DTL_VILLAGE_LIST = modelService.saveDtls(villageRepo, dtlUnion, dtlUnion.DTL_VILLAGE_LIST);

                            }
                        }

                    }
                }
            }

        }

        return masterList;

    }

    @Transactional
    public boolean deleteThana(Long thanaNo) {
        thanaRepo.deleteVillage(thanaNo);
        unionRepo.deleteUnion(thanaNo);
        postOfficeRepo.deletePostOffice(thanaNo);
        thanaRepo.deleteThana(thanaNo);
        return true;
        
    }

    @Transactional
    public boolean deleteUnion(Long unionNo) {
        villageRepo.deleteVillage(unionNo);
        unionRepo.deleteById(unionNo);

        return true;
      
    }
    
     @Transactional
    public boolean deleteDistric(Long districtNo) {

        lookupdtlRepo.delete(districtNo);
      
        return true;

    }
}
