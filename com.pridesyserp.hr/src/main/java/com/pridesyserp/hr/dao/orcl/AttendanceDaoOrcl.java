package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.AttendanceDao;
import java.util.Calendar;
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
public class AttendanceDaoOrcl implements AttendanceDao {

    private static Logger logger = LoggerFactory.getLogger(AttendanceDaoOrcl.class);
    private static final String ACTIVE_REPORT_TEMPLATE = "1";
    private static final String INACTIVE_REPORT_TEMPLATE = "0";

    @Autowired
    private NamedParameterJdbcTemplate db;
 
    @Override
    public Map<String, Object> getAttendanceStatus(Map<String, Object> params) {

        String filterDate = ParserUtils.getString(params, KEY.FILTER_DATE);
        String companyNo = ParserUtils.getString(params, KEY.COMPANY_NO);

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();
        try {
            // append SQL query here 
            if (companyNo == "0") {
                sql.append("SELECT NVL (SUM (total_emp), 0) total_emp, ");
                sql.append("      NVL (SUM (total_present), 0) total_present, ");
                sql.append("      NVL (SUM (total_leave), 0) total_leave, ");
                sql.append("      NVL (SUM (total_off_holi), 0) total_off_holi, ");
                sql.append("      NVL (SUM (total_absent), 0) total_absent ");
                sql.append(" FROM bm_emp_attn_status_mv ");
                sql.append("WHERE schedule_from = TO_DATE ('");
                sql.append(filterDate);
                sql.append("', 'dd-mm-rrrr') ");
            } else {
                sql.append(" SELECT total_emp, total_present, total_leave, total_off_holi, total_absent ");
                sql.append(" FROM bm_emp_attn_status_mv ");
                sql.append(" WHERE schedule_from = TO_DATE ('");
                sql.append(filterDate);
                sql.append("', 'dd-mm-rrrr') ");
                sql.append(" AND company_no =");
                sql.append(companyNo);
            }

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
    public List<Map<String, Object>> getMonthlyAttendance(Map<String, Object> params) {

        String filterMonth = ParserUtils.getString(params, KEY.FILTER_MONTH);
        String companyNo = ParserUtils.getString(params, KEY.COMPANY_NO);
        Long startTime = Calendar.getInstance().getTimeInMillis();

        StringBuilder sql = new StringBuilder();
        try {
            // append SQL query here  
            sql.append(" SELECT schedule_from, ");
            sql.append(" NVL (SUM (total_emp), 0) total_emp,");
            sql.append(" NVL (SUM (total_present), 0) total_present,");
            sql.append(" NVL (SUM (total_leave), 0) total_leave,");
            sql.append(" NVL (SUM (total_off_holi), 0) total_off_holi,");
            sql.append(" NVL (SUM (total_absent), 0) total_absent");
            sql.append(" FROM bm_emp_attn_status_mv");
            sql.append(" WHERE to_char(schedule_from,'YYYYMM') = to_char(to_date('");
            sql.append(filterMonth);
            sql.append("','mm/yyyy'),'YYYYMM')");
            if (companyNo != "0") {
                sql.append("AND company_no = " + companyNo);
            }
            sql.append(" group by schedule_from");
            sql.append(" order by schedule_from");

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
    public List<Map<String, Object>> getLeaveAttendence(Map<String, Object> params) {

        String filterDate = ParserUtils.getString(params, KEY.FILTER_DATE);
        String companyNo = ParserUtils.getString(params, KEY.COMPANY_NO);
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append(" SELECT LEAVE_NAME,");
            sql.append(" SUM (NO_OF_EMP) TOTAL_EMP");
            sql.append(" FROM GRAPH_LEAVEDTL");
            sql.append(" WHERE CAL_DT = TO_DATE ('");
            sql.append(filterDate);
            sql.append("', 'DD/MM/RRRR')");
            if (companyNo != "0") {
                sql.append(" AND COMPANY_NO =");
                sql.append(companyNo);
            }
            sql.append(" GROUP BY LEAVE_NAME, PRIFIX_NAME");

            return db.queryForList(sql.toString(), params);
        } catch (Exception e) {
            logger.info("EXCEPTION QUERY: ", sql);
            logger.debug("EXCEPTION : " + e.getMessage());
            throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
        } finally {
            logger.debug("TERMINATING SQL EXECUTION . TIME REQUIRED : " + (Calendar.getInstance().getTimeInMillis() - startTime) + " MS");
        }
    }

}
