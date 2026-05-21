package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1212Dao;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.hr.jpa.entity.HrPenPayrollCategory;
import com.pridesyserp.hr.jpa.entity.HrPenPayrollCategoryEle;
import com.pridesyserp.hr.jpa.repo.HrPenPayrollCategoryRepo;
import com.pridesyserp.hr.jpa.repo.HrPenPayrollCategoryEleRepo;
//#IMPORT_SECTION#

@Service
public class HR1212Service {

    @Autowired
    ModelService modelService;
    
    @Autowired
    HR1212Dao dao;
        
    @Autowired
    HrPenPayrollCategoryRepo hrPenPayrollCategoryRepo;

    @Autowired
    HrPenPayrollCategoryEleRepo hrPenPayrollCategoryEleRepo;

    @Transactional
    public HrPenPayrollCategory hrPenPayrollCategory(HrPenPayrollCategory data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPenPayrollCategoryRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPenPayrollCategoryRepo, data);
        }
        if (data.HrPenPayrollCategoryEle != null) {
            data.HrPenPayrollCategoryEle = modelService.saveDtls(hrPenPayrollCategoryEleRepo, data, data.HrPenPayrollCategoryEle);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPenPayrollCategoryRepo.deleteById(data.pickNo());
        }
        return data;
    }
    
    @Transactional
    public boolean delete(HrPenPayrollCategory data) {
        dao.deleteByData(data);
        return true;
    }
    
    @Transactional
    public boolean delete2(HrPenPayrollCategoryEle data) {
        dao.deleteByDtlData(data);
        return true;
    }

    //#API_SECTION#
}
