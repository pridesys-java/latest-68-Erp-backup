
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1278Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class HR1278DaoOrcl implements HR1278Dao{

    @Autowired
    SpRepo spRepo;

    @Override
    public Map procVerifyReject(Map<String, Object> params) {
        return spRepo.callProcedure(null, "PS_HR1278_VERIFY_REJECT", params);
    }
}
