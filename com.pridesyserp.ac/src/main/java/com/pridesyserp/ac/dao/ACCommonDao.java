/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.dao;

import com.pridesyserp.ac.model.SystemErr;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pridesys
 */
@Repository
public interface ACCommonDao extends BaseDao {

    List getVouchers(Map<String, Object> params);

    List getNatures1(Long sNo);

    List getCountPayToAccount(Long chkNo);

    List getCosCenterForAll(Long stNo, Long limtNo);

    Map getCountCca();

    SystemErr saveErrorLog(SystemErr errorLog);

    Map userPageSizeg(String pageSize);
    
   
    Map userTheme( String theme);
    
    Map saveSession(String osUsername,String osName,String osTimeZone,String osRegion
    ,String ipAddrOwn,String ipAddrcurr,String logonPcName,String appOsName,Long deviceNo);
}
