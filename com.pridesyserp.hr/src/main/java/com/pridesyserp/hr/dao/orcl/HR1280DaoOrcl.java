
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1280Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Asif Ahmed on 18-Jul-2022
 */
@Repository
public class HR1280DaoOrcl implements HR1280Dao{
    
    @Autowired
    SpRepo spRepo;

    @Override
    public Map procAppinterviewUpload(Map<String, Object> params) {
        return spRepo.callProcedure(null, "PS_HR1280_APPINTERVIEW_UPD", params);
    }

}
