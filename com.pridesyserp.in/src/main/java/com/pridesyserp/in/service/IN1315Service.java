/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.in.dao.IN1315Dao;
import com.pridesyserp.in.dto.IN1027AssetDto;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.pridesyserp.in.jpa.repo.InTrndtlitemsRepo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
//#IMPORT_SECTION#

/**
 *
 * @author LENOVO
 */
@Service
public class IN1315Service {

    @Autowired
    AuthService auth;

    @Autowired
    ModelService modelService;

    @Autowired
    IN1315Dao in1315dao;

    @Transactional
    public String save(Map<String, Object> params) {

        Map map = in1315dao.save(params);

        String id = map.get("P_PURGROUP_NO_OUT").toString();

        List<Map<String, Object>> dtlList = (List<Map<String, Object>>) params.get("DTL_LIST");

        List<Map<String, Object>> updatedParams = dtlList.stream()
                .map(p -> {
                    Map<String, Object> updatedDetail = new HashMap<>(p);
                    updatedDetail.put("P_PURGROUP_NO", id);
                    return updatedDetail;
                })
                .collect(Collectors.toList());

        updatedParams.forEach(in1315dao::saveDtl);

        return "200";
    }

    //#API_SECTION#
}
