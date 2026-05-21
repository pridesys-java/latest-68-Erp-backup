package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.service.ModelService; 
import com.pridesyserp.hr.dao.HR1202Dao;
import com.pridesyserp.hr.dto.HR1202Dto;
import org.springframework.beans.factory.annotation.Autowired; 
import javax.transaction.Transactional; 
import org.springframework.stereotype.Service; 
import com.pridesyserp.hr.jpa.entity.HrPensionTran;
import com.pridesyserp.hr.jpa.entity.HrPensionTranLoanInfo;
import com.pridesyserp.hr.jpa.repo.HrPensionTranRepo;
import com.pridesyserp.hr.jpa.repo.HrPensionTranLoanInfoRepo;
import java.util.List;
import java.util.Map;
//#IMPORT_SECTION#


@Service
public class HR1202Service {

    @Autowired
    ModelService modelService;
    
    @Autowired
    HR1202Dao dao;

    @Autowired
    HrPensionTranRepo hrPensionTranRepo;

    @Autowired
    HrPensionTranLoanInfoRepo hrPensionTranLoanInfoRepo;

    @Transactional
    public HrPensionTran hrPensionTran(HrPensionTran data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(hrPensionTranRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(hrPensionTranRepo, data);
        }
        if(data.HrPensionTranLoanInfo != null){  // if error, add @Transient public List<ChildModel> DTL_LIST; in master model
            data.HrPensionTranLoanInfo = modelService.saveDtls(hrPensionTranLoanInfoRepo, data, data.HrPensionTranLoanInfo);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            hrPensionTranRepo.deleteById(data.pickNo());
        }
        return data;
    }
    
    @Transactional
    public boolean delete(HrPensionTran data) {
        dao.deleteByData(data);
        return true;
    }
    
    @Transactional
    public boolean delete2(HrPensionTranLoanInfo data) {
        dao.deleteByDtlData(data);
        return true;
    }
    
    @Transactional
    public List<HR1202Dto> submit (List<HR1202Dto> data) {
       for (HR1202Dto hr1202Dto : data){
           try{
        
                Map result = dao.submit(hr1202Dto);
                hr1202Dto.P_OUT_MSG = result.get("P_OUT_MSG").toString();
                hr1202Dto.P_OUT_CODE = result.get("P_OUT_MSG").toString();
                      
           } catch(Exception e) {
               
           }
           
       }
        return data;

    }
    
    @Transactional
    public List<HR1202Dto> pensionPayment (List<HR1202Dto> data) {
       for (HR1202Dto hr1202Dto : data){
           try{
        
                Map result = dao.pensionPayment(hr1202Dto);
                hr1202Dto.P_OUT_MSG = result.get("P_OUT_MSG").toString();
                hr1202Dto.P_OUT_CODE = result.get("P_OUT_MSG").toString();
                      
           } catch(Exception e) {
               
           }
           
       }
        return data;

    }

    //#API_SECTION#

} 
