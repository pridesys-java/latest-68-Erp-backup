/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.ac.jpa.entity.AcProcesscost;
import com.pridesyserp.ac.jpa.entity.AcProcesscostLinewise;
import com.pridesyserp.ac.jpa.entity.AcProcesscostdtl;
import com.pridesyserp.ac.jpa.repo.AcProcesscostDtlRepo;
import com.pridesyserp.ac.jpa.repo.AcProcesscostLinewiseRepo;
import com.pridesyserp.ac.jpa.repo.AcProcesscostRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 *
 * @author Md. Meher Dewan
 */

@Service
@RequiredArgsConstructor
public class AC1100ServiceImpl implements AC1100Service {

    private final ModelService modelService;
    private final AcProcesscostRepo masterRepo;
    private final AcProcesscostDtlRepo dtlRepo;
    private final AcProcesscostLinewiseRepo processCostLineWiseRepo;
    private final CommonService commonService;

    @Override
    @Transactional
    public Map<String, Object> saveProcessCost(Map<String, Object> request) {

        Map<String, Object> masterData = modelService.filterByEntity(request, AcProcesscost.class);
        ObjectMapper objectMapper = new ObjectMapper();
        AcProcesscost master = objectMapper.convertValue(masterData, AcProcesscost.class);

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            master = modelService.bindAccessInfoWithNoAndIdWhenInsert(master);
            master = modelService.save(masterRepo, master);

            request.put(commonService.getPkName(AcProcesscost.class), master.pickNo());
            request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

        } else if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), AcProcesscost.class, masterData);
        }

        if (request.get("DTL_LIST") != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(dtlRepo, master, (List<Map<String, Object>>) request.get("DTL_LIST"),
                    AcProcesscostdtl.class);

            request.put("DTL_LIST", dtlList);
        }

        if (request.get("AC_PROCESSCOST_LINEWISE") != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(processCostLineWiseRepo, master, (List<Map<String, Object>>) request.get("AC_PROCESSCOST_LINEWISE"),
                    AcProcesscostLinewise.class);

            request.put("AC_PROCESSCOST_LINEWISE", dtlList);
        }

        if (master.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(master.pickNo());
        }

        return request;
    }


    @Override
    public boolean deleteProcessCost(Long id) {
        masterRepo.deleteById(id);
        return true;
    }

    @Override
    public boolean deleteProcessCostDtl(Long dtlId) {
        dtlRepo.deleteById(dtlId);
        return true;
    }

}
