package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1215Dao;
import com.pridesyserp.hr.dto.HR1215Dto;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.hr.jpa.entity.HrPensionPayrollDtl;
import com.pridesyserp.hr.jpa.entity.HrPensionPayroll;
import com.pridesyserp.hr.jpa.repo.HrPensionPayrollRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionPayrollDtlRepo;
import java.util.List;
import java.util.Map;
//#IMPORT_SECTION#

@Service
public class HR1215Service {

    @Autowired
    ModelService modelService;

    @Autowired
    HrPensionPayrollDtlRepo hrPensionPayrollDtlRepo;


    @Autowired
    HrPensionPayrollRepo hrPensionPayrollRepo;
    
    @Autowired
    HR1215Dao dao;

    @Transactional
    public HrPensionPayroll hrPensionPayroll(HrPensionPayroll data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPensionPayrollRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPensionPayrollRepo, data);
        }
        if (data.HrPensionPayrollDtl != null) {  // if error, add @Transient public List<ChildModel> DTL_LIST; in master model
            data.HrPensionPayrollDtl = modelService.saveDtls(hrPensionPayrollDtlRepo, data, data.HrPensionPayrollDtl);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            if(data.HrPensionPayrollDtl.size()>0)
                hrPensionPayrollDtlRepo.delete(data.PENSION_PAYROLL_NO);
            hrPensionPayrollRepo.deleteById(data.pickNo());
        }
        return data;
    }
    
    @Transactional
    public List<HR1215Dto> createPensionPayroll(List<HR1215Dto> data) {
       for (int i=0; i <data.size(); i++){
           
           try{
                HR1215Dto hr1215Dto = data.get(i);
                hr1215Dto = dao.createPensionPayroll(hr1215Dto);
                data.set(i, hr1215Dto);
           } catch(Exception e) {
               
           }
           
       }
        return data;

    }
    
//    @Transactional
//    public boolean delete(HrPensionPayroll data) {
//        dao.deleteByData(data);
//        return true;
//    }
//    
//    @Transactional
//    public boolean delete2(HrPensionPayrollDtl data) {
//        dao.deleteByDtlData(data);
//        return true;
//    }
    
    @Transactional
    public List<HR1215Dto> modifyPensionPayrollMultiple(List<HR1215Dto> data) {
       for (int i=0; i <data.size(); i++){
           
           try{
                HR1215Dto hr1215Dto = data.get(i);
                hr1215Dto = dao.modifyPensionPayrollMultiple(hr1215Dto);
                data.set(i, hr1215Dto);
           } catch(Exception e) {
               
           }
           
       }
        return data;

    }
    
//    @Transactional
//    public boolean delete(HrPensionPayroll data) {
//        if(data.HrPensionPayrollDtl.size()>0)
//            hrPensionPayrollDtlRepo.delete(data.PENSION_PAYROLL_NO);
//        hrPensionPayrollRepo.deleteById(data.PENSION_PAYROLL_NO);
//        return true;
//    }
    

    //#API_SECTION#
}
