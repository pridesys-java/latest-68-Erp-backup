
package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HR1279Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class HR1279DaoOrcl implements HR1279Dao{
    
    @Autowired
    SpRepo spRepo;

    @Override
    public String procGenerateRole(Map<String, Object> params) {
        
        Map<String, Object> res = spRepo.callProcedure(null, "PS_HR1279_ROLLGEN", params);
        return ParserUtils.getString(res, "P_OUT_MSG").equalsIgnoreCase("null") ? "ok" : ParserUtils.getString(res, "P_OUT_MSG");
    }

}
