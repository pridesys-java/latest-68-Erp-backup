
package com.pridesyserp.gr.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.gr.dao.GrReportCommonDao;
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
public class GrReportCommonDaoOrcl implements GrReportCommonDao {

    private static Logger logger = LoggerFactory.getLogger(GrReportCommonDaoOrcl.class);
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;

    @Autowired
    AuthService auth;

    @Autowired
    public GrReportCommonDaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }

    @Override
    public Map<String, Object> getSampleRequisitionDetails(String id) {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            // append SQL query hduere  
            sql.append("  SELECT V.SMP_NO ID, V.SAMPLE_TYPE, V.SAMPLE_FOR, V.SEASON_NAME SEASON, V.BUYER_NAME BUYER, V.STYLE BUYER_REF,");
            sql.append("         V.OUR_REF, V.INITIATOR, V.REQ_USER, V.REQ_UER_JOBTITLE, V.REQ_NOTE,");
            sql.append("         V.REQ_USER_NO REQ_USER_ID, V.ITEM_NAME G_ITEM_TITLE, V.SMP_ID JOB_NO, V.PRIORITY_LEVEL,");
            sql.append("         V.PRIORITY_NOTE, V.REQUIRED_DATE REQUIRED_DT, V.REQUEST_DATE REQUEST_DT, V.ENTRY_DATE ENT_DT, V.NOTE,");
            sql.append("         V.OUR_REF_NO OUR_REF_ID, V.GMT_ITEM_NO G_ITEM_CODE, V.SS_CREATOR CREATOR_ID, V.SMPTYPE_NO SAMPLE_TYPE_ID,");
            sql.append("         V.SAMPLE_STATUS, V.WASH_STATUS, V.BUYER_STATUS, V.STATUS,");
            sql.append("         V.ATTACHMENT_COUNT, V.COMMENT_STATUS, V.SUBMIT_DATE,");
            sql.append("         V.AVAILABLE_SPECIFICATION, V.SMPSIZE_QTY QTY, V.PROD_QTY, V.INACTIVE_STAT,");
            sql.append("         U.USER_NAME, U.BU_NAME DEPT_NAME");
            sql.append("    FROM GR_SMP_V V, HR_EMP_V U");
            sql.append("   WHERE V.REQ_USER_NO = U.USER_NO AND V.SMP_NO= :id");

            Map<String, Object> params = new HashMap<>();
            params.put("id", id);

            return db.queryForMap(sql.toString(), params);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public List<Map<String, Object>> getSizeInfo(String id) {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            // append SQL query hduere  
            sql.append("SELECT GMT_SIZE, COLOR ITEM_COLOR, QUANTITY, REMARKS FROM GR_SMPSIZE WHERE SMPSTYLE_NO = :id");

            Map<String, Object> params = new HashMap<>();
            params.put("id", id);

            return db.queryForList(sql.toString(), params);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public List<Map<String, Object>> getTrimInfo(String id) {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            // append SQL query hduere  
            sql.append("SELECT TH.TRIMHEAD_NAME name,T.DESCRIPTION FROM GR_SMPTRIMS T,GR_SMPTRIMSHEAD TH WHERE T.SMPTRIMSHEAD_NO = TH.SMPTRIMSHEAD_NO AND T.SMPSTYLE_NO= :id");

            Map<String, Object> params = new HashMap<>();
            params.put("id", id);

            return db.queryForList(sql.toString(), params);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public List<Map<String, Object>> getBuyers() {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            // append SQL query hduere  
            sql.append(" SELECT NVL(B.BUYER_ALIAS,B.BUYER_NAME) ");
            sql.append(" BUYER,B.BUYER_NO");
            sql.append(" FROM GR_BUYER_V B");
            sql.append(" ORDER BY 1");

            Map<String, Object> params = new HashMap<>();

            return db.queryForList(sql.toString(), params);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public List<Map<String, Object>> getLinesByCompany(Map<String, Object> params) {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        Map<String,Object> pParams = new HashMap<>();
        pParams.put("COMPANY_NO", params.get("COMPANY_NO"));

        try {
            sql.append("	SELECT NVL(LINE_ALIAS,LINE_NAME) LINE_NAME,LINE_NO");
            sql.append("	FROM HR_LINE");
            sql.append("	WHERE COMPANY_NO = :COMPANY_NO ");
            sql.append("	AND BU_TYPE_NO IN (1009000011,1009000012) ");
            return db.queryForList(sql.toString(), pParams);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

}
