/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.sl.service;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sl.dao.SL1022Dao;
import com.pridesyserp.sl.jpa.entity.SlReturn;
import com.pridesyserp.sl.jpa.repo.SlReturnRepo;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class SL1022Service {

    @Autowired
    AuthService auth;
    @Autowired
    ModelService modelService;
    @Autowired
    SlReturnRepo masterRepo;

    @Autowired
    SL1022Dao dao;

    @Transactional

    public Map savePostVoucher(SlReturn master) {

        Map result = dao.savePostVoucher(master);
        return result;

    }

}
