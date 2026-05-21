/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1055Dao;
import com.pridesyserp.hr.jpa.entity.HrReq;
import com.pridesyserp.hr.jpa.entity.SaAppsetApproval;
import com.pridesyserp.hr.jpa.repo.HrReqRepo;
import com.pridesyserp.hr.jpa.repo.HrReqdtlRepo;
import com.pridesyserp.hr.jpa.repo.SaAppsetApprovalRepo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1055 Requisition Approval
 */
@Service
public class HR1055Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrReqRepo masterRepo;
    @Autowired
    HrReqdtlRepo dtlRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    SaAppsetApprovalRepo saAppsetApprovalRepo;

    @Autowired
    HR1055Dao dao;

    @Transactional
    public List<HrReq> saveReq(List<HrReq> masterList) {
        List<HrReq> result = new ArrayList<>();
        for (HrReq reqList : masterList) {
            modelService.bindAccessInfoWithNoWhenInsert(reqList);
            reqList = modelService.save(masterRepo, reqList);
            reqList.DTL_LIST = modelService.saveDtls(dtlRepo, reqList, reqList.DTL_LIST);
            result.add(reqList);
        }

        return result;

    }

    @Transactional
    public HrReq save(HrReq master) {
        modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
        master = modelService.save(masterRepo, master);

        if (master.DTL_LIST != null) {
            master.DTL_LIST = modelService.saveDtls(dtlRepo, master, master.DTL_LIST);
        }

        return master;
    }

    @Transactional
    public Map processUpdateData(HrReq data) {
        Map result = dao.processUpdateData(data);
        return result;

    }

    @Transactional
    public List<SaAppsetApproval> saAppsetApprovalList(List<SaAppsetApproval> data) {
        return modelService.saveDtls(saAppsetApprovalRepo, data);
    }

    //#API_SECTION#
}
