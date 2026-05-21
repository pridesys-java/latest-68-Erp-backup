package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.KeyDao;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.PfFinalSetPayDtl;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.hr.jpa.entity.PfFinalSetPayMst;
import com.pridesyserp.hr.jpa.repo.PfFinalSetPayMstRepo;
import com.pridesyserp.hr.jpa.repo.PfFinalSetPayDtlRepo;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
//#IMPORT_SECTION#

@Service
public class PF1030Service {

    @Autowired
    ModelService modelService;
    
    @Autowired
    SpRepo spRepo;
    
    @Autowired
    AuthService auth;
    
    @Autowired
    KeyDao keyDao;

    @Autowired
    PfFinalSetPayMstRepo pfFinalSetPayMstRepo;

    @Autowired
    PfFinalSetPayDtlRepo pfFinalSetPayDtlRepo;


    public PfFinalSetPayMst pfFinalSetPayMst(PfFinalSetPayMst data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(pfFinalSetPayMstRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            Map<String,Object> param = new HashMap<>();
            data.ADVICE_NO =String.valueOf( spRepo.callFunctionNumber("FG_PF1030_MAX_ADVICE_NO", param));
            
            modelService.bindAccessInfoWithNoWhenInsert(data);
            
            Map<String,Object> params=new HashMap<>();
            params.put("G_COMPANY_NO",auth.getCompanyNo());
            params.put("G_USER_NO",auth.getUserNo());
            params.put("P_SUBMENU_ID","PF_1030");
            params.put("P_TAB_NAME","PF_FINAL_SET_PAY_MST");
            params.put("P_COL_NAME","FINAL_SET_PAY_MST_ID");
            params.put("P_PK_NO",data.FINAL_SET_PAY_MST_NO);
     Date date = data.ADVICE_DATE;
     DateFormat dateFormat = new SimpleDateFormat("dd-MMMM-yyyy");  
     String strDate = dateFormat.format(date);  
            params.put("P_SYSDATE",strDate);
            params.put("P_PREFIX_CHAR",data.FINAL_SET_PAY_MST_NO);
            params.put("P_KEY_VAL", data.ADVICE_NO);
            params.put("P_JOIN_DATE", null);
            params.put("P_EMP_TYPE", null);
            params.put("P_COMPANY_NO", data.COMPANY_NO);
            data.FINAL_SET_PAY_MST_ID = spRepo.callFunctionString(null,"FG_COM_PKID", params);
            
            data = modelService.save(pfFinalSetPayMstRepo, data);

        }
  if (data.PfFinalSetPayDtl != null) {  // if error, add @Transient public List<ChildModel> DTL_LIST; in master model
     final String x = data.ADVICE_NO;
     Date date = data.ADVICE_DATE;
     DateFormat dateFormat = new SimpleDateFormat("dd-MMMM-yyyy");  
     String strDate = dateFormat.format(date);
     final String y = strDate;
       
     data.PfFinalSetPayDtl.forEach(eData ->{
        if (eData.SQL_STATE == Model.SQL_STATE_UPDATE) {
            eData = modelService.save(pfFinalSetPayDtlRepo, eData);
        }
        
        if (eData.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(eData);
            Map<String,Object> params=new HashMap<>();
            params.put("G_COMPANY_NO",auth.getCompanyNo());
            params.put("G_USER_NO",auth.getUserNo());
            params.put("P_SUBMENU_ID","PF_1030");
            params.put("P_TAB_NAME","PF_FINAL_SET_PAY_DTL");
            params.put("P_COL_NAME","FINAL_SET_PAY_DTL_ID");
            params.put("P_PK_NO",eData.FINAL_SET_PAY_MST_NO);
            params.put("P_SYSDATE",y);
            params.put("P_PREFIX_CHAR",eData.FINAL_SET_PAY_MST_NO);
            params.put("P_KEY_VAL", x);
            params.put("P_JOIN_DATE", null);
            params.put("P_EMP_TYPE", null);
            params.put("P_COMPANY_NO", eData.COMPANY_NO);
            eData.FINAL_SET_PAY_DTL_ID = spRepo.callFunctionString(null,"FG_COM_PKID", params);
            
         eData = modelService.save(pfFinalSetPayDtlRepo, eData);
        }
        
        if (eData.SQL_STATE == Model.SQL_STATE_DELETE) {
             pfFinalSetPayDtlRepo.deleteById(eData.pickNo());
        }}
    );

        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            pfFinalSetPayMstRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
