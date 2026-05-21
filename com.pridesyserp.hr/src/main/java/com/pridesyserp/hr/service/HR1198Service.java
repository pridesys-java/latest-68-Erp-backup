
package com.pridesyserp.hr.service;

import com.pridesyserp.hr.dao.HR1198Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author rajuan
 */
@Service
public class HR1198Service {
    
    @Autowired
    HR1198Dao dao;

    public Map procCommitmentSubmit(Map<String, Object> data) {
        return dao.procCommitmentSubmit(data);
    }

}
