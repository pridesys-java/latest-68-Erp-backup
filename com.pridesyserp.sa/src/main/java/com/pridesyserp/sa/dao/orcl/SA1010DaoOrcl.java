
package com.pridesyserp.sa.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sa.dao.SA1010Dao;
import com.pridesyserp.sa.jpa.entity.SaLookup;
import com.pridesyserp.sa.jpa.entity.SaLookupdtl;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SA1010DaoOrcl implements SA1010Dao {
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SA1010DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    @Override
    public boolean deleteByData(SaLookup data){
        Map<String,Object> params = new HashMap<>();
        params.put("LOOKUP_NO", data.LOOKUP_NO);
        params.put("COMPANY_NO", data.COMPANY_NO);
        String sqldtl = "DELETE FROM SA_LOOKUP WHERE LOOKUP_NO=:LOOKUP_NO and COMPANY_NO=:COMPANY_NO";
        try {
        db.update(sqldtl, params);
        } catch (Exception e){
            return false;
        }
        return true;
    };

    @Override
    public boolean deleteByDtlData(SaLookupdtl data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("LOOKUPDTL_NO",data.LOOKUPDTL_NO);
        String sqldtl = " DELETE FROM SA_LOOKUPDTL WHERE LOOKUPDTL_NO = :LOOKUPDTL_NO";
       
        db.update(sqldtl, params);
        return true;
    };

    
    @Override
    public boolean saveSaLookupdtl(SaLookupdtl data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("NLS_NAME_UNI",data.NLS_NAME_UNI);
        params.put("NLS_NAME",data.NLS_NAME);
        params.put("DTL_NAME",data.DTL_NAME);
        params.put("ACTIVE_STAT",data.ACTIVE_STAT);
        params.put("LOOKUPDTL_NO",data.LOOKUPDTL_NO);
        params.put("SS_CREATOR",auth.getUserNo());
        params.put("COMPANY_NO",auth.getCompanyNo());
        params.put("LOOKUP_NO",data.LOOKUP_NO);
        String sqldtl = " INSERT INTO SA_LOOKUPDTL (LOOKUP_NO, COMPANY_NO, LOOKUPDTL_NO, SS_CREATOR,SS_CREATED_ON, ACTIVE_STAT, DTL_NAME, NLS_NAME, NLS_NAME_UNI)"
                + " VALUES (:LOOKUP_NO, :COMPANY_NO, :LOOKUPDTL_NO, :SS_CREATOR,TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), :ACTIVE_STAT, :DTL_NAME, :NLS_NAME, :NLS_NAME_UNI) ";
       
        db.update(sqldtl, params);
        return true;
    };
    
    @Override
    public boolean updateSaLookupdtl(SaLookupdtl data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("NLS_NAME_UNI",data.NLS_NAME_UNI);
        params.put("NLS_NAME",data.NLS_NAME);
        params.put("DTL_NAME",data.DTL_NAME);
        params.put("ACTIVE_STAT",data.ACTIVE_STAT);
        params.put("LOOKUPDTL_NO",data.LOOKUPDTL_NO);
        params.put("SS_MODIFIER",auth.getUserNo());
        params.put("LOOKUP_NO",data.LOOKUP_NO);
        String sqldtl = " UPDATE SA_LOOKUPDTL SET  "
                + "         NLS_NAME_UNI=:NLS_NAME_UNI, "
                + "         NLS_NAME=:NLS_NAME, "
                + "         DTL_NAME=:DTL_NAME, "
                + "         ACTIVE_STAT=:ACTIVE_STAT, "
                + "         LOOKUPDTL_NO=:LOOKUPDTL_NO, "
                + "         SS_MODIFIER=:SS_MODIFIER, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS') "
                + "       WHERE LOOKUPDTL_NO=:LOOKUPDTL_NO ";
            db.update(sqldtl, params);
        return true;
    };
 
    
}
