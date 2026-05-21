/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.entity.SlDoctype;
import com.pridesyserp.sl.jpa.entity.SlSalescontract;
import com.pridesyserp.sl.jpa.repo.SlDoctypeRepo;
import com.pridesyserp.sl.jpa.repo.SlSalescontractRepo;
import com.pridesyserp.sl.jpa.repo.SlSalescontractdtlRepo;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class SL1033Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;

    @Autowired
    SlSalescontractRepo repo;
    
    @Autowired
    SlSalescontractdtlRepo dtlRepo;

    @Autowired
    SlDoctypeRepo docTypeRepo;

    @Autowired
    SpRepo spRepo;

    @Transactional
    public SlSalescontract saveSalesContract(SlSalescontract master) {
        modelService.bindAccessInfoWithNoWhenInsert(master);
        master = modelService.save(repo, master);

        if (master.DTL_LIST!= null) {

            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);

        }

        return master;
    }

    @Transactional
    public boolean delete(Long contractNo) {
       dtlRepo.delete(contractNo);
        repo.deleteById(contractNo);
        return true;
        //CONTRACT_NO
    }
    
     @Transactional
    public List<SlDoctype> savedocType(List<SlDoctype> master) {

        return modelService.saveDtlsWithId(docTypeRepo, master);

    }

}
