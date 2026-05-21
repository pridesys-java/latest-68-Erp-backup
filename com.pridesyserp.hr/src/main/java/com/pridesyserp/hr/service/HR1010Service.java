/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1010Dao;
import com.pridesyserp.hr.jpa.entity.HrLeave;
import com.pridesyserp.hr.jpa.entity.HrLeaveAdvPriority;
import com.pridesyserp.hr.jpa.entity.HrLeavePrevSal;
import com.pridesyserp.hr.jpa.entity.HrLeaveSalaryElement;
import com.pridesyserp.hr.jpa.entity.HrLeavepol;
import com.pridesyserp.hr.jpa.repo.HrConfigRepo;
import com.pridesyserp.hr.jpa.repo.HrLeaveAdvPriorityRepo;
import com.pridesyserp.hr.jpa.repo.HrLeaveAdvPrioritydtlRepo;
import com.pridesyserp.hr.jpa.repo.HrLeavePrevSalRepo;
import com.pridesyserp.hr.jpa.repo.HrLeaveRepo;
import com.pridesyserp.hr.jpa.repo.HrLeaveSalaryElementRepo;
import com.pridesyserp.hr.jpa.repo.HrLeavepolRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * HR_1010 Policies
 */
@Service
public class HR1010Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrLeaveRepo masterLeaveRepo;

    @Autowired
    HrLeavepolRepo dtlPolRepo;

    @Autowired
    HrLeaveAdvPriorityRepo masterLeaveAdvRepo;

    @Autowired
    HrLeaveAdvPrioritydtlRepo dtlveAdvDtlRepo;

    @Autowired
    HrLeavePrevSalRepo masterLeavePrevSalRepo;
    @Autowired
    HrLeaveSalaryElementRepo masterLeaveSalaryElementRepo;

    @Autowired
    HrLeavepolRepo leavePolRepo;

    @Autowired
    HrConfigRepo configRepo;

    @Autowired
    ModelService modelService;
    @Autowired
    SpRepo spRepo;
    @Autowired
    HR1010Dao dao;

    @Transactional
    public HrLeave saveLeave(HrLeave master) {

        modelService.bindAccessInfoWithNoWhenInsert(master);
        master = modelService.save(masterLeaveRepo, master);

        if (master.HRLEAVEPOL.SQL_STATE > 0) {
            if (master.HRLEAVEPOL.isInsert()) {
                master.HRLEAVEPOL.LEAVE_NO = master.pickNo();
            }
            modelService.bindAccessInfoWithNoWhenInsert(master.HRLEAVEPOL);
            master.HRLEAVEPOL = modelService.save(dtlPolRepo, master.HRLEAVEPOL);
        }

        if (!master.DTL_POL_LIST.isEmpty()) {

            master.DTL_POL_LIST = modelService.saveDtls(dtlPolRepo, master, master.DTL_POL_LIST);
        }

        return master;
    }

    @Transactional
    public HrLeave saveConfig(HrLeave master) {

        configRepo.updateConfig(master.HR_LEAVE_HOUR, auth.getUserNo());
        return master;
    }

    @Transactional
    public HrLeaveAdvPriority saveLeavePirioty(HrLeaveAdvPriority master) {

        modelService.bindAccessInfoWithNoWhenInsert(master);
        master = modelService.save(masterLeaveAdvRepo, master);
        if (master.DTL_LIST != null) {

            master.DTL_LIST = modelService.saveDtls(dtlveAdvDtlRepo, master, master.DTL_LIST);
        }

        return master;
    }

    @Transactional
    public boolean deleteLeave(Long leaveNo) {
        dtlPolRepo.delete(leaveNo);
        masterLeaveRepo.deleteById(leaveNo);
        return true;
    }

    @Transactional
    public boolean deletePriroty(Long leaveAdvNo) {
        dtlveAdvDtlRepo.delete(leaveAdvNo);
        masterLeaveAdvRepo.deleteById(leaveAdvNo);
        return true;
    }

    @Transactional
    public List<HrLeavePrevSal> saveLeavePrevSal(List<HrLeavePrevSal> masterList) {

        return modelService.saveDtls(masterLeavePrevSalRepo, masterList);
    }

    @Transactional
    public List<HrLeaveSalaryElement> saveLeaveSalaryElement(List<HrLeaveSalaryElement> master) {

        return modelService.saveDtls(masterLeaveSalaryElementRepo, master);
    }

    @Transactional
    public List<HrLeavepol> processApplyRule(List<HrLeavepol> dataList) {

        dataList = dao.processApplyRule(dataList);

        return dataList;

    }

    @Transactional
    public void processApply(HrLeavepol hrLeavepol) {

        dao.processApply(hrLeavepol);
    }

}
