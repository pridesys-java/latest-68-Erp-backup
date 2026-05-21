
package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.PfAdvancePayment;
import com.pridesyserp.hr.jpa.repo.PfAdvancePaymentRepo;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author rajuan
 */
@Service
public class PF1023Service {
    
    @Autowired
    ModelService modelService;

    @Autowired
    PfAdvancePaymentRepo masterRepo;
    
    @Autowired
    SpRepo spRepo;
    
    @Autowired
    AuthService auth;

    @Transactional
    public PfAdvancePayment saveAdvancePayment(PfAdvancePayment data) {
        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            if(data.ADV_PAYMENT_DATE.after(data.ADV_APPLY_DATE) || data.ADV_PAYMENT_DATE.equals(data.ADV_APPLY_DATE))
                data = modelService.save(masterRepo, data);
            else
                return null;
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            if(data.ADV_PAYMENT_DATE.after(data.ADV_APPLY_DATE) ||data.ADV_PAYMENT_DATE.equals(data.ADV_APPLY_DATE))
           {
             modelService.bindAccessInfoWithNoWhenInsert(data);
            
            Map<String,Object> params=new HashMap<>();
            params.put("G_COMPANY_NO",auth.getCompanyNo());
            params.put("G_USER_NO",auth.getUserNo());
            params.put("P_SUBMENU_ID","PF_1023");
            params.put("P_TAB_NAME","PF_ADVANCE_PAYMENT");
            params.put("P_COL_NAME","ADVANCE_PAYMENT_ID");
            params.put("P_PK_NO",data.EMP_NO);
            params.put("P_SYSDATE",null);
            params.put("P_PREFIX_CHAR",data.ADVANCE_PAYMENT_NO);
            params.put("P_KEY_VAL", data.PERIOD_NO);
            params.put("P_JOIN_DATE", null);
            params.put("P_EMP_TYPE", null);
            params.put("P_COMPANY_NO", data.COMPANY_NO);
            data.ADVANCE_PAYMENT_ID = spRepo.callFunctionString(null,"FG_COM_PKID", params);
            data = modelService.save(masterRepo, data);
           }
           else
                return null;
        }
        else if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            masterRepo.deleteById(data.ADVANCE_PAYMENT_NO);
            return data;
        }
        return data;

    }


}
