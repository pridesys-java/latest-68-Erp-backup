
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1276Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class HR1276DaoOrcl implements HR1276Dao{
    
    @Autowired
    SpRepo spRepo;

    @Override
    public Map procPassReject(Map<String, Object> params) {
        return spRepo.callProcedure(null, "PS_HR1276_PASS_REJECT", params);
    }

    @Override
    public Map procAppinterviewUpload(Map<String, Object> params) {
        return spRepo.callProcedure(null, "PS_HR1276_APPINTERVIEW_UPD", params);
    }

}
