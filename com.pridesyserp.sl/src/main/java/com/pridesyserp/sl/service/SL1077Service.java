/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1077Dao;
import com.pridesyserp.sl.dto.SL1014Dto;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class SL1077Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;

    @Autowired
    SL1077Dao dao;

    @Transactional
    public Map prcChkBoxChanged(SL1014Dto master) {

        Map result = dao.prcChkBoxChanged(master);
        return result;

    }

}
