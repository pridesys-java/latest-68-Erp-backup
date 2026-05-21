package com.pridesyserp.hr.dao.orcl;

import com.google.gson.Gson;
import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.utils.ParserUtils; 
import com.pridesyserp.hr.dao.BanglaTemplateDao;
import com.pridesyserp.hr.report.utils.ReportHelper;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 *
 * @author masum
 */
@Repository(value = "banglaEditorRepo")
public class BanglaTemplateDaoOrcl implements BanglaTemplateDao {

    private static Logger logger = LoggerFactory.getLogger(BanglaTemplateDaoOrcl.class);
    private static final String ACTIVE_REPORT_TEMPLATE = "1";
    private static final String INACTIVE_REPORT_TEMPLATE = "0";

    @Autowired
    private NamedParameterJdbcTemplate db;

    @Override
    public List<Map<String, Object>> hrEditorSource(Map<String, Object> params) {

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append("	SELECT SOURCE_NO, SOURCE_NAME, SOURCE_TYPE, SHARE_TYPE, SQL_TXT");
            sql.append("	  FROM HR_EDITOR_SOURCE");
            sql.append("	 WHERE SS_CREATOR = :USER_NO");
            sql.append("	    OR SHARE_TYPE = 'E'");
            sql.append("	    OR (SHARE_TYPE = 'S' AND SELECTED_USERS LIKE '%##?##%')");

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
    public List<Map<String, Object>> hrEditorSourceInfo(Map<String, Object> params) {

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append(" select F_EDITOR_SQL_METADATA( :SOURCE_NO, :SESSION_NO ) COLUMN_INFO from dual");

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
    public JSONArray hrEditorSourceInfoType(String sourceNo, String sessionNo) {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append(" select F_EDITOR_SQL_METADATA( :sourceNo, :sessionNo) COLUMN_INFO from dual");

            MapSqlParameterSource params = new MapSqlParameterSource().addValue("sourceNo", sourceNo).addValue("sessionNo", sessionNo);

            List data = db.queryForList(sql.toString(), params);

            Gson gson = new Gson();
            String json = gson.toJson(data);
            JSONArray jsonArray = gson.fromJson(json, JSONArray.class);

            return jsonArray;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public List<Map<String, Object>> hrEditorFakeUserInfo(Map<String, Object> params) {

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append(" SELECT :COLUMN_NAMES");
            sql.append(" FROM :SOURCE_NAME");
            sql.append(" WHERE EMP_ID=:EMP_ID");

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
    public List<Map<String, Object>> hrEditorTemplateList(Map<String, Object> params) {

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append(" SELECT E.EDITOR_TEMPLATE_NO, E.TEMPLATE_NAME, E.DESCR, E.SHARE_TYPE, H.EMP_NAME_ID CREATED_BY, ");
            sql.append("             NVL(E.SS_MODIFIED_ON, E.SS_CREATED_ON) LAST_MODIFIED,");
            sql.append("             CASE E.SS_CREATOR WHEN :USER_NO THEN 'TRUE' ELSE 'FALSE' END AS OWNER");
            sql.append("               FROM HR_EDITOR_TEMPLATE E LEFT JOIN HR_EMP_V H  ON E.SS_CREATOR=H.USER_NO ");
            sql.append("              WHERE");
            sql.append("                 E.ACTIVE_STAT=1 AND (E.SS_CREATOR = :USER_NO");
            sql.append("                 OR E.SHARE_TYPE = 'E'");
            sql.append("                 OR (E.SHARE_TYPE = 'S' AND E.SELECTED_USERS LIKE '%##:USER_NO##%') ) ");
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
    public List<Map<String, Object>> hrEditorTemplateByNo(Map<String, Object> params) {

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append("SELECT * FROM HR_EDITOR_TEMPLATE WHERE EDITOR_TEMPLATE_NO = :TEMPLATE_NO");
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
    public Map<String, Object> hrEditorInsertTemplate(String templateName, String sourceNo, String descr, String shareType, String selectedUsers, String templateBody, String userNo, String companyNo) {

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        templateBody = ReportHelper.getInstance().formatClobData(templateBody);

        try {
            sql.append(" INSERT INTO HR_EDITOR_TEMPLATE");
            sql.append(" (EDITOR_TEMPLATE_NO,TEMPLATE_NAME,SOURCE_NO,DESCR,");
            sql.append(" SHARE_TYPE,SELECTED_USERS,TEMPLATE_BODY,SS_CREATOR,SS_CREATED_ON,SS_OG_NO,COMPANY_NO)");
            sql.append(" VALUES(S_HR_EDITOR_TEMPLATE.nextval,:templateName , :sourceNo , :descr, :shareType, :selectedUsers, :templateBody, :userNo,");
            sql.append(" to_char(SYSDATE,'DD-MON-YY HH24:MI:SS'), :companyNo, :companyNo");
            sql.append(" )");

            Map<String, Object> params = new HashMap<>();
            params.put("templateName", templateName);
            params.put("sourceNo", sourceNo);
            params.put("descr", descr);
            params.put("shareType", shareType);
            params.put("selectedUsers", selectedUsers);
            params.put("templateBody", templateBody);
            params.put("userNo", userNo);
            params.put("companyNo", companyNo);
            params.put("companyNo", companyNo);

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
    public Map<String, Object> hrEditorUpdateTemplate(String templateNo, String descr, String shareType, String selectedUsers, String templateBody, String userNo, String companyNo) {

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        templateBody = ReportHelper.getInstance().formatClobData(templateBody);

        try {
            sql.append(" UPDATE HR_EDITOR_TEMPLATE");
            sql.append(" SET DESCR = :descr,");
            sql.append(" SHARE_TYPE = :shareType,");
            sql.append(" SELECTED_USERS = :selectedUsers,");
            sql.append(" TEMPLATE_BODY = :templateBody,");
            sql.append(" SS_MODIFIER = :userNo,");
            sql.append(" SS_MODIFIED_ON = TO_CHAR (SYSDATE, 'DD-MON-YY HH24:MI:SS') ");
            sql.append(" WHERE EDITOR_TEMPLATE_NO = :templateNo");

            MapSqlParameterSource params = new MapSqlParameterSource();
            params.addValue("descr", descr);
            params.addValue("shareType", shareType);
            params.addValue("selectedUsers", selectedUsers);
            params.addValue("templateBody", templateBody);
            params.addValue("userNo", userNo);
            params.addValue("templateNo", templateNo);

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
    public void deactivateEditorTemplate(Map<String, Object> params) {

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {
            // append SQL query here 
            sql.append(" UPDATE HR_EDITOR_TEMPLATE");
            sql.append(" SET ");
            sql.append(" ACTIVE_STAT=" + INACTIVE_REPORT_TEMPLATE + ",");
            sql.append(" SS_MODIFIER = :USER_NO,");
            sql.append(" SS_MODIFIED_ON =  to_char(SYSDATE,'DD-MON-YY HH24:MI:SS')");
            sql.append(" WHERE EDITOR_TEMPLATE_NO = :REPORT_TEMPLATE_NO");

            db.update(sql.toString(), params);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public JSONArray getTemplateParams(String sourceName, String empNo) {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append("SELECT * FROM :sourceName");
            sql.append(" WHERE EMP_NO= :empNo");

            MapSqlParameterSource params = new MapSqlParameterSource();
            params.addValue("sourceName", sourceName);
            params.addValue("empNo", empNo);

            List data = db.queryForList(sql.toString(), params);

            Gson gson = new Gson();
            String json = gson.toJson(data);
            JSONArray jsonArray = gson.fromJson(json, JSONArray.class);

            return jsonArray;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public JSONArray getTemplateParams(
            String companyNo,
            String sourceName,
            String empNo,
            String businessUnitNo,
            String gradeNo,
            String shiftNo,
            String employeeTypeNo,
            String hrTypeNo,
            String jobTypeNo,
            String lineNo,
            String jobTitleNo,
            String jobLocationNo,
            String joinStartDate,
            String joinEndDate,
            String trnStartDate,
            String trnEndDate,
            String durationOperator,
            String durationYear,
            String durationMonth,
            String durationDay,
            String durationDate) {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append("SELECT * FROM ");
            sql.append(sourceName);
            sql.append(" WHERE COMPANY_NO=:companyNo");

            if (!businessUnitNo.equals("")) {
                sql.append(" AND BU_NO=:businessUnitNo");
            }

            if (!gradeNo.equals("")) {
                sql.append(" AND GRADE_NO=:gradeNo");
            }

            if (!shiftNo.equals("")) {
                sql.append(" AND SHIFT_NO=:shiftNo");
            }

            if (!employeeTypeNo.equals("")) {
                sql.append(" AND EMP_TYPE_NO=:employeeTypeNo");
            }

            if (!hrTypeNo.equals("")) {
                sql.append(" AND HR_TYPE_NO=:hrTypeNo");
            }

            if (!jobTypeNo.equals("")) {
                sql.append(" AND JOB_TYPE_NO=:jobTypeNo");
            }

            if (!lineNo.equals("")) {
                sql.append(" AND LINE_NO=:lineNo");
            }

            if (!jobTitleNo.equals("")) {
                sql.append(" AND JOBTITLE_NO=:jobTitleNo");
            }

            if (!jobLocationNo.equals("")) {
                sql.append(" AND JOBLOC_NO=:jobLocationNo");
            }

            if (!empNo.equals("")) {
                sql.append(" AND EMP_NO=:empNo");
            }

            sql.append(" AND JOIN_DATE BETWEEN NVL( :joinStartDate ,JOIN_DATE) AND NVL( :joinEndDate ,JOIN_DATE)");

            sql.append(" AND TRN_DATE BETWEEN NVL(:trnStartDate ,TRN_DATE) AND NVL(:trnEndDate,TRN_DATE)");

            if (!durationDate.equals("") && !durationOperator.equals("") && (!durationYear.equals("") || !durationMonth.equals("") || !durationDay.equals(""))) {
                sql.append(" AND nvl(trunc(nvl(:durationDate,sysdate)-JOIN_DATE),0) :durationDate ((nvl( :durationYear ,0)*365)+(nvl(:durationMonth ,0)*30)+nvl(:durationDay,0))");
            }

            MapSqlParameterSource params = new MapSqlParameterSource();
            params.addValue("companyNo", companyNo);
            params.addValue("businessUnitNo", businessUnitNo);
            params.addValue("gradeNo", gradeNo);
            params.addValue("shiftNo", shiftNo);
            params.addValue("hrTypeNo", hrTypeNo);
            params.addValue("jobTypeNo", jobTypeNo);
            params.addValue("lineNo", lineNo);
            params.addValue("jobTitleNo", jobTitleNo);
            params.addValue("jobLocationNo", jobLocationNo);
            params.addValue("empNo", empNo);
            params.addValue("joinStartDate", joinStartDate);
            params.addValue("joinEndDate", joinEndDate);
            params.addValue("durationDate", durationDate);
            params.addValue("durationDate", durationDate);
            params.addValue("durationYear", durationYear);
            params.addValue("durationMonth", durationMonth);
            params.addValue("durationDay", durationDay);

            List data = db.queryForList(sql.toString(), params);

            Gson gson = new Gson();
            String json = gson.toJson(data);
            JSONArray jsonArray = gson.fromJson(json, JSONArray.class);

            return jsonArray;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public JSONObject getTemplateProps(String templateNo) {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append("SELECT TEMPLATE_NAME, DESCR, TEMPLATE_BODY, SOURCE_NO FROM HR_EDITOR_TEMPLATE");
            sql.append(" WHERE EDITOR_TEMPLATE_NO =:templateNo");

            MapSqlParameterSource params = new MapSqlParameterSource();
            params.addValue("templateNo", templateNo);
            Map<String, Object> data = db.queryForMap(sql.toString(), params);

            Gson gson = new Gson();
            String json = gson.toJson(data);
            JSONObject jsonObject = gson.fromJson(json, JSONObject.class);
            return jsonObject;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public Map<String, Object> getHRTemplatePermission(Map<String, Object> params) {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append("select FG_SA_COMM_ADMINPRIV (:P_PRIV_NO, :COMPANY_NO, :USER_NO) as PERMISSION from dual");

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
    public JSONObject getSourcInfo(String sourceNo) {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append("select SOURCE_NAME from HR_EDITOR_SOURCE where SOURCE_NO= :sourceNo");
            MapSqlParameterSource params = new MapSqlParameterSource();
            params.addValue("sourceNo", sourceNo);

            Map<String, Object> data = db.queryForMap(sql.toString(), params);

            Gson gson = new Gson();
            String json = gson.toJson(data);
            JSONObject jsonObject = gson.fromJson(json, JSONObject.class);
            return jsonObject;
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

    @Override
    public List<Map<String, Object>> getSourcInfoPrivilege(Map<String, Object> params) {

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append("	SELECT SOURCE_NO, SOURCE_NAME, SOURCE_TYPE, SELECTED_USERS, SHARE_TYPE, SQL_TXT, SS_CREATOR,");
            sql.append("	       SS_CREATED_ON, SS_MODIFIER, SS_MODIFIED_ON, SS_OG_NO, COMPANY_NO,");
            sql.append("	       SS_UPLOADED_ON, SS_IS_DELETED, SS_IS_UPLOADED");
            sql.append("	  FROM HR_EDITOR_SOURCE WHERE SS_CREATOR = :USER_NO");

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
    public Map<String, Object> getSourcInfoPrivilegeAdd(Map<String, Object> params) {

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append("	INSERT INTO HR_EDITOR_SOURCE (  SOURCE_NO , SOURCE_NAME , SOURCE_TYPE ,");
            sql.append("	SQL_TXT , SHARE_TYPE , SELECTED_USERS , SS_CREATOR , COMPANY_NO , SS_OG_NO , SS_CREATED_ON ) VALUES (S_HR_EDITOR_SOURCE.NEXTVAL, :SOURCE_NAME, :SOURCE_TYPE, :SQL_TXT, :SHARE_TYPE, :SELECTED_USERS, :USER_NO, :COMPANY_NO, :COMPANY_NO, SYSDATE)");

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
    public Map<String, Object> getSourcInfoPrivilegeUpdate(Map<String, Object> params) {

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append("  UPDATE BMS.HR_EDITOR_SOURCE");
            sql.append("  SET    SOURCE_NAME    = :SOURCE_NAME,");
            sql.append("         SOURCE_TYPE    = :SOURCE_TYPE,");
            sql.append("         SQL_TXT        = :SQL_TXT,");
            sql.append("         SHARE_TYPE     = :SHARE_TYPE,");
            sql.append("         SELECTED_USERS = :SELECTED_USERS,");
            sql.append("         SS_MODIFIER    = :USER_NO,");
            sql.append("         SS_MODIFIED_ON = SYSDATE");
            sql.append("  WHERE SOURCE_NO = :SOURCE_NO");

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
    public List<Map<String, Object>> getBusinessUnits() {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {
            sql.append(" SELECT ");
            sql.append(" BU_NO, BU_NAME ");
            sql.append(" FROM HR_BU");
            sql.append(" where ACTIVE_STAT = 1");
            sql.append(" order by BU_NAME ASC");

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
    public List<Map<String, Object>> getGrades() {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {
            sql.append(" select LOOKUPDTL_NO grade_no, DTL_NAME grade_name");
            sql.append(" from sa_lookupdtl");
            sql.append(" where LOOKUP_NO = 1048");
            sql.append(" AND ACTIVE_STAT = 1");
            sql.append(" order by SL_NO");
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
    public List<Map<String, Object>> getShifts() {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {
            sql.append(" SELECT SHIFT_NO, SHIFT_ID");
            sql.append(" FROM HR_SHIFT");
            sql.append(" ORDER BY SHIFT_ID ASC");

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
    public List<Map<String, Object>> getEmployeeTypes() {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {
            sql.append(" select LOOKUPDTL_NO emp_type_no, DTL_NAME emp_type");
            sql.append(" from sa_lookupdtl");
            sql.append(" where LOOKUP_NO =1007");
            sql.append(" AND ACTIVE_STAT = 1");
            sql.append(" order by SL_NO");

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
    public List<Map<String, Object>> getHrTypes() {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {
            sql.append(" select LOOKUPDTL_NO HR_type_no, DTL_NAME HR_type");
            sql.append(" from sa_lookupdtl");
            sql.append(" where LOOKUP_NO = 1014");
            sql.append(" AND ACTIVE_STAT = 1");
            sql.append(" order by SL_NO");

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
    public List<Map<String, Object>> getJobType() {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {
            sql.append(" select LOOKUPDTL_NO JOB_type_no, DTL_NAME JOB_type");
            sql.append(" from sa_lookupdtl");
            sql.append(" where LOOKUP_NO = 1015");
            sql.append(" AND ACTIVE_STAT = 1");
            sql.append(" order by SL_NO");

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
    public List<Map<String, Object>> getLines() {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {
            sql.append(" SELECT LINE_NO, LINE_NAME");
            sql.append(" FROM HR_LINE");
            sql.append(" ORDER BY LINE_NAME");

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
    public List<Map<String, Object>> getJobTytles() {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {
            sql.append(" SELECT JOBTITLE_NO, JOBTITLE");
            sql.append(" FROM HR_JOBTITLE");
            sql.append(" WHERE ACTIVE_STAT = 1");
            sql.append(" ORDER BY JOBTITLE");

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
    public List<Map<String, Object>> getJoblocations() {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {
            sql.append(" SELECT JOBLOC_NO, JOBLOC_NAME");
            sql.append(" FROM HR_JOBLOCATION");
            sql.append(" ORDER BY JOBLOC_NAME");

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
    public List<Map<String, Object>> getEmployees(Map<String, Object> params) {

        String companyNo = ParserUtils.getString(params, KEY.COMPANY_NO);
        long active_stat = ParserUtils.getLong(params, KEY.ACTIVE_FLAG);
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {

            sql.append(" SELECT EMP_NAME_ID,  EMP_NO, BU_NAME, Jobtitle");
            sql.append(" FROM HR_EMP_V where ");
            if (active_stat == 1 || active_stat == 0) {
                sql.append(" active_stat= :active_stat and  ");
            }
            sql.append(" company_no = :companyNo");
            Map<String, Object> param = new HashMap<>();
            param.put("active_stat", active_stat);
            param.put("companyNo", companyNo);

            return db.queryForList(sql.toString(), param);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

}
