package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.CoreFileService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1280Dao;
import com.pridesyserp.hr.jpa.repo.HrAppInterviewRepo;
import com.pridesyserp.hr.jpa.repo.HrAppInterviewUploadRepo;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

/**
 *
 * @author Asif Ahmed on 18-Jul-2022
 */
@Service
public class HR1280Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrAppInterviewRepo appInterviewRepo;

    @Autowired
    HrAppInterviewUploadRepo tempUploadRepo;

    @Autowired
    HR1280Dao dao;

    @Autowired
    CoreFileService coreFileService;

    @Autowired
    private NamedParameterJdbcTemplate db;

    public Map procAppinterviewUpload(Map<String, Object> params) {
        return dao.procAppinterviewUpload(params);
    }
}
