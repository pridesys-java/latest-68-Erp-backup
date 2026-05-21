package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1208Dao;
import com.pridesyserp.hr.jpa.entity.HrEmp1208;
import com.pridesyserp.hr.jpa.entity.HrSpAward;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author masum
 */
@Service
public class HR1208Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HR1208Dao dao;

    @Transactional
    public List<Map<String, Object>> generatedSpecialAward(List<HrEmp1208> dataList) {
        return dao.generatedSpecialAward(dataList);
    }

    @Transactional
    public List<Map<String, Object>> deleteSpecialAward(List<HrSpAward> dataList) {
        return dao.deleteSpecialAward(dataList);
    }

    @Transactional
    public List<Map<String, Object>> updateSpecialAward(List<HrSpAward> dataList) {
        return dao.updateSpecialAward(dataList);
    }

}
