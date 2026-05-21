/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.in.dao.IN1302Dao;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author ASIF AHMED (08-Mar-2022)
 */
@Service
public class IN1302Service {

    @Autowired
    IN1302Dao dao;

    @Transactional
    public Map procPurStatusUpdate(Map<String, Object> data) {

        return dao.procPurStatusUpdate(data);

    }

}
