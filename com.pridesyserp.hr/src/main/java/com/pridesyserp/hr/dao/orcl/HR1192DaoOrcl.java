
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1192Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class HR1192DaoOrcl implements HR1192Dao{
    
    @Autowired
    SpRepo spRepo;

    @Override
    public Map procLoanStatusUpdate(Map<String, Object> data) {
        return spRepo.callProcedure(null, "PS_HR1192_LOAN_STATUS_UPDATE", data);
    }

}
