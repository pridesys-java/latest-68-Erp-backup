package com.pridesyserp.hr.service;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.hr.jpa.entity.PfCollection;
import com.pridesyserp.hr.jpa.repo.PfCollectionRepo;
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
public class PF1022Service {

    @Autowired
    ModelService modelService;

    @Autowired
    PfCollectionRepo pfCollectionRepo;
    
    @Autowired
    SpRepo spRepo;
    
    @Autowired
    AuthService auth;

    @Transactional
    public PfCollection saveCollection(PfCollection data) {

        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            Map<String,Object> params=new HashMap<>();
            params.put("G_COMPANY_NO",auth.getCompanyNo());
            params.put("G_USER_NO",auth.getUserNo());
            params.put("P_SUBMENU_ID","PF_1022");
            params.put("P_TAB_NAME","PF_COLLECTION");
            params.put("P_COL_NAME","COLLECTION_ID");
            params.put("P_PK_NO",data.EMP_NO);
            params.put("P_SYSDATE",null);
            params.put("P_PREFIX_CHAR",data.COLLECTION_NO);
            params.put("P_KEY_VAL", data.PERIOD_NO);
            params.put("P_JOIN_DATE", null);
            params.put("P_EMP_TYPE", null);
            params.put("P_COMPANY_NO", data.COMPANY_NO);
            data.COLLECTION_ID = spRepo.callFunctionString(null,"FG_COM_PKID", params);
        } else if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            pfCollectionRepo.deleteById(data.COLLECTION_NO);
            return data;
        }
        data = modelService.save(pfCollectionRepo, data);
        return data;
    }

    @Transactional
    public PfCollection pfCollectionSingle(PfCollection data) {

        if (data.SQL_STATE == Model.SQL_STATE_UPDATE) {
            data = modelService.save(pfCollectionRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_INSERT) {
            modelService.bindAccessInfoWithNoWhenInsert(data);
            data = modelService.save(pfCollectionRepo, data);
        }
        if (data.SQL_STATE == Model.SQL_STATE_DELETE) {
            pfCollectionRepo.deleteById(data.pickNo());
        }
        return data;
    }

}
