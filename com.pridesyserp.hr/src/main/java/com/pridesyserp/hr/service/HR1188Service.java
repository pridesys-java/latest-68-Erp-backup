/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.hr.dao.HR1188Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1188Service {

    @Autowired
    HR1188Dao dao;

    @Transactional
    public Map procHodAdd(Map<String, Object> data) {

        return dao.procHodAdd(data);
    }

    @Transactional
    public Map procHodReject(Map<String, Object> data) {

        return dao.procHodReject(data);
    }

}
