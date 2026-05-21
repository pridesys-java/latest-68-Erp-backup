/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.service;

import com.pridesyserp.ac.model.SystemErr;
import java.util.Map;

/**
 *
 * @author LENOVO
 */
public interface AcCommonService {

    Map getCosCenterForAll(Long sPoint, Long lPoint);

    SystemErr saveErrorLog(SystemErr errorLog);
    
    boolean updateTest(String pageSize,String theme);
}
