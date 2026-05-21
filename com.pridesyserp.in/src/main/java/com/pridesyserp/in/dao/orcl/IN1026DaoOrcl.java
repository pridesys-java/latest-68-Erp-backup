package com.pridesyserp.in.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.in.dao.IN1026Dao;
import com.pridesyserp.in.jpa.entity.InTrn;
import com.pridesyserp.in.jpa.entity.InTrndtl;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class IN1026DaoOrcl implements IN1026Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Autowired
    public IN1026DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map procDataDelete(InTrndtl dtlTrn) {

        Map<String, Object> param = new HashMap();

        param.put("P_TRN_NO", dtlTrn.TRN_NO);
        param.put("P_ITEM_NO", dtlTrn.ITEM_NO);
        param.put("P_CURR_BU", dtlTrn.CURR_BU);
        param.put("P_QTY", dtlTrn.QTY);
        param.put("P_TRN_DATE", dtlTrn.TRN_DATE);
        param.put("P_FLAG", dtlTrn.FLAG);
        param.put("P_IR_FLAG", "I");

        Map result = spRepo.callProcedure(null, "PG_IN_COMM_DATA_DELETE", param);

        return result;
    }

        
    @Override
    public InTrndtl prSourceStockQtyChk(InTrndtl master) {

        Map<String, Object> param = new HashMap();
        
        param.put("P_PP_FLAG", master.PP_FLAG);
        param.put("P_SRL_FLAG", master.SRL_FLAG);
        param.put("P_ITEM_NO", master.ITEM_NO);
        param.put("P_CURR_BU", master.CURR_BU);
        param.put("P_COST_NO", master.COST_NO);
        param.put("P_BATCH", master.BATCH);
      
        param.put("P_TRN_DATE", master.TRN_DATE);
        param.put("P_TRN_NO", master.TRN_NO);
        param.put("P_SOURCE_NO", master.SOURCE_NO);
        param.put("P_SOURCE_REQUIRED", master.SOURCE_REQUIRED);

        Map result = spRepo.callProcedure(null, "PG_IN_COMM_SOURCE_STOCK_QTY", param);
        
        master.STOCK_LIMIT = ParserUtils.getDouble(result, "P_STOCK_QTY");
        master.STOCK_LIMIT_COLOR  = ParserUtils.getString(result, "P_COLOR");
        
        return master;
    }

}
