/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1217Dao;
import com.pridesyserp.hr.dto.HR1217Dto;
import com.pridesyserp.hr.jpa.entity.HrPensionSalary;
import com.pridesyserp.hr.jpa.repo.HrPensionSalaryRepo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HR1217Service {
    
    @Autowired
    ModelService modelService;

    @Autowired
    HrPensionSalaryRepo masterRepo;
    
    @Autowired
    HR1217Dao dao;

    @Transactional
    public List<HrPensionSalary> save(List<HrPensionSalary> data) {
        return modelService.saveDtls(masterRepo, data);
    }
    
    @Transactional
    public Map<String,Object> pensionSalary(List<HR1217Dto> data) {
       StringBuffer outValue = new StringBuffer("");
       StringBuffer outCode =new StringBuffer("001");
      
           try{
                data.forEach(
                        e ->{
                Map result = dao.pensionSalary(e);
                e.P_OUT_MSG = result.get("P_OUT_MSG").toString();
                e.P_OUT_CODE = result.get("P_OUT_CODE").toString();
                if(e.P_OUT_CODE.equals("000") ){
                    outValue.append( (outValue.toString().length()>1 ? outValue.toString()+", "+e.P_OUT_MSG:e.P_OUT_MSG));
                    outCode.replace(0, 2, "000");
                }
                        } );
           } catch(Exception e) {
               
           }
           
        Map<String,Object> result = new HashMap<>();
        result.put("DATA",data);
        result.put("P_OUT_CODE",outCode.toString());
        result.put("P_OUT_MSG",outValue.toString());
        return result;

    }
    
     @Transactional
     public boolean delete(Long id) {
           masterRepo.deleteById(id);
           return true;
    }
    
}
