/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.jpa.repo.SlSalescontractAmRepo;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class SL1021Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    SlSalescontractAmRepo masterRepo;

    @Autowired
    SpRepo spRepo;

    @Transactional
    public boolean delete(Long udRcv, Long contractAmNo) {

        masterRepo.updateSalesContact(udRcv, contractAmNo);
        return true;
        //UD_RCV, CONTRACT_AM_NO
    }

}
