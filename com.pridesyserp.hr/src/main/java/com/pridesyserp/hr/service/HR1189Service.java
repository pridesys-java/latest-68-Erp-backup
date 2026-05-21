/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrLoanAdvReqDocVerMem;
import com.pridesyserp.hr.jpa.repo.HrLoanAdvReqDocVerRepo;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1189Service {

    @Autowired
    HrLoanAdvReqDocVerRepo approvalRepo;

    @Autowired
    ModelService modelService;

    @Transactional
    public List<HrLoanAdvReqDocVerMem> saveApprovalList(List<HrLoanAdvReqDocVerMem> approvalList) {

        return modelService.saveDtls(approvalRepo, approvalList);
    }
}
