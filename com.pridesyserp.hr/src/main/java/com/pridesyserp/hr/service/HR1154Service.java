/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.service;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.HrBillPol;
import com.pridesyserp.hr.jpa.entity.HrElementPolDtl;
import com.pridesyserp.hr.jpa.entity.HrElementPolMst;
import com.pridesyserp.hr.jpa.repo.HrBillPolRepo;
import com.pridesyserp.hr.jpa.repo.HrElementPolDtlRepo;
import com.pridesyserp.hr.jpa.repo.HrElementPolMstRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */
@Service
public class HR1154Service {
@Autowired
    AuthService auth;
    @Autowired
    HrElementPolMstRepo masterRepo;

    @Autowired
    HrElementPolDtlRepo dtlRepo;
    
     @Autowired
    HrBillPolRepo billDtlRepo;

    @Autowired
    ModelService modelService;

  
     //1
    @Transactional
    public HrElementPolMst saveBillPol(HrElementPolMst master) {

        modelService.bindAccessInfoWithNoWhenInsert(master);

        if (master.SQL_STATE == Model.SQL_STATE_INSERT) {
            master.ELEMENT_POL_MST_ID = master.ELEMENT_POL_MST_NO.toString();
             master.LOOKUPDTL_NO =10970001L;
            
        }
        master = modelService.save(masterRepo, master);       
        
        if (master.DTL_LIST != null) {    

            for (HrElementPolDtl dtl : master.DTL_LIST) {               
               
                modelService.bindAccessInfoWithNoWhenInsert(dtl);
                  dtl.ELEMENT_POL_MST_NO=master.ELEMENT_POL_MST_NO;
                  if (dtl.SQL_STATE == Model.SQL_STATE_DELETE) {
                      billDtlRepo.delete(dtl.ELEMENT_POL_DTL_NO);
                      dtlRepo.deleteById(dtl.pickNo());
                           } else {
                       //        modelService.saveDtls(dtlRepo, dtl, master.DTL_LIST);
                      
                       dtl = modelService.save(dtlRepo, dtl);       
                           }
                        
                  
                  if (master.BILL_DTL_LIST != null) 
                   {

                    for (HrBillPol dtlPol : master.BILL_DTL_LIST) {
                        modelService.bindAccessInfoWithNoWhenInsert(dtlPol);
                        if (dtlPol.SQL_STATE == Model.SQL_STATE_INSERT) {
                            dtlPol.BILL_POL_ID = dtlPol.BILL_POL_NO.toString();
                        }

                        dtlPol.ELEMENT_POL_DTL_NO = dtl.ELEMENT_POL_DTL_NO;
                        if (dtlPol.SQL_STATE == Model.SQL_STATE_DELETE) {
                            billDtlRepo.deleteById(dtlPol.pickNo());
                        } else {
                       //        modelService.saveDtls(billDtlRepo, dtlPol, master.BILL_DTL_LIST);

                            dtlPol = modelService.save(billDtlRepo, dtlPol);
                        }

                    }

                }
            
            }
                  
        }
          return master;
                  
   
      
    }

    @Transactional
    public boolean delete(Long mstPolNo) {       
        
        billDtlRepo.deleteByMasterPk(mstPolNo);
        dtlRepo.delete(mstPolNo);
        masterRepo.deleteById(mstPolNo);
        //BILL_POL_NO
        return true;
    }

}
