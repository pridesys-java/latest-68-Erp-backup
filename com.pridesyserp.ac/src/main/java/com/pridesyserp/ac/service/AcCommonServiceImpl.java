/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.dao.ACCommonDao;
import com.pridesyserp.ac.model.SystemErr;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.service.AuthService;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author LENOVO
 */

@Service
public class AcCommonServiceImpl implements AcCommonService {
     private AuthService authService;
    private ACCommonDao dao;
    @Autowired
    AuthService auth;

    @Autowired
    public AcCommonServiceImpl(AuthService _authService, ACCommonDao _dao) {
        this.authService = _authService;
        this.dao = _dao;
    }
    
    
    public Map getCosCenterForAll(Long sPoint, Long lPoint) {
       Map<String, Object> cca = dao.getCountCca();
       cca.put("totalCount",dao.getCosCenterForAll(sPoint, lPoint)); 
        // ParserUtils.
        return cca;
    }
    
     @Transactional
    public SystemErr saveErrorLog(SystemErr errorLog) {
         errorLog.SS_CREATOR = authService.getUserNo();
         errorLog.SS_OG_NO = authService.getCompanyNo();
         errorLog.SS_MODIFIER = authService.getUserNo();
         errorLog.COMPANY_NO = authService.getCompanyNo();
         errorLog.LOGIN_USER_NO = authService.getUserNo();
         errorLog.LOGIN_COMPANY_NO = authService.getCompanyNo();
         errorLog.SS_CREATED_ON = "SYSDATE";
         errorLog.SS_MODIFIED_ON = "SYSDATE";
        if (errorLog.SQL_STATE != KEY.SQL_DELETE) {
            errorLog = dao.saveErrorLog(errorLog);
        }

        return errorLog;
    }
    
    
  @Transactional
    public boolean updateTest(String pageSize,String theme) {

      //  dao.updateSauser(pageSize,theme);
        
        return true;
        //GENGATEPASS_NO

    }

}