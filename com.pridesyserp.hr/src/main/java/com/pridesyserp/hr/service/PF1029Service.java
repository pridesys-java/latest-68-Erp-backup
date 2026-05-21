package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import org.springframework.beans.factory.annotation.Autowired;
import javax.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.pridesyserp.hr.jpa.entity.PfFinalSettlement;
import com.pridesyserp.hr.jpa.repo.PfFinalSettlementRepo;
import java.util.HashMap;
import java.util.Map;
//#IMPORT_SECTION#

@Service
public class PF1029Service {

    @Autowired
    ModelService modelService;

    @Autowired
    PfFinalSettlementRepo pfFinalSettlementRepo;

    @Autowired
    SpRepo spRepo;
    
    @Autowired
    AuthService auth;
    
    @Transactional
    public PfFinalSettlement pfFinalSettlement(PfFinalSettlement data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
           if(data.FINAL_PAYMENT_DATE.after(data.FINAL_SETTLEMENT_DATE) || data.FINAL_PAYMENT_DATE.equals(data.FINAL_SETTLEMENT_DATE)) 
                data = modelService.save(pfFinalSettlementRepo, data);
            else
                return null;
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
           if(data.FINAL_PAYMENT_DATE.after(data.FINAL_SETTLEMENT_DATE) || data.FINAL_PAYMENT_DATE.equals(data.FINAL_SETTLEMENT_DATE)){
            modelService.bindAccessInfoWithNoWhenInsert(data);
            Map<String,Object> params=new HashMap<>();
            params.put("G_COMPANY_NO",auth.getCompanyNo());
            params.put("G_USER_NO",auth.getUserNo());
            params.put("P_SUBMENU_ID","PF_1029");
            params.put("P_TAB_NAME","PF_FINAL_SETTLEMENT");
            params.put("P_COL_NAME","SETTLEMENT_ID");
            params.put("P_PK_NO",data.EMP_NO);
            params.put("P_SYSDATE",null);
            params.put("P_PREFIX_CHAR",data.SETTLEMENT_NO);
            params.put("P_KEY_VAL", data.PERIOD_NO);
            params.put("P_JOIN_DATE", null);
            params.put("P_EMP_TYPE", null);
            params.put("P_COMPANY_NO", data.COMPANY_NO);
            data.SETTLEMENT_ID = spRepo.callFunctionString(null,"FG_COM_PKID", params);

            data = modelService.save(pfFinalSettlementRepo, data);
           }
            else
             return null;
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            pfFinalSettlementRepo.deleteById(data.pickNo());
        }
        return data;
    }

    //#API_SECTION#
}
