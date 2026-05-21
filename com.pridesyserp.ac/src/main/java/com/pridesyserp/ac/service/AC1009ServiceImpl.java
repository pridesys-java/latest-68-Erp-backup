/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.AC1009Dao;
import com.pridesyserp.ac.model.Reference;
import com.pridesyserp.ac.model.RepSetup;
import com.pridesyserp.ac.model.RepSetupDtl;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author pridesys
 */
@Service
public class AC1009ServiceImpl implements AC1009Service {

    private AuthService authService;
    private AC1009Dao dao;

    @Autowired
    public AC1009ServiceImpl(AuthService _authService, AC1009Dao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }

    @Override
    @Transactional
    public RepSetup saveRepositorySetup(RepSetup repositorySetup) {
        repositorySetup.SS_CREATOR = authService.getUserNo();
        repositorySetup.SS_OG_NO = authService.getCompanyNo();
        repositorySetup.SS_MODIFIER = authService.getUserNo();
        repositorySetup.COMPANY_NO = authService.getCompanyNo();
        //bank = dao.saveBank(bank);

        if (repositorySetup.SQL_STATE != KEY.SQL_DELETE) {
            repositorySetup = dao.saveRepositorySetup(repositorySetup);
        }

        if (repositorySetup.RepositoryDtlList != null) {
            //   this.saveBankDtls(bank.bankDtls);
            repositorySetup.RepositoryDtlList = this.saveRepositoryDtl(repositorySetup.RepositoryDtlList);
        }

        return repositorySetup;
    }
    @Override
//    @Transactional
    public List<RepSetupDtl> saveRepositoryDtl(List<RepSetupDtl> RepositoryDtlList) {
        List<RepSetupDtl> resultReposetory = new ArrayList<>();
        for (RepSetupDtl RepType : RepositoryDtlList) {
            RepType.SS_CREATOR = authService.getUserNo();
            RepType.SS_OG_NO = authService.getCompanyNo();
            RepType.COMPANY_NO = authService.getCompanyNo();
            RepType.SS_MODIFIER = authService.getUserNo();
            RepType.RP_NO = RepSetup.RP_NUMBER;
            RepSetupDtl repdtl = dao.saveRepositoryDtl(RepType);
            if (repdtl.SQL_STATE != KEY.SQL_DELETE) {
                resultReposetory.add(repdtl);
            }

        }
        return resultReposetory;
    }

}
