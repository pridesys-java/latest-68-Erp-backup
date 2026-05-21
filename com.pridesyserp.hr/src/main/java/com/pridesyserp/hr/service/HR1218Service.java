package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import java.util.List; 
import com.pridesyserp.hr.jpa.entity.HrPensionElementPolMst;
import com.pridesyserp.hr.jpa.repo.HrPensionElementPolMstRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionElementPolDtlRepo;
import com.pridesyserp.hr.jpa.entity.HrPensionPayrollElePol;
import com.pridesyserp.hr.jpa.repo.HrPensionPayrollElePolRepo;
//#IMPORT_SECTION#



@Service
public class HR1218Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrPensionElementPolMstRepo hrPensionElementPolMstRepo;

    @Autowired
    HrPensionElementPolDtlRepo hrPensionElementPolDtlRepo;

    @Transactional
    public HrPensionElementPolMst savePensionElementPolMst(HrPensionElementPolMst data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPensionElementPolMstRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPensionElementPolMstRepo, data);
        }
        if(data.HrPensionElementPolDtl != null && data.HrPensionElementPolDtl.size()>0){  // if error, add @Transient public List<ChildModel> DTL_LIST; in master model
            data.HrPensionElementPolDtl = modelService.saveDtls(hrPensionElementPolDtlRepo, data, data.HrPensionElementPolDtl);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPensionElementPolMstRepo.deleteById(data.pickNo());
        }
        return data;
    }

    @Autowired
    HrPensionPayrollElePolRepo hrPensionPayrollElePolRepo;

    @Transactional
    public List<HrPensionPayrollElePol> hrPensionPayrollElePol(List<HrPensionPayrollElePol> data) {
        return modelService.saveDtls(hrPensionPayrollElePolRepo, data);
    }

    //#API_SECTION#


} 
