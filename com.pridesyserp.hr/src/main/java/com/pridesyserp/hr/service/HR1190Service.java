
package com.pridesyserp.hr.service;

import com.pridesyserp.hr.dao.HR1190Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author rajuan
 */
@Service
public class HR1190Service {
    
    @Autowired
    HR1190Dao dao;

    @Transactional
    public Map procHodAccept(Map<String, Object> data) {
        
        return dao.procHodAccept(data);
    }

    @Transactional
    public Map procHodReject(Map<String, Object> data) {
        return dao.procHodReject(data);
    }

    }
