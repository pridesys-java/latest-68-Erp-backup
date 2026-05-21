
package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.dao.SA1001Dao;
import com.pridesyserp.sa.dto.SaCompanyDto;
import com.pridesyserp.sa.jpa.entity.SaOrganization;
import com.pridesyserp.sa.jpa.repo.SaOrganizationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class SA1001Service {

    @Autowired
    AuthService auth;

    @Autowired
    ModelService modelService;

    @Autowired
    SaOrganizationRepo masterRepo;

    @Autowired
    private CommonService commonService;


    //  @Autowired
    //  SaCompanyRepo masterRepo;

    @Autowired
    SpRepo spRepo;

    @Autowired
    SA1001Dao dao;

    @Autowired
    KeyDao keyDao;

    @Transactional
    public Map<String, Object> saveSaOrganization(Map<String, Object> request) {

        Map<String, Object> masterData = modelService.filterByEntity(request, SaOrganization.class);

        ObjectMapper objectMapper = new ObjectMapper();
        SaOrganization master = objectMapper.convertValue(masterData, SaOrganization.class);
        if (master.SQL_STATE == Model.SQL_STATE_UPDATE) {
            commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaOrganization.class, masterData);
        }


        return request;
    }


    public SaCompanyDto saveSaCompany(SaCompanyDto data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data.SS_MODIFIER = auth.getUserNo();
            data = dao.updateSaCompany(data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            data = dao.saveSaCompany(data);
        }

        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            dao.deleteByData(data);
        }
        return data;
    }

    @Transactional
    public boolean delete(Long id) {
        masterRepo.deleteById(id);
        return true;
    }

}

    

