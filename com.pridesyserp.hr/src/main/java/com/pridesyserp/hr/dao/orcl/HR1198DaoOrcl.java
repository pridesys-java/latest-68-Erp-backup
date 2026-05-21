
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1198Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class HR1198DaoOrcl implements HR1198Dao{
    
    @Autowired
    SpRepo spRepo;

    @Override
    public Map procCommitmentSubmit(Map<String, Object> data) {
        return spRepo.callProcedure(null, "PS_HR1198_COMMITMENT_SUBMIT", data);
    }

}
