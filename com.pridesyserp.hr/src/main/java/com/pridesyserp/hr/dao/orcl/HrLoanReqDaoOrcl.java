package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.core.utils.ParserUtils;
import com.pridesyserp.hr.dao.HrLoanReqDao;
import com.pridesyserp.hr.jpa.entity.HrLoanadvreq;
import java.sql.Types;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

/**
 *
 * @author rajuan
 */
@Repository
public class HrLoanReqDaoOrcl implements HrLoanReqDao {

    @Autowired
    private JdbcTemplate jdb;

    @Autowired
    private NamedParameterJdbcTemplate db;

    @Autowired
    AuthService auth;

    @Override
    public List funcFilterEmp() {

        Map<String, Object> params = new HashMap();
        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_FILTER_EMP");
        return call.executeFunction(List.class, params);
    }

    @Override
    public List funcFilterElement() {

        Map<String, Object> params = new HashMap();
        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_FILTER_ELEMENT");
        return call.executeFunction(List.class, params);
    }

    @Override
    public List funcFilterLoanid(Map<String, Object> params) {

        try {

            if (!params.get("START_DATE").toString().equalsIgnoreCase("null") || !params.get("START_DATE").equals("")) {
                String dateFormat = " 00.00.00.0";

                String START_DATE = params.get("START_DATE").toString() + dateFormat;
                Date S_DATE = new SimpleDateFormat("yyyy-MM-dd HH.mm.ss.S").parse(START_DATE);

                params.put("P_START_DATE", S_DATE);
            }
            if (!params.get("END_DATE").toString().equalsIgnoreCase("null") || !params.get("END_DATE").equals("")) {
                String dateFormat = " 00.00.00.0";

                String END_DATE = params.get("END_DATE").toString() + dateFormat;
                Date E_DATE = new SimpleDateFormat("yyyy-MM-dd HH.mm.ss.S").parse(END_DATE);

                params.put("P_END_DATE", E_DATE);
            }

            params.put("G_COMPANY_NO", 1);
            params.put("G_USER_NO", 1);

            SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_FILTER_LOAN_ID");
            return call.executeFunction(List.class, params);

        } catch (ParseException ex) {
            ex.printStackTrace();
            return new ArrayList();
        }
    }

    @Override
    public List funcFilterApprovedBy() {

        Map<String, Object> params = new HashMap();
        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_FILTER_APPROVED_BY");
        return call.executeFunction(List.class, params);
    }

    @Override
    public List funcFilterApproved() {

        Map<String, Object> params = new HashMap();
        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_FILTER_APPROVED");
        return call.executeFunction(List.class, params);
    }

    @Override
    public List funcBasicLoanAdvanceReq(Map<String, Object> params) {

        try {
            //format date

            if (!params.get("START_DATE").toString().equalsIgnoreCase("null") || !params.get("START_DATE").equals("")) {
                String dateFormat = " 00.00.00.0";

                String START_DATE = params.get("START_DATE").toString() + dateFormat;
                Date S_DATE = new SimpleDateFormat("yyyy-MM-dd HH.mm.ss.S").parse(START_DATE);

                params.put("P_START_DATE", S_DATE);
            }
            if (!params.get("END_DATE").toString().equalsIgnoreCase("null") || !params.get("END_DATE").equals("")) {
                String dateFormat = " 00.00.00.0";

                String END_DATE = params.get("END_DATE").toString() + dateFormat;
                Date E_DATE = new SimpleDateFormat("yyyy-MM-dd HH.mm.ss.S").parse(END_DATE);

                params.put("P_END_DATE", E_DATE);
            }

            params.put("G_COMPANY_NO", 1);
            params.put("G_USER_NO", 1);

            params.putIfAbsent("P_EMP_NO", null);
            params.putIfAbsent("P_ELEMENT_NO", null);
            params.putIfAbsent("P_LOANADVREQ_ID", null);
            params.putIfAbsent("P_LOANADVREQ_STAT", null);
            params.putIfAbsent("P_START_DATE", null);
            params.putIfAbsent("P_END_DATE", null);
            params.putIfAbsent("P_INSTALLMENT_TYPE", null);

            SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_BASIC_LOANADVREQ_V");
            return call.executeFunction(List.class, params);
        } catch (ParseException ex) {
            ex.printStackTrace();
            return new ArrayList();
        }
    }

    @Override
    public List funcGetEmployees(Map<String, Object> params) {

        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);

        params.putIfAbsent("P_EMP_NO", null);
        params.putIfAbsent("P_GRANTOR_EMP_NO", null);
        params.putIfAbsent("P_WITNESS1_EMP_NO", null);
        params.putIfAbsent("P_WITNESS2_EMP_NO", null);
        params.putIfAbsent("P_HOD_EMP_NO", null);

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_EMPLOYEE");
        return call.executeFunction(List.class, params);
    }

    @Override
    public List funcLoanAdvanceElement(Map<String, Object> params) {

        try {
            if (!params.get("LOANADVREQ_DATE").toString().equalsIgnoreCase("null") || !params.get("LOANADVREQ_DATE").equals("")) {
                String dateFormat = " 00.00.00.0";

                String REQ_DATE = params.get("LOANADVREQ_DATE").toString() + dateFormat;
                Date R_DATE = new SimpleDateFormat("yyyy-MM-dd HH.mm.ss.S").parse(REQ_DATE);

                params.put("P_LOANADVREQ_DATE", R_DATE);
            }

            params.put("G_COMPANY_NO", 1);
            params.put("G_USER_NO", 1);

            params.putIfAbsent("P_SCALE_NO", null);
            params.putIfAbsent("P_LOANADVREQ_DATE", null);

            SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_LOANADV_ELEMENT");
            return call.executeFunction(List.class, params);

        } catch (ParseException ex) {
            ex.printStackTrace();
            return new ArrayList();
        }
    }

    @Override
    public List funcLoanAdvanceReq(Map<String, Object> params) {

        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);

        params.putIfAbsent("P_LOANADVREQ_NO", null);

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_HR_LOANADVREQ");
        return call.executeFunction(List.class, params);
    }

    @Override
    public List funcLoanAdvance(Map<String, Object> params) {

        try {
            if (!params.get("LOANADVREQ_DATE").toString().equalsIgnoreCase("null") || !params.get("LOANADVREQ_DATE").equals("")) {
                String dateFormat = " 00.00.00.0";

                String REQ_DATE = params.get("LOANADVREQ_DATE").toString() + dateFormat;
                Date R_DATE = new SimpleDateFormat("yyyy-MM-dd HH.mm.ss.S").parse(REQ_DATE);

                params.put("P_LOANADVREQ_DATE", R_DATE);
            }

            params.put("G_COMPANY_NO", 1);
            params.put("G_USER_NO", 1);

            params.putIfAbsent("P_EMP_NO", null);
            params.putIfAbsent("P_LOANADVREQ_DATE", null);
            params.putIfAbsent("P_SCALE_NO", null);

            SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_HR_LOANADV");
            return call.executeFunction(List.class, params);
        } catch (ParseException ex) {
            ex.printStackTrace();
            return new ArrayList();
        }
    }

    @Override
    public List funcLoanAdvanceOther(Map<String, Object> params) {

        try {

            if (!params.get("LOANADVREQ_DATE").toString().equalsIgnoreCase("null") || !params.get("LOANADVREQ_DATE").equals("")) {
                String dateFormat = " 00.00.00.0";

                String REQ_DATE = params.get("LOANADVREQ_DATE").toString() + dateFormat;
                Date R_DATE = new SimpleDateFormat("yyyy-MM-dd HH.mm.ss.S").parse(REQ_DATE);

                params.put("P_LOANADVREQ_DATE", R_DATE);
            }

            params.put("G_COMPANY_NO", 1);
            params.put("G_USER_NO", 1);

            params.putIfAbsent("P_EMP_NO", null);
            params.putIfAbsent("P_LOANADVREQ_DATE", null);
            params.putIfAbsent("P_SCALE_NO", null);

            SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_HR_LOANADV_OTHER");
            return call.executeFunction(List.class, params);
        } catch (ParseException ex) {
            ex.printStackTrace();
            return new ArrayList();
        }
    }

    @Override
    public List funcLoanAdvanceReqApproval(Map<String, Object> params) {

        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);

        params.putIfAbsent("P_LOANADVREQ_NO", null);

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_LOANADVREQ_APPROVAL");
        return call.executeFunction(List.class, params);
    }

    @Override
    public List funcGetTemplates(Map<String, Object> params) {

        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);

        params.putIfAbsent("P_ELEMENT_NO", null);

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_HR_TAMPLATE");
        return call.executeFunction(List.class, params);
    }

    @Override
    public List funcGetLoanAdvElement(Map<String, Object> params) {

//        params.put("G_COMPANY_NO", 1);
//        params.put("G_USER_NO", 1);
//        params.putIfAbsent("P_ELEMENT_NO", null);
        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_LOANADV_ELEMENT");
        return call.executeFunction(List.class, params);
    }

    @Override
    public Map<String, Object> findEmployeeDataByEmpNo(Long emp) {

        String sql = "SELECT EMP_NO, EMP_ID, PHONE_MOBILE FROM HR_EMP WHERE EMP_NO =:EMP_NO";

        Map<String, Object> params = new HashMap<>();
        params.put("EMP_NO", emp);

        return db.queryForMap(sql, params);
    }

    @Override
    public synchronized Map<String, Object> saveOtpInfo(Map<String, Object> params) {

        Calendar cal = Calendar.getInstance();

//        SimpleDateFormat sdfDhaka = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
//
//        sdfDhaka.setTimeZone(AppConfig.getDB_TIME_ZONE());
//
////        cal.setTimeZone(AppConfig.getDB_TIME_ZONE());
////
////        TimeZone timeZone = TimeZone.getTimeZone("Asia/Dhaka");
////        Calendar calendar = Calendar.getInstance(timeZone);
////
////        System.out.println(calendar.getTime());
//        //System.out.println("time: "+ cal.getTime());
//
//        //new Date(System.currentTimeMillis() - (6*3600*1000));
//
//        System.out.println("Current Time with Date:"+ new Date());
//        System.out.println("Current Time with timezone:"+ sdfDhaka.format(cal.getTime()));
        params.put("LOGIN_OTP_NO", cal.getTimeInMillis());
        params.put("SEND_TIME", new Date(cal.getTime().getTime()));  //sdfDhaka.format(cal.getTime()) -- not working
        params.put("VALID_DURATION", 900);

        StringBuilder sql = new StringBuilder();
        sql.append(" INSERT INTO SA_LOGIN_OTP (LOGIN_OTP_NO, OTP, USER_NO, MOBILE_NO, SEND_TIME, VALID_DURATION, TOKEN, EMAIL, EMP_NO) ");
        sql.append(" VALUES (:LOGIN_OTP_NO, :OTP, :USER_NO, :MOBILE_NO, :SEND_TIME, :VALID_DURATION, :TOKEN, :EMAIL, :EMP_NO) ");
        db.update(sql.toString(), params);

        return params;
    }

//    @Override
//    public String verifyOTP(Map<String, Object> data) {
//
//        params.put("LOGIN_OTP_NO", cal.getTimeInMillis());
//        params.put("SEND_TIME", new Date(cal.getTime().getTime()));  //sdfDhaka.format(cal.getTime()) -- not working
//        params.put("VALID_DURATION", 900);
//
//        StringBuilder sql = new StringBuilder();
//        sql.append(" INSERT INTO SA_LOGIN_OTP (LOGIN_OTP_NO, OTP, USER_NO, MOBILE_NO, SEND_TIME, VALID_DURATION, TOKEN, EMAIL, EMP_NO) ");
//        sql.append(" VALUES (:LOGIN_OTP_NO, :OTP, :USER_NO, :MOBILE_NO, :SEND_TIME, :VALID_DURATION, :TOKEN, :EMAIL, :EMP_NO) ");
//        db.update(sql.toString(), params);
//
//        return params;
//    }
    @Override
    public String sendOtp(Map<String, Object> data) {

        data.entrySet().forEach(entry -> {
            System.out.println(entry.getKey() + " " + entry.getValue());
        });

        Long LOANADVREQ_NO = ParserUtils.getLong(data, "LOANADVREQ_NO");
        String FLAG = ParserUtils.getString(data, "FLAG");
        Long EMP_NO = ParserUtils.getLong(data, "EMP_NO");

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withProcedureName("PS_HR1182_SEND_OTP");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_LOANADVREQ_NO", LOANADVREQ_NO, Types.BIGINT)
                .addValue("P_FLAG", FLAG, Types.VARCHAR)
                .addValue("P_EMP_NO", EMP_NO, Types.BIGINT)
                .addValue("G_COMPANY_NO", 1)
                .addValue("G_USER_NO", 1);

        Map<String, Object> message = call.execute(in);
        return ParserUtils.getString(message, "P_MESSAGE");
    }

    @Override
    public Long reSendOtp(Map<String, Object> data) {

        Long LOANADVREQ_NO = ParserUtils.getLong(data, "LOANADVREQ_NO");
        String FLAG = ParserUtils.getString(data, "FLAG");

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withProcedureName("PS_HR1182_RESEND_OTP");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_LOANADVREQ_NO", LOANADVREQ_NO, Types.BIGINT)
                .addValue("P_FLAG", FLAG, Types.VARCHAR)
                .addValue("G_COMPANY_NO", 1)
                .addValue("G_USER_NO", 1);

        Map<String, Object> message = call.execute(in);
        return ParserUtils.getLong(message, "P_CHK_VALUE");
    }

    @Override
    public String verifyOTP(Map<String, Object> data) {

        Long LOANADVREQ_NO = ParserUtils.getLong(data, "LOANADVREQ_NO");
        String FLAG = ParserUtils.getString(data, "FLAG");
        Long OTP = ParserUtils.getLong(data, "OTP");
        Long EMP_NO = ParserUtils.getLong(data, "EMP_NO");

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withProcedureName("PS_HR1182_VERIFY_OTP");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_LOANADVREQ_NO", LOANADVREQ_NO, Types.BIGINT)
                .addValue("P_FLAG", FLAG, Types.VARCHAR)
                .addValue("P_OTP", OTP, Types.BIGINT)
                .addValue("P_EMP_NO", EMP_NO, Types.BIGINT)
                .addValue("G_COMPANY_NO", 1)
                .addValue("G_USER_NO", 1);

        Map<String, Object> message = call.execute(in);
        return ParserUtils.getString(message, "P_MESSAGE");
    }

    @Override
    public String getLoadADVReqID(HrLoanadvreq master) {
        DateFormat dateFormat = new SimpleDateFormat("yyyy-M-dd hh:mm:ss");

        String id = null;
        Map<String, Object> params = new HashMap();
        params.put("P_JOIN_DATE", null);
        params.put("P_EMP_TYPE", 0);
        params.put("P_COMPANY_NO", 0);
        params.put("P_SUBMENU_ID", "HR_1182");
        params.put("P_TAB_NAME", null);
        params.put("P_COL_NAME", null);
        params.put("P_PK_NO", master.EMP_NO);
        params.put("P_PREFIX_CHAR", null);
        params.put("P_SYSDATE", dateFormat.format(master.LOANADVREQ_DATE));
        params.put("P_KEY_VAL", null);
        params.put("G_COMPANY_NO", 0);
        params.put("G_USER_NO", 0);
        /*
        P_EMP_TYPE      NUMBER,
        P_COMPANY_NO    NUMBER,
        P_SUBMENU_ID    VARCHAR2,
        P_TAB_NAME      VARCHAR2,
        P_COL_NAME      VARCHAR2,
        P_PK_NO         NUMBER DEFAULT NULL,
        P_PREFIX_CHAR   VARCHAR2 DEFAULT NULL,
        P_SYSDATE       DATE DEFAULT SYSDATE,
        P_KEY_VAL       VARCHAR2 DEFAULT NULL,
        G_COMPANY_NO    NUMBER,
        G_USER_NO       NUMBER
         */
        try {
            SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_COM_PKID");
            id = call.executeFunction(String.class, params);
        } catch (Exception e) {
            System.out.println(e);
        }

        return id;
    }

    @Override
    public List funcGetLoanCategoryList(Map<String, Object> params) {

        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_LOAN_CATEGIRY_LIST");
        return call.executeFunction(List.class, params);
    }

    @Override
    public List funcCallReport(Long type) {

        String submenuId = "";

        if (type == 1) {
            submenuId = "HR_9181";
        } else if (type == 2) {
            submenuId = "HR_9182";
        }

        Map<String, Object> params = new HashMap();

        params.put("P_SUBMENU_ID", submenuId);
        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_SA_COMM_REPORT_CONFIG");

        return call.executeFunction(List.class, params);
    }

    @Override
    public List funcGetGrantorList(Map<String, Object> params) {

        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_GRANTOR");
        return call.executeFunction(List.class, params);
    }

    @Override
    public Map saveFile(Map params, String refType) {

        String tableName = refType.equals("doc") ? "BMS_DS.GR_DOCUMENT_FILES" : "BMS_DS.GR_DOCUMENT_IMAGES";
        String sequenceName = refType.equals("doc") ? "BMS_DS.S_GR_DOCUMENT_FILES.nextval" : "BMS_DS.S_GR_DOCUMENT_IMAGES.nextval";
        String sizePropertyName = refType.equals("doc") ? "FILE_SIZE" : "IMAGE_SIZE";

        String id = db.queryForObject(" SELECT " + sequenceName + "  FROM DUAL ", new HashMap<>(), String.class);

        params.put("ID", id);

        StringBuilder sql = new StringBuilder();
        sql.append(" INSERT INTO ");
        sql.append(tableName); // GR_DOCUMENT_FILES or GR_DOCUMENT_IMAGES
        sql.append(" ( ID, TITLE, G_PIC, DOCUMENT_REF_TYPE_ID, DOCUMENT_REF_ID, DOCTYPE_NO, ");
        sql.append(sizePropertyName); // FILE_SIZE or IMAGE_SIZE
        sql.append(", SS_CREATOR, SS_CREATED_ON, COMPANY_NO, SS_OG_NO ) VALUES ");
        sql.append(" ( :ID, :TITLE, :G_PIC, :DOCUMENT_REF_TYPE_ID, :DOCUMENT_REF_ID, :DOCTYPE_NO, :SIZE, :SS_CREATOR,  TO_CHAR (SYSDATE, 'DD-MON-YYYY HH24:MI:SS'),  :COMPANY_NO, :SS_OG_NO ) ");

        db.update(sql.toString(), params);
        params.remove("G_PIC");
        params.remove("SIZE");
        return params;
    }

    @Override
    public Map getFile(String fileId, String refType) {

        String tableName = refType.equals("doc") ? "BMS_DS.GR_DOCUMENT_FILES" : "BMS_DS.GR_DOCUMENT_IMAGES";

        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();
        parms.put("ID", fileId);

        sql.append(" SELECT ID, TITLE, G_PIC FROM ");
        sql.append(tableName); // GR_DOCUMENT_FILES or GR_DOCUMENT_IMAGES
        sql.append(" WHERE ID=:ID");
        Map result = db.queryForMap(sql.toString(), parms);
        return result;
    }

    @Override
    public List getFiles(String refTypeId, String refId, String refType) {

        String tableName = refType.equals("doc") ? "BMS_DS.GR_DOCUMENT_FILES" : "BMS_DS.GR_DOCUMENT_IMAGES";
        String sizePropertyName = refType.equals("doc") ? "FILE_SIZE" : "IMAGE_SIZE";

        StringBuilder sql = new StringBuilder();
        Map<String, Object> parms = new HashMap<>();

        parms.put("DOCUMENT_REF_TYPE_ID", refTypeId);
        parms.put("DOCUMENT_REF_ID", refId);

        sql.append(" SELECT ID, TITLE, NOTE, ");
        sql.append(sizePropertyName); // FILE_SIZE or IMAGE_SIZE
        sql.append(" FROM ");
        sql.append(tableName); // GR_DOCUMENT_FILES or GR_DOCUMENT_IMAGES
        sql.append(" WHERE DOCUMENT_REF_TYPE_ID=:DOCUMENT_REF_TYPE_ID and DOCUMENT_REF_ID=:DOCUMENT_REF_ID");
        List result = db.queryForList(sql.toString(), parms);

        return result;
    }

    @Override
    public void deleteFile(String fileId) {

        Map params = new HashMap<>();
        params.put("ID", fileId);

        String sql = " DELETE BMS_DS.GR_DOCUMENT_FILES WHERE ID = :ID";
        db.update(sql, params);
    }

    @Override
    public List funcGetDocSetupList(Map<String, Object> params) {

        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);
        params.put("P_LOAN_CATDTL_NO", (ParserUtils.getLong(params, "P_LOAN_CATDTL_NO") == null || ParserUtils.getLong(params, "P_LOAN_CATDTL_NO") == 0 ) ? null : ParserUtils.getLong(params, "P_LOAN_CATDTL_NO"));
        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_LOAN_DOCSETUP");
        return call.executeFunction(List.class, params);
    }

    @Override
    public List funcGetDocStatusList(Map<String, Object> params) {

        params.put("G_COMPANY_NO", 1);
        params.put("G_USER_NO", 1);
        params.put("P_LOAN_CATDTL_NO", (ParserUtils.getLong(params, "P_LOAN_CATDTL_NO") == null || ParserUtils.getLong(params, "P_LOAN_CATDTL_NO") == 0 ) ? null : ParserUtils.getLong(params, "P_LOAN_CATDTL_NO"));

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_HR1182_LOANDOC_STATUS");
        return call.executeFunction(List.class, params);
    }

    @Override
    public String subUnsubLoanReq(Map<String, Object> data) {

        Long LOANADVREQ_NO = ParserUtils.getLong(data, "P_LOANADVREQ_NO");
        Long SUBMIT_TO_PROCESS_FLAG = ParserUtils.getLong(data, "P_SUBMIT_TO_PROCESS_FLAG");
        Long LOAN_CATDTL_NO = ParserUtils.getLong(data, "P_LOAN_CATDTL_NO");
        Long COMPANY_NO = ParserUtils.getLong(data, "G_COMPANY_NO");
        Long USER_NO = ParserUtils.getLong(data, "G_USER_NO");

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withProcedureName("PS_HR1182_SUB_UNSUB_LOANREQ");
        SqlParameterSource in = new MapSqlParameterSource()
                .addValue("P_LOANADVREQ_NO", LOANADVREQ_NO, Types.BIGINT)
                .addValue("P_SUBMIT_TO_PROCESS_FLAG", SUBMIT_TO_PROCESS_FLAG, Types.BIGINT)
                .addValue("P_LOAN_CATDTL_NO", LOAN_CATDTL_NO, Types.BIGINT)
                .addValue("G_COMPANY_NO", COMPANY_NO, Types.BIGINT)
                .addValue("G_USER_NO", USER_NO, Types.BIGINT);

        Map<String, Object> message = call.execute(in);
        return ParserUtils.getString(message, "P_MESSAGE");

    }

    @Override
    public String appRpturlDynamic(Map<String, Object> data) {

//        data.put("P_SUBMENU_ID", null);
//        data.put("P_PARAMETERS", null);
//        data.put("P_DATASOURCE", null);
        data.putIfAbsent("P_OUTFILENAME", null);
        data.putIfAbsent("P_REPLOCALE", null);
        data.putIfAbsent("P_REPENCODING", null);
        data.putIfAbsent("P_REPTIMEZONE", null);
        data.putIfAbsent("P_PRINTISENABLED", null);
        data.putIfAbsent("P_PRINTPRINTERNAME", null);
        data.putIfAbsent("P_PRINTJOBNAME", null);
        data.putIfAbsent("P_PRINTPRINTERTRAY", null);
        data.putIfAbsent("P_PRINTCOPIES", null);
        data.putIfAbsent("P_PRINTDUPLEX", null);
        data.putIfAbsent("P_PRINTCOLLATE", null);
        data.putIfAbsent("P_SAVEISENABLED", null);
        data.putIfAbsent("P_SAVEFILENAME", null);
        data.putIfAbsent("P_RP_OUTPUT", null);
        data.putIfAbsent("P_DESTYPE", null);
        data.putIfAbsent("P_HOST_IP", null);
//        data.put("P_EMP_ID", null);
//        data.put("P_SUBMENU_TYPE", null);
//        data.put("G_COMPANY_NO", null);
//        data.put("G_USER_NO", null);

        SimpleJdbcCall call = new SimpleJdbcCall(jdb).withFunctionName("FG_SA_APP_RPTURL_DYNAMIC");

        String url = call.executeFunction(String.class, data);

        return url;
    }

}
