/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.in.dao.IN1034Dao;
import com.pridesyserp.in.dto.IN1034Dto;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author LENOVO
 */
@Service
public class IN1034Service {
    @Autowired
    IN1034Dao dao;

    @Transactional
    public Map procItemTrack(IN1034Dto master) {
        Map result = dao.procItemTrack(master);

        return result;

    }

    @Transactional
    public Map procBankDataDelete() {
        Map result = dao.procBankDataDelete();

        return result;

    }

    @Transactional
    public Map procBstockAdjustment() {
        Map result = dao.procBstockAdjustment();

        return result;

    }
    
     @Transactional
    public Map procBatch(IN1034Dto master) {
        Map result = dao.procBatch(master);

        return result;

    }

}
