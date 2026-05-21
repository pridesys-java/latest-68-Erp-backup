package com.pridesyserp.in.service;
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


import com.pridesyserp.in.dao.IN1311Dao;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author ASIF AHMED (31-Jan-2022)
 */
@Service
public class IN1311Service {

    @Autowired
    IN1311Dao dao;

    @Transactional
    public Map procGetPurUpdateStatus(Map<String, Object> data) {

        return dao.procGetPurUpdateStatus(data);

    }

}
