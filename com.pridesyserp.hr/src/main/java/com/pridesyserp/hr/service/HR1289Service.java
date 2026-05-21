/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.service;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.dao.HR1289Dao;
import com.pridesyserp.hr.dto.HR1289Dto;
import com.pridesyserp.hr.jpa.entity.HrIncrement;
import com.pridesyserp.hr.jpa.repo.HrIncrementRepo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.transaction.Transactional;
import org.modelmapper.internal.bytebuddy.implementation.bytecode.Throw;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class HR1289Service {
    
        
    @Autowired
    ModelService modelService;

    @Autowired
    HrIncrementRepo HrIncrementRepo;

    @Autowired
    HR1289Dao dao;
    
    @Transactional
    public List<HrIncrement> save(List<HrIncrement> data) {
        return modelService.saveDtls(HrIncrementRepo, data);
    }
    
    @Transactional
    public List<HrIncrement> delete(List<HrIncrement> data) {

           try{
                data.forEach(
                        e ->{
                         dao.deleteByData(e);
                        } );
           } catch(Exception e) {
               
           }

        return data;

    }
    
    @Transactional
    public Map<String,Object> createIncrementProcess(List<HR1289Dto> data)throws Exception {
       StringBuffer outValue = new StringBuffer("");
       StringBuffer outCode =new StringBuffer("001");
       StringBuffer outMsg = new StringBuffer("");
           try{
                data.forEach(
                        e ->{
                Map result = dao.createIncrementProcess(e);
                e.P_OUT_MSG = result.get("P_OUT_MSG").toString();
                e.P_OUT_CODE = result.get("P_OUT_CODE").toString();
                if(e.P_OUT_CODE.equals("000") ){
                    outValue.append( (outValue.toString().length()>1 ? outValue.toString()+", "+e.P_OUT_MSG:e.P_OUT_MSG));
                    outCode.replace(0, 2, "000");
                }
                if(e.P_OUT_CODE.equals("001")){
//                    try {
//                        throw message("process succesful");
//                    } catch (Exception ex) {
//                        Logger.getLogger(HR1289Service.class.getName()).log(Level.SEVERE, null, ex);
//                    }
                }
                else{
   
               outMsg.append(e.EMP_ID);
               outMsg.append(", ");

                }
                        } );
           } catch(Exception e) {    
           }

       StringBuffer outMsg1 = new StringBuffer("Process Incomplete for Employees with ID: ");
       outMsg1.append(outMsg);
       String outMsg2 = outMsg1.substring(0,outMsg1.length() - 2);
        Map<String,Object> result = new HashMap<>();
        result.put("DATA",data);
        result.put("P_OUT_CODE",outCode.toString());
//        if(outCode.toString().equalsIgnoreCase("000")){
//            result.put("P_OUT_MSG",outMsg2);
//        } else {
//            result.put("P_OUT_MSG","Processes completed successfully!");
//        }
        result.put("P_OUT_MSG",outCode.toString().equalsIgnoreCase("000") == true ? outMsg2 : "Processes completed successfully!");
        return result;

    }
    
    @Transactional
    public List<HR1289Dto> multiDeleteincrement(List<HR1289Dto> data) {

           try{
                data.forEach(
                        e ->{
                Map result = dao.multiDeleteincrement(e);
                e.P_OUT_MSG = result.get("P_OUT_MSG").toString();
                e.P_OUT_CODE = result.get("P_OUT_MSG").toString();
                        } );
           } catch(Exception e) {
               
           }

        return data;

    }
    
    @Transactional
    public List<HR1289Dto> Deleteincrement(List<HR1289Dto> data) {

           try{
                data.forEach(
                        e ->{
                Map result = dao.Deleteincrement(e);
                e.P_OUT_MSG = result.get("P_OUT_MSG").toString();
                e.P_OUT_CODE = result.get("P_OUT_MSG").toString();
                        } );
           } catch(Exception e) {
               
           }

        return data;

    }

    private Exception message(String Message) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
}
