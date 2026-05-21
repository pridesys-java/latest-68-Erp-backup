package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.constant.KEY;
import com.pridesyserp.core.exception.AppEx;
import com.pridesyserp.core.utils.ParserUtils;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import com.pridesyserp.hr.dao.TimeAttendanceDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

/**
 *
 * @author masum
 */
@Repository
public class TimeAttendanceDaoOrcl implements TimeAttendanceDao {

    private static final Logger logger = LoggerFactory.getLogger(TimeAttendanceDaoOrcl.class);
    private static TimeAttendanceDaoOrcl instance = new TimeAttendanceDaoOrcl();
    private static final String APPROVAL_STATUS_APPROVED = "Approved";
    private static final String APPROVAL_STATUS_UNAPPROVED = "Unapproved";
    private static final String APPROVAL_STATUS_ALL = "ALL";

    @Autowired
    private NamedParameterJdbcTemplate db;

    @Override
    public List<Map<String, Object>> requisationApproval(Map<String, Object> params) {

        String apprStat = ParserUtils.getString(params, KEY.APPROVAL_STATUS, "all");

        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append(" SELECT REQ_NO, REQ_DATE, SHORT_COMPANY, REQ_ID, BU_NAME, SHIFT, LINE_NAME, TO_CHAR(START_TIME, ");
            sql.append(" 'HH24:MI AM') START_TIME, TO_CHAR (END_TIME, 'HH24:MI AM') END_TIME, SUM (PRESENT_MP) PRESENT_MP, ");
            sql.append(" SUM (REQ_PERSON) REQ_PERSON, SUM (MAN_HOUR) MAN_HOUR, MAX (MGT_APRV_STAT) MGT_APRV_STAT FROM HR_EXOT_MGMNT_APPRV_V WHERE");

            if (apprStat.equals(APPROVAL_STATUS_APPROVED)) {
                sql.append("AND MGT_APRV_STAT= '" + APPROVAL_STATUS_APPROVED + "'");
                sql.append(" AND");
            } else if (apprStat.equals(APPROVAL_STATUS_UNAPPROVED)) {
                sql.append("AND MGT_APRV_STAT= '" + APPROVAL_STATUS_UNAPPROVED + "'");
                sql.append(" AND");
            }

            sql.append(" req_date BETWEEN TO_DATE (:START_DATE, 'DD/MM/RR')");
            sql.append(" AND TO_DATE (:END_DATE, 'DD/MM/RR') GROUP BY REQ_NO, REQ_DATE, SHORT_COMPANY, ");
            sql.append(" REQ_ID, BU_NAME, SHIFT, LINE_NAME, START_TIME, END_TIME ORDER BY BU_NAME, LINE_NAME");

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
