package com.pridesyserp.bi.dto;


import javax.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

/**
 * @author khiru
 */
@Component
public class SessionInfo {

    public String SESSION_NO;
    public String SID;
    public String SERIAL;
    public String DB_USER_NAME;
    public String PREV_SQL_ID;
    public String PROGRAM;
    public String SCHEMA_NAME;
    public String SERVER;
    public String USER_NO;
    public String COMPANY_NO;
    public String CLIENT_IP;
    public String PC_USER_NAME;
    public String HOST;
    public String OS;
    public String TIME_ZONE;
    public String REGION;
    public String STATUS;
    public String APP_OS_NAME;
    public String PC_NAME;
    public String LOGIN_USER_NAME;
    public String LOGIN_PASSWORD;

    public SessionInfo() {
        SESSION_NO = "";
        SID = "";
        SERIAL = "";
        DB_USER_NAME = "";
        PREV_SQL_ID = "";
        PROGRAM = "";
        SCHEMA_NAME = "";
        SERVER = "";
        USER_NO = "";
        COMPANY_NO = "";
        CLIENT_IP = "";
        PC_USER_NAME = "";
        HOST = "";
        OS = "";
        TIME_ZONE = "";
        REGION = "";
        STATUS = "";
        APP_OS_NAME = "";
        PC_NAME = "";
        LOGIN_USER_NAME = "";
        LOGIN_PASSWORD = "";
    }

    public static Long getSessionCompanyNo(HttpServletRequest request) {
        return Long.parseLong(String.valueOf(request.getAttribute("SESSION_COMPANY_NO")));
    }

    public static Long getSessionUserNo(HttpServletRequest request) {
        return Long.parseLong(String.valueOf(request.getAttribute("SESSION_USER_NO")));
    }

    public static Long getSessionNo(HttpServletRequest request) {
        return Long.parseLong(String.valueOf(request.getAttribute("SESSION_NO")));
    }
}
