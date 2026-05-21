/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1092Dao;
import com.pridesyserp.hr.dto.HR1092Dto;
import com.pridesyserp.hr.jpa.entity.HrLeaveopbal;
import com.pridesyserp.hr.jpa.entity.HrLeaveopbalMst;
import com.pridesyserp.hr.jpa.repo.HrLeaveopbalMstRepo;
import com.pridesyserp.hr.jpa.repo.HrLeaveopbalRepo;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1092Service {

    @Autowired
    AuthService auth;
       
    @Autowired
    KeyDao keyDao;

    @Autowired
    HrLeaveopbalMstRepo masterRepo;

    @Autowired
    HrLeaveopbalRepo dtlRepo;

    @Autowired
    ModelService modelService;
    
    @Autowired
    HR1092Dao dao;

    @Transactional
    public HrLeaveopbalMst saveLeaveopbalMst(HrLeaveopbalMst data) {
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(masterRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
//            data.MST_TRAN_ID = keyDao.getId("HR_LEAVEOPBAL_MST", "MST_TRAN_ID", 1L);
            data = modelService.save(masterRepo, data);
        }
        if (data.DTL_LIST != null) {
            data.DTL_LIST = modelService.saveDtls(dtlRepo, data, data.DTL_LIST);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(data.pickNo());
        }
        return data;

    }
   

 @Transactional
    public boolean delete(Long mstNo) {
        dtlRepo.delete(mstNo);
        masterRepo.deleteById(mstNo);
        //MST_TRAN_NO
        return true;
    }    
    
  
    public List<HR1092Dto> procGetEl(List<HR1092Dto> data) {
        for (int i=0; i<data.size(); i++){
            HR1092Dto hr1092Dto = data.get(i);
//       for (HR1092Dto hr1092Dto : data){
           try{
        
                Map result = dao.processGetEarnLEave(hr1092Dto);
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
//                 new java.sql.Date(sdf.parse(result.get("P_OP_DATE").toString()));
                
                hr1092Dto.OP_DATE = new java.sql.Date( sdf.parse(result.get("P_OP_DATE").toString()).getTime());
                hr1092Dto.OBAL_HOUR = ParserUtils.getDouble( result,"P_OBAL_HOUR");
                hr1092Dto.EARN_HOUR = ParserUtils.getDouble( result,"P_EARN_HOUR");
                hr1092Dto.ENJOYED = ParserUtils.getLong( result,"P_EARN_HOUR");
                hr1092Dto.CLOSING_FOR_NEXT = ParserUtils.getDouble( result,"P_CLOSING_FOR_NEXT");
                
                hr1092Dto.P_OP_DATE = result.get("P_OP_DATE").toString();
                hr1092Dto.P_OBAL_HOUR = result.get("P_OBAL_HOUR").toString();
                hr1092Dto.P_EARN_HOUR = result.get("P_EARN_HOUR").toString();
                hr1092Dto.P_ENJOYED = result.get("P_ENJOYED").toString();
                hr1092Dto.P_CLOSING_FOR_NEXT = result.get("P_CLOSING_FOR_NEXT").toString();
                data.set(i, hr1092Dto);
           } catch(Exception e) {
               
           }
           
       }
        
        return data;
    }
}

 
