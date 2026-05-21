
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GR1196Dao;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author masum
 */
@Repository
public class GR1196DaoOrcl implements GR1196Dao {

    private static Logger logger = LoggerFactory.getLogger(GR1196DaoOrcl.class);
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Autowired
    public GR1196DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public List<Map<String, Object>> getCompanies(Map<String, Object> params) {


        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            // append SQL query hduere  
            
            sql.append("SELECT COMPANY_NAME, COMPANY_NO CAPACITY_COMPANY_NO");
            sql.append("  FROM GR_COMPANY_V");

            Map<String, Object> param = new HashMap<>();

            return db.queryForList(sql.toString(), param);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public List<Map<String, Object>> getAccountHolders(Map<String, Object> params) {
        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {
            sql.append(" SELECT ACC_HOLDER_NAME ACC_HODER_NAME, JOBTITLE, ACC_HOLDER_NO");
            sql.append("   FROM GR_ACC_HOLDER_V");

            Map<String, Object> param = new HashMap<>();

            return db.queryForList(sql.toString(), param);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public Map<String, Object> copyCapacityMonth(Map<String, Object> params) {
        
        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        Map<String,Object> outParams = new HashMap<>();
        
        try {
            sql = "{call PG_GR_CAPACITYPLAN_COPY(:P_ERROR_FLAG ,:P_ERROR_MESSAGE ,:P_USER_NO ,:P_COMPANY_NO ,:P_MONTH_FROM ,:P_MONTH_TO ,:G_COMPANY_NO ,:G_USER_NO )}";
            outParams=spRepo.callProcedure(null, "PG_GR_CAPACITYPLAN_COPY", params,true);
//            db.update(sql, params);
            return outParams;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public List<Map<String, Object>> capacitiesByMonth(Map<String, Object> params) {


        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            // append SQL query hduere  
            
            sql.append(" SELECT CM.CAPACITYPLAN_NO, CM.CAPACITY_COMPANY_NO,");
            sql.append(" NVL (CM.MANPOWER, 0) MANPOWER, NVL (CM.WORK_HOUR, 0) WORK_HOUR,");
            sql.append(" NVL (CM.WORKING_DAY, 0) WORKING_DAY, NVL (EFFICIENCY, 0) EFFICIENCY,");
            sql.append(" NVL (CM.CAPACITY_MINUTE, 0) CAPACITY_MINUTE, NVL (CM.SAM, 0) SAM,");
            sql.append(" NVL(BOOK_MINUTE,0) BOOK_MINUTE,");
            sql.append(" NVL(AVAILABLE_MINUTE,0) AVAILABLE_MINUTE,");
            sql.append(" CASE");
            sql.append(" WHEN NVL (CM.SAM, 0) = 0");
            sql.append(" THEN 0");
            sql.append(" ELSE ROUND (CM.CAPACITY_MINUTE / CM.SAM)");
            sql.append(" END TARGET_PCS,");
            sql.append(" TO_CHAR (CM.CAPACITY_MONTH, 'MON-YYYY') CAPACITY_MONTH");
            sql.append(" FROM GR_CAPACITYPLAN_V CM");
            sql.append(" WHERE TO_CHAR (CAPACITY_MONTH, 'MON-YYYY') = UPPER(:CAPACITY_MONTH)");

            Map<String, Object> param = new HashMap<>();

            return db.queryForList(sql.toString(), param);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public List<Map<String, Object>> getCapacity(Map<String, Object> params) {


        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append( "{call ?:=K_GR_CAPACITYPLAN.FG_CAPACITYPLAN_LIST(:P_CAPACITYPLAN_NO,:G_COMPANY_NO,:G_USER_NO)}");
            
//            List<Map<String, Object>> result = spRepo.callFunctionForList(K_GR_CAPACITYPLAN, FG_CAPACITYPLAN_LIST, params);

            return spRepo.callFunctionForList("K_GR_CAPACITYPLAN", "FG_CAPACITYPLAN_LIST", params);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public Map<String,Object> addCapacityMonth(Map<String, Object> params) {
        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        try {
            sql = "{call K_GR_CAPACITYPLAN.PS_CAPACITYPLAN_INSERT_API(P_CAPACITY_MONTH,:P_CAPACITY_COMPANY_NO,:P_SAM,:P_MANPOWER,:P_WORK_HOUR,:P_WORKING_DAY,:P_EFFICIENCY,:P_CAPACITY_MINUTE,:G_COMPANY_NO,:G_USER_NO)} ";
            Map<String,Object> outParams = spRepo.callProcedure("K_GR_CAPACITYPLAN", "PS_CAPACITYPLAN_INSERT_API", params, true);
            return outParams;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public Map<String,Object> updateCapacityMonth(Map<String, Object> params) {
        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        try {
            sql = "{call K_GR_CAPACITYPLAN.PS_CAPACITYPLAN_UPDATE_API(P_CAPACITYPLAN_NO,:P_CAPACITY_COMPANY_NO,:P_SAM,:P_MANPOWER,"
                    + ":P_WORK_HOUR,:P_WORKING_DAY,:P_EFFICIENCY,:P_CAPACITY_MINUTE,:G_COMPANY_NO,:G_USER_NO)} ";
            Map<String,Object> outParams = spRepo.callProcedure("K_GR_CAPACITYPLAN", "PS_CAPACITYPLAN_UPDATE_API", params, true);
            return outParams;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public int removeCapacityMonth(Map<String, Object> params) {
        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        try {
            sql = "{call K_GR_CAPACITYPLAN.PS_CAPACITYPLAN_DELETE(:P_CAPACITYPLAN_NO)} ";
//            spRepo.callProcedure("K_GR_CAPACITYPLAN", "PS_CAPACITYPLAN_DELETE", params, false);
            db.update(sql.toString(), params);
            return 1;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public List<Map<String, Object>> capacityAllocationsByMonth(Map<String, Object> params) {


        long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append("	SELECT CA.ACC_HOLDER_NO, CA.ALLOCATION_CAPACITY, CA.CAPACITYPLANDTL_NO,");
            sql.append("	       TO_CHAR (CA.CAPACITY_MONTH, 'MON-YYYY') CAPACITY_MONTH,CA.BOOK_MINUTE,CA.AVAILABLE_MINUTE");
            sql.append("	  FROM GR_CAPACITYPLANDTL_V CA");
            sql.append("	 WHERE TO_CHAR (CA.CAPACITY_MONTH, 'MON-YYYY') = UPPER(:CAPACITY_MONTH)");

            return spRepo.callFunctionForList("K_GR_CAPACITYPLAN", "FG_CAPACITYPLAN_LIST", params);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public Map<String, Object> getCapacityAllocation(Map<String, Object> params) {
        
        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        Map<String,Object> outParams = new HashMap<>();
        
        try {
            sql = "{call ?:=K_GR_CAPACITYPLAN.FG_CAPACITYPLANDTL_LIST(:P_CAPACITYPLANDTL_NO,:G_COMPANY_NO,:G_USER_NO)}";
            outParams=spRepo.callFunctionMap("K_GR_CAPACITYPLAN", "FG_CAPACITYPLANDTL_LIST", params);
            return outParams;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public Map<String,Object> addCapacityAllocation(Map<String, Object> params) {
        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        Map<String,Object> outParams = new HashMap<>();
        try {
            sql = "{call K_GR_CAPACITYPLAN.PS_CAPACITYPLANDTL_INSERT_API(:P_CAPACITYPLAN_NO, :P_CAPACITY_MONTH,:P_ACC_HOLDER_NO,:P_ALLOCATION_CAPACITY,:G_COMPANY_NO,:G_USER_NO)}";
            outParams = spRepo.callProcedure("K_GR_CAPACITYPLAN", "PS_CAPACITYPLANDTL_INSERT_API", params, true);
            return outParams;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public Map<String,Object> updateCapacityAllocation(Map<String, Object> params) {
        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        Map<String,Object> outParams = new HashMap<>();
        try {
            sql = "{call K_GR_CAPACITYPLAN.PS_CAPACITYPLANDTL_UPDATE_API(:P_CAPACITYPLANDTL_NO,:P_CAPACITY_MONTH,:P_ACC_HOLDER_NO,:P_ALLOCATION_CAPACITY,:G_COMPANY_NO,:G_USER_NO)}";
            outParams = spRepo.callProcedure("K_GR_CAPACITYPLAN", "PS_CAPACITYPLANDTL_UPDATE_API", params, true);
            return outParams;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public int removeCapacityAllocation(Map<String, Object> params) {
        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        try {
            sql = "{call K_GR_CAPACITYPLAN.PS_CAPACITYPLANDTL_DELETE(:P_CAPACITYPLANDTL_NO)}";
            spRepo.callProcedure("K_GR_CAPACITYPLAN", "PS_CAPACITYPLANDTL_DELETE", params, true);
            return 1;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public Map<String, Object> planFloorDtlInsert(Map<String, Object> params) {
        
        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        Map<String,Object> outParams = new HashMap<>();
        
        try {
            sql = "{call K_GR_CAPACITYPLAN.PS_PLANFLOORDTL_INSERT_API(:P_FLOOR_NO,:P_CAPACITYPLAN_NO,:P_CAPACITY_MONTH,:P_SAM,:P_MANPOWER,:P_WORK_HOUR,:P_WORKING_DAY,:P_EFFICIENCY,:P_CAPACITY_MINUTE,:G_COMPANY_NO,:G_USER_NO)}";
            outParams=spRepo.callProcedure("K_GR_CAPACITYPLAN", "PS_PLANFLOORDTL_INSERT_API", params,true);
            return outParams;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public Map<String, Object> planFloorDtlUpdate(Map<String, Object> params) {
        
        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        Map<String,Object> outParams = new HashMap<>();
        try {
            sql = "{call K_GR_CAPACITYPLAN.PS_PLANFLOORDTL_UPDATE(:P_CAPACITYPLANFLOORDTL_NO,:P_FLOOR_NO,:P_SAM,:P_MANPOWER,:P_WORK_HOUR,:P_WORKING_DAY,:P_EFFICIENCY,:P_CAPACITY_MINUTE,:G_COMPANY_NO,:G_USER_NO)}";;;
            outParams=spRepo.callProcedure("K_GR_CAPACITYPLAN", "PS_PLANFLOORDTL_UPDATE_API", params,true);
            return outParams;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public int planFloorDtlDelete(Map<String, Object> params) {
        
        long startTime = Calendar.getInstance().getTimeInMillis();
        String sql = null;
        Map<String,Object> outParams = new HashMap<>();
        try {
            sql = "{call K_GR_CAPACITYPLAN.PS_PLANFLOORDTL_DELETE(:P_CAPACITYPLANFLOORDTL_NO)}";
            int status = db.update(sql.toString(), params);
            return 1;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

}
