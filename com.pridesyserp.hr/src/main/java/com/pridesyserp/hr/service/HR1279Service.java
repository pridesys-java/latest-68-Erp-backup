
package com.pridesyserp.hr.service;

import com.pridesyserp.hr.dao.HR1279Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author rajuan
 */
@Service
public class HR1279Service {
    
    @Autowired
    HR1279Dao dao;

    public String procGenerateRole(Map<String, Object> params) {
        return dao.procGenerateRole(params);
    }

}
