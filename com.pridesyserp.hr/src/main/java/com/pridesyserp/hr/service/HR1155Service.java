/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1155Dao;
import com.pridesyserp.hr.jpa.entity.HrAttnReq;
import com.pridesyserp.hr.jpa.repo.HrAttnReqRepo;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1155Service {

    @Autowired
    AuthService auth;
    @Autowired
    HrAttnReqRepo masterRepo;

    @Autowired
    ModelService modelService;

    @Autowired
    HR1155Dao dao;

    public List<HrAttnReq> processApproval(List<HrAttnReq> masterList) {

        for (HrAttnReq data : masterList) {
            Map result = dao.processApproval(data);

            data.OUT_MSG = ParserUtils.getString(result, "P_OUT_MSG");
        }

        return masterList;

    }

    @Transactional
    public Map processUpdateData(Long attnreqNo, Long statusNo,
            String remarks, Long empNo, Long buNo) {
        Map result = dao.processUpdateData(attnreqNo, statusNo, remarks, empNo, buNo);

        return result;
    }

}
