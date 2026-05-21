/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;

import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1216Dao;
import com.pridesyserp.hr.jpa.entity.HrPensionSalary;
import com.pridesyserp.hr.jpa.repo.HrPensionSalaryRepo;
import java.util.List;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HR1216Service {
    
            
    @Autowired
    ModelService modelService;

    @Autowired
    HrPensionSalaryRepo HrPensionSalaryRepo;
    
    @Autowired
    HR1216Dao dao;

    @Transactional
    public List<HrPensionSalary> save(List<HrPensionSalary> data) {
        return modelService.saveDtls(HrPensionSalaryRepo, data);
    }
    
    
    @Transactional
    public List<HrPensionSalary> delete(List<HrPensionSalary> data) {
//       for (HrPensionSalary hrPensionSalary : data){
           try{
                data.forEach(
                        e ->{
                         dao.deleteByData(e);
                        } );
           } catch(Exception e) {
               
           }
           
//       }
        return data;

    }
    
    
    
    
    
//    @Transactional
//    public boolean delete(List<HrPensionSalary> data) {
//        dao.deleteByData(data);
//        return true;
//    }
//    
}
