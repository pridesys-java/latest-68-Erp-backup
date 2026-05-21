package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1190Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class HR1190DaoOrcl implements HR1190Dao {
    
    @Autowired
    SpRepo spRepo;

    @Override
    public Map procHodAccept(Map<String, Object> data) {

        return spRepo.callProcedure(null, "PS_HR1190_DOC_VERIFY_ADD", data);
    }

    @Override
    public Map procHodReject(Map<String, Object> data) {

        return spRepo.callProcedure(null, "PS_HR1190_DOC_VERIFY_REJECT", data);
    }
}
