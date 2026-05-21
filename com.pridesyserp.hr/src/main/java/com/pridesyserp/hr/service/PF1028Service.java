package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.hr.jpa.entity.PfFinalPayment;
import com.pridesyserp.hr.jpa.repo.PfFinalPaymentRepo;
import java.util.HashMap;
import java.util.Map;
//#IMPORT_SECTION#

@Service
public class PF1028Service {

    @Autowired
    ModelService modelService;

    @Autowired
    PfFinalPaymentRepo pfFinalPaymentRepo;
    
    @Autowired
    SpRepo spRepo;
    
    @Autowired
    AuthService auth;

    @Transactional
    public PfFinalPayment pfFinalPayment(PfFinalPayment data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            if(data.FINAL_PAYMENT_DATE.after(data.FINAL_APPLY_DATE) || data.FINAL_PAYMENT_DATE.equals(data.FINAL_APPLY_DATE))
                data = modelService.save(pfFinalPaymentRepo, data);
            else
                return null;
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            if(data.FINAL_PAYMENT_DATE.after(data.FINAL_APPLY_DATE) || data.FINAL_PAYMENT_DATE.equals(data.FINAL_APPLY_DATE)){
            modelService.bindAccessInfoWithNoWhenInsert(data);
            Map<String,Object> params=new HashMap<>();
            params.put("G_COMPANY_NO",auth.getCompanyNo());
            params.put("G_USER_NO",auth.getUserNo());
            params.put("P_SUBMENU_ID","PF_1029");
            params.put("P_TAB_NAME","PF_FINAL_PAYMENT");
            params.put("P_COL_NAME","FINAL_PAYMENT_ID");
            params.put("P_PK_NO",data.EMP_NO);
            params.put("P_SYSDATE",null);
            params.put("P_PREFIX_CHAR",data.FINAL_PAYMENT_NO);
            params.put("P_KEY_VAL", data.PERIOD_NO);
            params.put("P_JOIN_DATE", null);
            params.put("P_EMP_TYPE", null);
            params.put("P_COMPANY_NO", data.COMPANY_NO);
            data.FINAL_PAYMENT_ID = spRepo.callFunctionString(null,"FG_COM_PKID", params);
            data = modelService.save(pfFinalPaymentRepo, data);
            }
            else
                return null;
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            pfFinalPaymentRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
