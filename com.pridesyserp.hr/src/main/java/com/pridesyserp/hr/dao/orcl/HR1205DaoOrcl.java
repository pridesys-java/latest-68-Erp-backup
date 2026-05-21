package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.hr.dao.HR1205Dao;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class HR1205DaoOrcl implements HR1205Dao {

    @Autowired
    SpRepo spRepo;
    
    private final NamedParameterJdbcTemplate db;

    public HR1205DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procLoanStatusUpdate(Map<String, Object> params) {

        Map result = spRepo.callProcedure("PS_HR1205_LOAN_STATUS_UPDATE", params);

        return result;
    }

}
