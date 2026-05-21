/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.dao.orcl.procedure;

import com.pridesyserp.ac.dao.AC1289Dao;
import com.pridesyserp.ac.model.EmpCostcenter;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.dao.KeyDao;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author LENOVO
 */
@Repository
public class AC1289DaoOrcl implements AC1289Dao {

    private final NamedParameterJdbcTemplate db;

    @Autowired
    private KeyDao keyDao;
    @Autowired
    private JdbcTemplate dbTemplate;

    @Autowired
    public AC1289DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;

    }

      @Override
    public EmpCostcenter saveAcEmpCostcenter(EmpCostcenter data) {

        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        params.put("EMP_COST_NO", data.EMP_COST_NO);
        params.put("COST_NO_PARENT", data.COST_NO_PARENT);
        params.put("EMP_NO", data.EMP_NO);
        params.put("COST_NAME", data.COST_NAME);
        params.put("DESCR", data.DESCR);
        params.put("INACTIVE_STAT", data.INACTIVE_STAT);
        params.put("OPER_NO", data.OPER_NO);
        params.put("PP_FLAG", data.PP_FLAG);

        params.put("RECURRING_FLAG", data.RECURRING_FLAG);
        params.put("PP_DATE", data.PP_DATE);
        params.put("COST_SALESCONTRACT_NO", data.COST_SALESCONTRACT_NO);
        params.put("ACC_NO", data.ACC_NO);

        params.put("COST_NO", data.COST_NO);
        params.put("EMP_ID", data.EMP_ID);
        params.put("EMP_NAME", data.EMP_NAME);
        params.put("JOBTITLE", data.JOBTITLE);

        params.put("BU_NAME", data.BU_NAME);
        params.put("COMPANY_NAME", data.COMPANY_NAME);
        params.put("COMPANY_NO", data.COMPANY_NO);
        params.put("ACC_NAME", data.ACC_NAME);        
        
        params.put("COST_NAME", data.COST_NAME);
        

        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_CREATOR", data.SS_CREATOR);
        params.put("SS_OG_NO", data.SS_OG_NO);
        params.put("SS_MODIFIER", data.SS_MODIFIER);
        params.put("COMPANY_NO", data.COMPANY_NO);

        if (data.SQL_STATE == KEY.SQL_INSERT) {

            Map<String, Object> params1 = new HashMap<>();
            data.EMP_COST_NO = db.queryForObject(" SELECT S_AC_EMP_COSTCENTER.NEXTVAL  FROM DUAL ", params1, Long.class);

            params.put("EMP_COST_NO", data.EMP_COST_NO);
            sql.append("    INSERT INTO AC_EMP_COSTCENTER (");
            sql.append("    EMP_COST_NO,");
            sql.append("    COST_NO_PARENT,");
            sql.append("    EMP_NO,");
            sql.append("    COST_NAME,");
            sql.append("    DESCR,");
            sql.append("    INACTIVE_STAT,");
            sql.append("    OPER_NO,");
            sql.append("    PP_FLAG,");
            sql.append("    RECURRING_FLAG,");
            sql.append("    PP_DATE,");
            sql.append("    COST_SALESCONTRACT_NO,");
            sql.append("    ACC_NO,");
            sql.append("    COST_NO,");            
            sql.append("    COMPANY_NO,");            
            sql.append("    SS_CREATOR,");
            sql.append("    SS_CREATED_ON,");
            sql.append("    SS_OG_NO )");
            sql.append("    VALUES ( :EMP_COST_NO,");
            sql.append("    :COST_NO_PARENT,");
            sql.append("    :EMP_NO,");
            sql.append("    :COST_NAME,");
            sql.append("    :DESCR,");
            sql.append("    :INACTIVE_STAT,");
            sql.append("    :OPER_NO,");
            sql.append("    :PP_FLAG,");
            sql.append("    :RECURRING_FLAG,");
            sql.append("    :PP_DATE,");
            sql.append("    :COST_SALESCONTRACT_NO,");
            sql.append("    :ACC_NO,");
            sql.append("    :COST_NO,");  
             sql.append("    :COMPANY_NO,");       
            sql.append("    :SS_CREATOR,");
            sql.append("   TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),");
            sql.append("    :SS_OG_NO )");

            db.update(sql.toString(), params);
            data.SQL_STATE = KEY.SQL_UPDATE;
        } else if (data.SQL_STATE == KEY.SQL_UPDATE) {

            sql.append("    UPDATE AC_EMP_COSTCENTER SET ");
            sql.append("    COST_NO_PARENT = :COST_NO_PARENT,");
            sql.append("    EMP_NO = :EMP_NO,");
            sql.append("    COST_NAME = :COST_NAME,");
            sql.append("    DESCR = :DESCR,");
            sql.append("    INACTIVE_STAT = :INACTIVE_STAT,");
            sql.append("    OPER_NO = :OPER_NO,");
            sql.append("    PP_FLAG = :PP_FLAG,");
            sql.append("    RECURRING_FLAG = :RECURRING_FLAG,");
            sql.append("    PP_DATE = :PP_DATE,");
            sql.append("    COST_SALESCONTRACT_NO = :COST_SALESCONTRACT_NO,");
            sql.append("    ACC_NO = :ACC_NO,");
            sql.append("    COST_NO = :COST_NO,");          

            sql.append("    SS_MODIFIER = :SS_MODIFIER,");
            sql.append("  SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS')");
            // sql.append("    SS_CREATED_ON = :SS_CREATED_ON,");
            //sql.append("    SS_OG_NO = :SS_OG_NO");
            sql.append("    WHERE EMP_COST_NO = :EMP_COST_NO");
            db.update(sql.toString(), params);

        } else if (data.SQL_STATE == KEY.SQL_DELETE) {

            sql.append(" DELETE FROM AC_EMP_COSTCENTER WHERE EMP_COST_NO = :EMP_COST_NO");
            db.update(sql.toString(), params);
        }
        return data;
    }

}
