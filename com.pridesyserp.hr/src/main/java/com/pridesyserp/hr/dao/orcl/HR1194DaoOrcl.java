
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1194Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class HR1194DaoOrcl implements HR1194Dao{

    @Autowired
    SpRepo spRepo;
    
    @Override
    public Map procLoanStatusUpdate(Map<String, Object> param) {
        return spRepo.callProcedure(null, "PS_HR1194_LOAN_STATUS_UPDATE", param);
    }

}
