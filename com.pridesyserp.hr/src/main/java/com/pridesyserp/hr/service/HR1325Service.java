/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1325Dao;
import com.pridesyserp.hr.dto.HR1325Dto;
import com.pridesyserp.hr.dto.Hr_1325_Dto_Child;
import com.pridesyserp.hr.dto.Hr_1325_Dto_parent;
import com.pridesyserp.hr.jpa.entity.HrFuelBill;
import com.pridesyserp.hr.jpa.entity.HrFuelBillMst;
import com.pridesyserp.hr.jpa.repo.HrFuelBillMstRepo;
import com.pridesyserp.hr.jpa.repo.HrFuelBillRepo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.lang.String;
@Service
public class HR1325Service {
    @Autowired
    AuthService auth;
        
    @Autowired
    ModelService modelService;
    
    @Autowired
    HrFuelBillMstRepo masterRepo;

    @Autowired
    HrFuelBillRepo masterRepo2;
    
    @Autowired
    HR1325Dao dao;
    
//    @Autowired
//    CoreFileService coreFileService;
    
    
    @Transactional
    public HrFuelBillMst save(HrFuelBillMst data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(masterRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(masterRepo, data);
        }
        if (data.HrFuelBill != null && data.HrFuelBill.size()>0){
            data.HrFuelBill = modelService.saveDtls(masterRepo2,data,data.HrFuelBill);
        }

        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
             masterRepo.deleteById(data.pickNo());
        }
        return data;
    }
        
        
   @Transactional
    public boolean delete(HrFuelBillMst data) {
        dao.deleteByData(data);
        return true;
    }
    
    @Transactional
    public List<HrFuelBill> delete2(List<HrFuelBill> data) {
        
         try{
                data.forEach(
                        e ->{
                         dao.deleteByDtlData(e);
                        } );
           } catch(Exception e) {
               
           }
        return data;           
    }    
        
    @Transactional
    public List<HR1325Dto> createFuelBillMst(List<HR1325Dto> data) {
//       for (HR1325Dto hr1325Dto : data){
           try{
                data.forEach(
                        e ->{
                Map result = dao.createFuelBillMst(e);
                e.P_OUT_MSG = result.get("P_OUT_MSG").toString();
                e.P_OUT_CODE = result.get("P_OUT_MSG").toString();
                        } );
           } catch(Exception e) {
               
           }
           
//       }
        return data;

    } 
    
    @Transactional
    public List<HR1325Dto> deleteFuelBillMst(List<HR1325Dto> data) {
//       for (HR1325Dto hr1325Dto : data){
           try{
                data.forEach(
                        e ->{
                Map result = dao.deleteFuelBillMst(e);
                e.P_OUT_MSG = result.get("P_OUT_MSG").toString();
                e.P_OUT_CODE = result.get("P_OUT_MSG").toString();
                        } );
           } catch(Exception e) {
               
           }
           
//       }
        return data;

    } 
    

    @Transactional
    public Hr_1325_Dto_parent getExcelSheetData(Hr_1325_Dto_parent data) {

        
        List<Hr_1325_Dto_Child> childData = data.Hr_1325_Dto_Child;
        for(int i=0;i< childData.size();i++ ){
            HashMap<String, Object> param = new HashMap();
            param.put("EFFECTIVE_DATE", data.EFFECTIVE_DATE);
            param.put("FUEL_BILL_MST_NO", data.FUEL_BILL_MST_NO);
            param.put("ELEMENT_NO", data.ELEMENT_NO);
            param.put("P_EMP_ID", childData.get(i).UPLOADED_EMP_ID);
            param.put("P_COMPANY_NO", auth.getCompanyNo());
            try {
            Map result = dao.GetEmpInfo(param);
            String x =result.get("EMP_NAME_ID").toString();
            if( result.get("EMP_NO") != null ){
                childData.get(i).EMP_NO = Long.valueOf( result.get("EMP_NO").hashCode());
                childData.get(i).EMP_ID = childData.get(i).UPLOADED_EMP_ID;
                childData.get(i).EMP_NAME = x.substring(0, x.length()-8);
                childData.get(i).EMP_NAME_ID = result.get("EMP_NAME_ID").toString();
                childData.get(i).EMP_TYPE = result.get("EMP_TYPE_NAME").toString();
                childData.get(i).JOB_LOC = result.get("JOBLOC_NAME").toString();
                childData.get(i).JOB_TITLE = result.get("JOBTITLE").toString();
                childData.get(i).BU_NAME = result.get("BU_NAME").toString();
//                childData.get(i).EMP_NO =Long.parseLong( result.get("EMP_NO").toString()); x.substring(0, x.length()-7);
                
                param.put("P_EMP_NO", childData.get(i).EMP_NO);
                try{
                    Map paymentCheck = dao.fetchData(param);
                    if(paymentCheck.get("FUEL_BILL_START_DATE")!=null){
                        childData.get(i).P_OUT_CODE = "000";
                        childData.get(i).P_OUT_MSG = "Payment found on "+paymentCheck.get("FUEL_BILL_START_DATE").toString();
                    } else {
                        childData.get(i).P_OUT_CODE = "001";
                        childData.get(i).P_OUT_MSG = "OK";
                        childData.get(i).PAID_AMT = childData.get(i).UPLOADED_PAID_AMT;
                    }
                } catch(Exception e){
                    childData.get(i).P_OUT_CODE = "001";
                    childData.get(i).P_OUT_MSG = "OK";
                    childData.get(i).PAID_AMT = childData.get(i).UPLOADED_PAID_AMT;
                }
            } else {
                childData.get(i).P_OUT_CODE = "000";
                childData.get(i).P_OUT_MSG = "EMP ID "+childData.get(i).UPLOADED_EMP_ID+ " NOT FOUND ";
                childData.get(i).PAID_AMT = null;
                
            }
            } catch(Exception e){
                childData.get(i).P_OUT_CODE = "000";
                childData.get(i).P_OUT_MSG = "EMP ID "+childData.get(i).UPLOADED_EMP_ID+ " NOT FOUND ";
                childData.get(i).PAID_AMT = null;
                }
            
        }       
        data.Hr_1325_Dto_Child = childData;
        return data;

    }







}
