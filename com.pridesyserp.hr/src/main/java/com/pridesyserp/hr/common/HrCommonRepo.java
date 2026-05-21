/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.hr.common;

import com.pridesyserp.hr.jpa.entity.HrPensionApproval;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository(value = "hrCommonRepo")
public class HrCommonRepo {

    @Autowired
    private NamedParameterJdbcTemplate db;

    public List getHrTypes(Long USER_NO, Long COMPANY_NO) {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT DTL_NAME , LOOKUPDTL_NO  ");
        sql.append("   FROM SA_LOOKUPDTL ");
        sql.append("  WHERE LOOKUP_NO = 1014 AND ACTIVE_STAT = 1 ");
        sql.append("        AND ((LOOKUPDTL_NO,:COMPANY_NO) IN ");
        sql.append("    (SELECT PRIV_NO, COMPANY_NO ");
        sql.append("       FROM SA_GRANTSEARCHPRIV ");
        sql.append("      WHERE USER_NO = :USER_NO) ");
        sql.append(" OR :USER_NO NOT IN ");
        sql.append("       (SELECT USER_NO FROM SA_GRANTSEARCHPRIV)) ");
        Map<String, Object> params = new HashMap<>();
        params.put("USER_NO", USER_NO);
        params.put("COMPANY_NO", COMPANY_NO);
        return db.queryForList(sql.toString(), params);
        //get-hr-types //FG_HR_COMM_HR_TYPE
    }

    public List getJobTypes() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT DTL_NAME  ,LOOKUPDTL_NO  FROM SA_LOOKUPDTL WHERE LOOKUP_NO = 1015 ");
        Map<String, Object> params = new HashMap<>();
        return db.queryForList(sql.toString(), params);
        //get-job-types  //FG_HR_COMM_LOOKUPDTL (P_LOOKUP_NO    1015,
    }

    public List getEmployeeType() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT DTL_NAME , LOOKUPDTL_NO  FROM SA_LOOKUPDTL WHERE LOOKUP_NO = 1007 ");
        Map<String, Object> params = new HashMap<>();
        return db.queryForList(sql.toString(), params);

        //get-employee-types //FG_HR_COMM_LOOKUPDTL (P_LOOKUP_NO    1007,
    }

    public List getJobTitles() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT J.JOBTITLE_NO, J.JOBTITLE  FROM HR_JOBTITLE J WHERE NVL (J.ACTIVE_STAT, 1) = 1 ");
        Map<String, Object> params = new HashMap<>();
        return db.queryForList(sql.toString(), params);

        //get-job-locations //FG_HR_COMM_JOBTITLE
    }

    public List getBusinessUnits() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT DISTINCT BU_NO, BU_NAME,BU_NO_ALL FROM HR_EMP_V ");
        Map<String, Object> params = new HashMap<>();
        return db.queryForList(sql.toString(), params);

        //get-business-units  //FG_HR_COMM_BU_LIST_NAME
    }

    public List getElements() {
        StringBuilder sql = new StringBuilder();
        sql.append("  SELECT ELEMENT_NO, ELEMENT_NAME || ' (' || ELEMENT_ID || ')' ELEMENT ");
        sql.append("  FROM HR_ELEMENT E WHERE NVL (E.ACTIVE, 1) = 1 ");
        sql.append("  ORDER BY UPPER (ELEMENT_NAME) ");
        Map<String, Object> params = new HashMap<>();
        return db.queryForList(sql.toString(), params);
        //get-elements //FG_HR1017_ELEMENT_LIST
    }

    public List getFSTypes() {
        StringBuilder sql = new StringBuilder();
        sql.append("  SELECT FS_NO, FS_NAME FROM HR_FSTYPE ORDER BY FS_NO ");
        Map<String, Object> params = new HashMap<>();
        return db.queryForList(sql.toString(), params);

        //get-f-s-types//FG_HR_COMM_FSTYPE
    }

    public List getJobLocations() {
        StringBuilder sql = new StringBuilder();
        sql.append("  SELECT H.JOBLOC_NO, H.JOBLOC_NAME  FROM HR_JOBLOCATION H ");
        Map<String, Object> params = new HashMap<>();
        return db.queryForList(sql.toString(), params);
        //get-job-locations  //FG_HR_COMM_JOB_LOCATION
    }

    public List getCompanies(Long USER_NO) {
        StringBuilder sql = new StringBuilder();
        sql.append("  SELECT  V.COMPANY_NAME, V.COMPANY_NO  ");
        sql.append("  FROM SA_GRANTCOMPANY_V V ");
        sql.append("  WHERE USER_NO = :USER_NO ");
        sql.append("  ORDER BY V.COMPANY_NO ASC ");
        Map<String, Object> params = new HashMap<>();
        params.put("USER_NO", USER_NO);
        return db.queryForList(sql.toString(), params);
    }

    public List getAllEmployeesShort(Byte activeState) {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT E.EMP_NO, E.EMP_NAME_ID ");
        sql.append("     FROM HR_EMP_V E ");
        sql.append("    WHERE NVL (E.ACTIVE_STAT, 1) =  ");
        sql.append("             NVL (:ACTIVE_STAT, ");
        sql.append("                  NVL (E.ACTIVE_STAT, 1)) ");
        sql.append(" ORDER BY UPPER (EMP_NAME_ID) ");
        Map<String, Object> params = new HashMap<>();
        params.put("ACTIVE_STAT", activeState);
        return db.queryForList(sql.toString(), params);
        //get-all-employees-short  //FG_HR10017_EMP_LIST (/P_ACTIVE_STAT    NUMBER,
    }

    public List getAllLines(Long companyNo) {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT L.LINE_NO, ");
        sql.append("        L.LINE_NAME, ");
        sql.append("        L.FLOOR_NO, ");
        sql.append("        L.REMARKS, ");
        sql.append("        C.COMPANY_NO, ");
        sql.append("        C.COMPANY_NAME ");
        sql.append("   FROM HR_LINE L, SA_COMPANY_V C ");
        sql.append("  WHERE L.UNIT_ID = C.COMPANY_NO ");
        sql.append("        AND C.COMPANY_NO = NVL (:COMPANY_NO, C.COMPANY_NO) ");
        Map<String, Object> params = new HashMap<>();
        params.put("COMPANY_NO", companyNo);
        return db.queryForList(sql.toString(), params);

        //get-all-lines  //FG_HR_COMM_LINELIST (P_COMPANY_NO    NUMBER,
    }

    public List<HrPensionApproval> getAllPensionApprovalTemplate() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT ASTD.EMP_NO, "
                + "        ASTD.STATUS_NO, "
                + "        ASTD.TASK_NAME STATUS_NAME, "
                + "        AST.APPSET_TEMPLATE_NO, "
                + "        ASTD.MENDATORY_FLAG, "
                + "        AST.APP_PROCESSTYPE_NO, "
                + "        ASTD.JOBTITLE, "
                + "        ASTD.BU_NAME "
                + "    FROM HR_APPSET_TEMPLATE AST, HR_APPSET_TEMPLATEDTL ASTD, SA_LOOKUPDTL L "
                + "   WHERE     AST.APPSET_TEMPLATE_NO = ASTD.APPSET_TEMPLATE_NO "
                + "         AND AST.APP_PROCESSTYPE_NO = L.LOOKUPDTL_NO "
                + "         AND L.LOOKUP_NO = 5081 "
                + " ORDER BY L.LOOKUPDTL_NO ASC, ASTD.STATUS_NO ");
        Map<String, Object> params = new HashMap<>();

//        return db.queryForList(sql.toString(), params);
        try {
            return db.query(sql.toString(), new RowMapper<HrPensionApproval>() {
                @Override
                public HrPensionApproval mapRow(ResultSet rs, int rownumber) throws SQLException {
                    HrPensionApproval e = new HrPensionApproval();
                    e.EMP_NO = rs.getLong(1);
                    e.STATUS_NO = rs.getLong(2);
                    e.STATUS_NAME = rs.getString(3);
                    e.APPSET_TEMPLATE_NO = rs.getLong(4);
                    e.MENDATORY_FLAG = rs.getLong(5);
                    e.APP_PROCESSTYPE_NO = rs.getLong(6);
                    e.JOBTITLE = rs.getString(7);
                    e.BU_NAME = rs.getString(8);

                    return e;
                }
            });
        } catch (Exception e) {

        }
        return null;
//        return db.query(sql.toString(), params,HrPensionApproval.class);
        //get-hr-types //FG_HR_COMM_HR_TYPE
    }

    public List<HrPensionApproval> getAllPensionApprovalTemplate(Map<String, Object> params) {
        StringBuilder sql = new StringBuilder();
        sql.append( " SELECT EMP_NO,   " +
                    "        STATUS_NO,   " +
                    "        STATUS_NAME,   " +
                    "        APPSET_TEMPLATE_NO,   " +
                    "        MENDATORY_FLAG,   " +
                    "        APP_PROCESSTYPE_NO,   " +
                    "        JOBTITLE,   " +
                    "        BU_NAME   " +
                    "        FROM (  SELECT ASTD.EMP_NO,   " +
                    "        ASTD.STATUS_NO,   " +
                    "        ASTD.TASK_NAME STATUS_NAME,   " +
                    "        AST.APPSET_TEMPLATE_NO,   " +
                    "        ASTD.MENDATORY_FLAG,   " +
                    "        AST.APP_PROCESSTYPE_NO,   " +
                    "        ASTD.JOBTITLE,   " +
                    "        ASTD.BU_NAME   " +
                    "      FROM HR_APPSET_TEMPLATE AST, HR_APPSET_TEMPLATEDTL ASTD, SA_LOOKUPDTL L   " +
                    "     WHERE     AST.APPSET_TEMPLATE_NO = ASTD.APPSET_TEMPLATE_NO   " +
                    "           AND AST.APP_PROCESSTYPE_NO = L.LOOKUPDTL_NO   " +
                    "           AND L.LOOKUP_NO = 5081   " +
                    "           AND L.LOOKUPDTL_NO NOT IN (5081000002)  " +
                    "   UNION ALL " +
                    "    " +
                    "   (SELECT HOD_EMP_NO EMP_NO, " +
                    "          1 AS STATUS_NO, " +
                    "          '' AS STATUS_NAME, " +
                    "          AST.APPSET_TEMPLATE_NO, " +
                    "          1 AS MENDATORY_FLAG, " +
                    "          5081000002 APP_PROCESSTYPE_NO, " +
                    "          BU.HOD_jobtitle JOBTITLE, " +
                    "          BU.HOD_DEPARTMENT BU_NAME " +
                    "          FROM (SELECT * FROM HR_APPSET_TEMPLATE AST WHERE AST.APP_PROCESSTYPE_NO = 5081000002) AST, " +
                    "  ( SELECT B.BU_NO           HOD_BU_NO, " +
                    "                       B.EMP_NO          HOD_EMP_NO, " +
                    "                       H.emp_name_id     HOD_emp_name_id, " +
                    "                       H.jobtitle        HOD_jobtitle, " +
                    "                       H.BU_NAME      HOD_DEPARTMENT " +
                    "                  FROM HR_BUDTL B, hr_emp_v H , HR_EMP E " +
                    "                 WHERE B.EMP_NO = H.EMP_NO  " +
                    "                 AND B.BU_NO  = E.BU_NO "+ 
                    "                 AND E.EMP_NO = :empNo  " +
                    "                 AND B.IN_CHARGE_TYPE = 1047000004 " +
                    "                 AND NVL(B.ACTIVE_STAT,0) = 1) BU) " +
                    "                 ) " +
                    "   ORDER BY APP_PROCESSTYPE_NO ASC, STATUS_NO");

//        return db.queryForList(sql.toString(), params);

        List<HrPensionApproval> list = new ArrayList<>();
        try {
            list = db.query(sql.toString(),params, new RowMapper<HrPensionApproval>() {
                @Override
                public HrPensionApproval mapRow(ResultSet rs, int rownumber) throws SQLException {
                    HrPensionApproval e = new HrPensionApproval();
                    e.EMP_NO = rs.getLong(1);
                    e.STATUS_NO = rs.getLong(2);
                    e.STATUS_NAME = rs.getString(3);
                    e.APPSET_TEMPLATE_NO = rs.getLong(4);
                    e.MENDATORY_FLAG = rs.getLong(5);
                    e.APP_PROCESSTYPE_NO = rs.getLong(6);
                    e.JOBTITLE = rs.getString(7);
                    e.BU_NAME = rs.getString(8);

                    return e;
                }
            });
        } catch (Exception e) {
            System.out.println(e.getMessage().toString());
        } 
        return list;
        //get-hr-types //FG_HR_COMM_HR_TYPE
    }

}
