package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1193Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class HR1193DaoOrcl implements HR1193Dao {

    @Autowired
    SpRepo spRepo;

    @Override
    public Map procApprove(Map<String, Object> data) {

        return spRepo.callProcedure(null, "PS_HR1193_APPROVE", data);
    }

    @Override
    public Map procSendToApproval(Map<String, Object> data) {

        return spRepo.callProcedure(null, "PS_HR1193_SEND_APPROVAL", data);
    }

}
