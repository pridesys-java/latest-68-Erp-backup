
package com.pridesyserp.sa.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sa.dao.SA1002Dao;
import com.pridesyserp.sa.jpa.entity.SaBmCalendar;
import com.pridesyserp.sa.jpa.entity.SaBmPeriod;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SA1002DaoOrcl implements SA1002Dao {
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SA1002DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public boolean deleteByData(SaBmPeriod data){
        try {
            boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);
            
            Map<String,Object> params = new HashMap<>();
            params.put("PERIOD_NO", data.PERIOD_NO);
            String sqldtl = "DELETE FROM BM_CALENDAR WHERE PERIOD_NO=:PERIOD_NO";
                try{
            db.update(sqldtl, params);
            } catch (Exception e){
                return false;
            }
            String sqldtl1 = "DELETE FROM BM_PERIOD WHERE PERIOD_NO=:PERIOD_NO";
            try {
                db.update(sqldtl1, params);
            } catch (Exception e){
                return false;
            }
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
            return true;
        }
        catch (SQLException ex){
            Logger.getLogger(SA1002DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }
    }   

    
    
    @Override
    public boolean deleteByCalData(SaBmCalendar data){
        try {
              boolean x = db.getJdbcTemplate().getDataSource().getConnection().getAutoCommit();

              db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(false);

            Map<String,Object> params = new HashMap<>();
            params.put("CAL_NO",data.CAL_NO);
            String sqldtl = " DELETE FROM BM_CALENDAR WHERE CAL_NO = :CAL_NO";
            
            try {
            db.update(sqldtl, params);
            } catch (Exception e){
                return false;
            }
            db.getJdbcTemplate().getDataSource().getConnection().setAutoCommit(x);
             return true;
        } catch (SQLException ex) {
            Logger.getLogger(SA1002DaoOrcl.class.getName()).log(Level.SEVERE, null, ex);
            return false;
        }

    };

    
    @Override
    public boolean saveBmCalendar(SaBmCalendar data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("DD_STATUS_ALTERNET",data.DD_STATUS_ALTERNET);
        params.put("WEEK_STRARTDAY_FLAG",data.WEEK_STRARTDAY_FLAG);
        params.put("DD_STATUS",data.DD_STATUS);
        params.put("CAL_DT",data.CAL_DT);
        params.put("CAL_NO",data.CAL_NO);
        params.put("SS_CREATOR",auth.getUserNo());
        params.put("COMPANY_NO",auth.getCompanyNo());
        params.put("PERIOD_NO",data.PERIOD_NO);
        String sqldtl = " INSERT INTO BM_CALENDAR (PERIOD_NO, COMPANY_NO, CAL_NO, SS_CREATOR,SS_CREATED_ON, CAL_DT, DD_STATUS, WEEK_STRARTDAY_FLAG, DD_STATUS_ALTERNET)"
                + " VALUES (:PERIOD_NO, :COMPANY_NO, :CAL_NO, :SS_CREATOR,TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), :TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), :DD_STATUS, :WEEK_STRARTDAY_FLAG, :DD_STATUS_ALTERNET) ";
        db.update(sqldtl, params);
        return true;
    };
    
    @Override
    public boolean updateBmCalendar(SaBmCalendar data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("YYYYMM",data.YYYYMM);
        params.put("DD_STATUS_ALTERNET",data.DD_STATUS_ALTERNET);
        params.put("WEEK_STRARTDAY_FLAG",data.WEEK_STRARTDAY_FLAG);
        params.put("DD_STATUS",data.DD_STATUS);
        params.put("AFFECTED_DATE",data.AFFECTED_DATE);
        params.put("CLOSURE_REASON",data.CLOSURE_REASON);
        params.put("CAL_NO",data.CAL_NO);
        params.put("SS_MODIFIER",auth.getUserNo());
        params.put("EVENT",data.EVENT);
        String sqldtl = " UPDATE BM_CALENDAR SET  "
                + "         YYYYMM=:YYYYMM, "
                + "         DD_STATUS_ALTERNET=:DD_STATUS_ALTERNET, "
                + "         WEEK_STRARTDAY_FLAG=:WEEK_STRARTDAY_FLAG, "
                + "         DD_STATUS=:DD_STATUS, "
                 + "         AFFECTED_DATE=:AFFECTED_DATE, "
                + "         CLOSURE_REASON=:CLOSURE_REASON, "
                + "         EVENT=:EVENT, "
                + "         SS_MODIFIER=:SS_MODIFIER, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS') "
                + "       WHERE CAL_NO=:CAL_NO ";
            db.update(sqldtl, params);
        return true;
    };
 
    
    
    
    
}
