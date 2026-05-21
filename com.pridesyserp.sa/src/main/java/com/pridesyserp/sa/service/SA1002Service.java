
package com.pridesyserp.sa.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.CommonService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.sa.dao.SA1002Dao;
import com.pridesyserp.sa.jpa.entity.SaBmCalendar;
import com.pridesyserp.sa.jpa.entity.SaBmPeriod;
import com.pridesyserp.sa.jpa.repo.SaBmCalendarRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.pridesyserp.sa.jpa.repo.SaBmPeriodRepo;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class SA1002Service {


    @Autowired
    AuthService auth;

    @Autowired
    ModelService modelService;

    @Autowired
    private CommonService commonService;

    @Autowired
    SaBmPeriodRepo masterRepo;

    @Autowired
    SaBmCalendarRepo masterRepo2;

    @Autowired
    SpRepo spRepo;

    @Autowired
    SA1002Dao dao;


    @Autowired
    KeyDao keyDao;

    @Transactional
    public Map<String, Object> saveBmPeriod(Map<String, Object> request) {

        Map<String, Object> masterData = modelService.filterByEntity(request, SaBmPeriod.class);
        ObjectMapper objectMapper = new ObjectMapper();
        SaBmPeriod master = objectMapper.convertValue(masterData, SaBmPeriod.class);

        if (Objects.equals(master.SQL_STATE, Model.SQL_STATE_INSERT)) {

            master = modelService.bindAccessInfoWithNoWhenInsert(master);
            master = modelService.save(masterRepo, master);
            request.put(commonService.getPkName(SaBmPeriod.class), master.pickNo());
            request.put("SQL_STATE", Model.SQL_STATE_UPDATE);

        } else if (Objects.equals(master.SQL_STATE, Model.SQL_STATE_UPDATE)) {
            commonService.updateBySqlQueryForDynamicJson(master.pickTableName(), SaBmPeriod.class, masterData);
        }
        if (request.get("BmCalendar") != null) {
            List<Map<String, Object>> dtlList = modelService.saveDtl(masterRepo2, master,
                    (List<Map<String, Object>>) request.get("BmCalendar"), SaBmCalendar.class);

            request.put("BmCalendar", dtlList);
        }
        if (Objects.equals(master.SQL_STATE, Model.SQL_STATE_DELETE)) {
            masterRepo.delete(master);
        }
        return request;
    }
    @Transactional
    public boolean delete(SaBmPeriod data) {
        dao.deleteByData(data);
        return true;
    }
}
