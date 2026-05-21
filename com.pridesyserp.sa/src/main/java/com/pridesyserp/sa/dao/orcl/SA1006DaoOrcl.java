/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sa.dao.SA1006Dao;
import com.pridesyserp.sa.dto.SaConfigurationsDto;
import com.pridesyserp.sa.jpa.entity.SaCustomAttr;
import com.pridesyserp.sa.jpa.entity.SaCustomAttrData;
import com.pridesyserp.sa.jpa.entity.SaFileAttachLoc;
import com.pridesyserp.sa.jpa.entity.SaReportFormat;
import com.pridesyserp.sa.jpa.entity.SaReportServer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SA1006DaoOrcl implements SA1006Dao {
    
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SA1006DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public SaConfigurationsDto updateSaConfig(SaConfigurationsDto data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("SA_CONFIG_NO" ,data.SA_CONFIG_NO);
        params.put("REALIPURL" ,data.REALIPURL);
        params.put("APX_SERVER" ,data.APX_SERVER);
        params.put("REP_SERVER" ,data.REP_SERVER);
        params.put("DEF_REPORT_FORMAT" ,data.DEF_REPORT_FORMAT);
        params.put("OTHER_MAX_FILE_SIZE" ,data.OTHER_MAX_FILE_SIZE);
        params.put("EXT_TAB_DIR_LOC" ,data.EXT_TAB_DIR_LOC);
        params.put("EXT_TAB_DIR_PATH" ,data.EXT_TAB_DIR_PATH);
        params.put("USER_DIGITAL_SIG" ,data.USER_DIGITAL_SIG);
        params.put("DIGITAL_SIG_FILE_PATH" ,data.DIGITAL_SIG_FILE_PATH);
        params.put("EXCEL_PATH" ,data.EXCEL_PATH);
        params.put("IMG_MAX_SIZE_KB" ,data.IMG_MAX_SIZE_KB);
        params.put("IMG_TYPE" ,data.IMG_TYPE);
        params.put("SHOW_COMPANY" ,data.SHOW_COMPANY);
        params.put("LOG_SCHEMA_NAME" ,data.LOG_SCHEMA_NAME);
        params.put("LOCATION_FLAG" ,data.LOCATION_FLAG);
        params.put("ADVANCE_BILL_FLAG" ,data.ADVANCE_BILL_FLAG);
        params.put("USER_WISE_BU_FLAG" ,data.USER_WISE_BU_FLAG);
        params.put("CS_OFFER_ITEM_FLAG" ,data.CS_OFFER_ITEM_FLAG);
        params.put("FOREIGN_SPELLOUT_FLAG" ,data.FOREIGN_SPELLOUT_FLAG);
        params.put("CHECK_AUDIT_VALUE" ,data.CHECK_AUDIT_VALUE);
        params.put("REPORT_PATH" ,data.REPORT_PATH);
        params.put("DOMAIN_NAME" ,data.DOMAIN_NAME);
        params.put("LOCALIP_URL" ,data.LOCALIP_URL);
        params.put("CHEQUE_SHOW_COMPANY" ,data.CHEQUE_SHOW_COMPANY);
        params.put("DEFAULT_PAGE_SIZE" ,data.DEFAULT_PAGE_SIZE);
        params.put("DEFAULT_THEME" ,data.DEFAULT_THEME);
        params.put("GOVT_LOGO" ,data.GOVT_LOGO);
        params.put("LOGIN_OTP_FLAG" ,data.LOGIN_OTP_FLAG);
        params.put("EXT_TAB_DIR_LOC_NODE2" ,data.EXT_TAB_DIR_LOC_NODE2);
        params.put("SS_MODIFIER" ,auth.getUserNo());
        params.put("SS_CREATOR" ,data.SS_CREATOR);
        params.put("SS_CREATED_ON" ,data.SS_CREATED_ON);
        params.put("HELP_LINE" ,data.HELP_LINE);
        params.put("APEX_APP_ID" ,data.APEX_APP_ID);
        params.put("APEX_LANDING_PAGE_ID" ,data.APEX_LANDING_PAGE_ID);
        params.put("APEX_REALIPURL" ,data.APEX_REALIPURL);
        params.put("APEX_LOCALIPURL" ,data.APEX_LOCALIPURL);
        params.put("APEX_LOCALIP_PORT" ,data.APEX_LOCALIP_PORT);
        params.put("APEX_REALIP_PORT" ,data.APEX_REALIP_PORT);
        params.put("BI_REALIPURL" ,data.BI_REALIPURL);
        params.put("BI_LOCALIP_URL" ,data.BI_LOCALIP_URL);
        params.put("APEX_WORKSPACE_ALIAS" ,data.APEX_WORKSPACE_ALIAS);
        params.put("APEX_LOCALREALIP_FLAG" ,data.APEX_LOCALREALIP_FLAG);
        params.put("MSG_FILE_SERVER_URL" ,data.MSG_FILE_SERVER_URL);
        params.put("MSG_FILE_SERVER_PORT" ,data.MSG_FILE_SERVER_PORT);
        params.put("MSG_ATT_FOLDER_NAME" ,data.MSG_ATT_FOLDER_NAME);
        params.put("MSG_GET_ATT_URL" ,data.MSG_GET_ATT_URL);
        params.put("MSG_GET_ATT_PORT" ,data.MSG_GET_ATT_PORT);
        params.put("MSG_GET_ATT_TOMCAT_ALIAS" ,data.MSG_GET_ATT_TOMCAT_ALIAS);
        params.put("JASPER_SERVER_URL" ,data.JASPER_SERVER_URL);
        params.put("HPDF_SERVER_URL" ,data.HPDF_SERVER_URL);
        
        params.put("SS_DT_FMT" ,data.SS_DT_FMT);
        params.put("SS_LOCAL_FONT_SIZE" ,data.SS_LOCAL_FONT_SIZE);
        params.put("SS_DEFAULT_FONT_SIZE" ,data.SS_DEFAULT_FONT_SIZE);
        params.put("SS_TIME_FMT" ,data.SS_TIME_FMT);
        params.put("SS_LOCALCURRENCY_SYMBOL" ,data.SS_LOCALCURRENCY_SYMBOL);
        params.put("SS_LOCALCURRENCY_NAME" ,data.SS_LOCALCURRENCY_NAME);
        params.put("SS_FOREIGNCURRENCY_NAME" ,data.SS_FOREIGNCURRENCY_NAME);
        params.put("SS_FOREIGNCURRENCY_SYMBOL" ,data.SS_FOREIGNCURRENCY_SYMBOL);
        params.put("SS_CURRENCY_FMT" ,data.SS_CURRENCY_FMT);
        params.put("SS_PATH_OTHER_ATTACHEDFILE" ,data.SS_PATH_OTHER_ATTACHEDFILE);
        params.put("SS_QTY_FORMAT" ,data.SS_QTY_FORMAT);
        params.put("SS_LOCAL_FONT_NAME" ,data.SS_LOCAL_FONT_NAME);
        params.put("SS_DEFAULT_FONT_NAME" ,data.SS_DEFAULT_FONT_NAME);
        
//        params.put("AP_CONFIG_NO" ,data.AP_CONFIG_NO);
//        params.put("AP_LOCAL_IP" ,data.AP_LOCAL_IP);
//        params.put("AP_LOCAL_PORT" ,data.AP_LOCAL_PORT);
//        params.put("AP_LOCALREALIP_FLAG" ,data.AP_LOCALREALIP_FLAG);
//        params.put("AP_PATH" ,data.AP_PATH);
//        params.put("AP_PROTOCOL" ,data.AP_PROTOCOL);
//        params.put("AP_REAL_IP" ,data.AP_REAL_IP);
//        params.put("AP_REAL_PORT" ,data.AP_REAL_PORT);
        
        
        params.put("MAILSERVER_NO" ,data.MAILSERVER_NO);
        params.put("OG_NO" ,data.OG_NO);
        params.put("INCOMING_PROTOCOL" ,data.INCOMING_PROTOCOL);
        params.put("INCOMING_SERVER" ,data.INCOMING_SERVER);
        params.put("INCOMING_PORT" ,data.INCOMING_PORT);
        params.put("OUTGOING_PROTOCOL" ,data.OUTGOING_PROTOCOL);
        params.put("OUTGOING_SERVER" ,data.OUTGOING_SERVER);
        params.put("OUTGOING_PORT" ,data.OUTGOING_PORT);
        params.put("EX_MAIL_ALLOW" ,data.EX_MAIL_ALLOW);
        
        StringBuilder sqldtl = new StringBuilder();
        StringBuilder sqldtl2 = new StringBuilder();
    //    StringBuilder sqldtl3 = new StringBuilder();
        
        sqldtl.append("UPDATE BMS.SA_CONFIG " +
                        " SET    REALIPURL                = :REALIPURL, " +
                        "       APX_SERVER                = :APX_SERVER, " +
                        "       REP_SERVER                = :REP_SERVER, " +
                        "       DEF_REPORT_FORMAT         = :DEF_REPORT_FORMAT, " +
                        "       OTHER_MAX_FILE_SIZE       = :OTHER_MAX_FILE_SIZE, " +
                        "       EXT_TAB_DIR_LOC           = :EXT_TAB_DIR_LOC, " +
                        "       EXT_TAB_DIR_PATH          = :EXT_TAB_DIR_PATH, " +
                        "       USER_DIGITAL_SIG          = :USER_DIGITAL_SIG, " +
                        "       DIGITAL_SIG_FILE_PATH     = :DIGITAL_SIG_FILE_PATH, " +
                        "       EXCEL_PATH                = :EXCEL_PATH, " +
                        "       IMG_MAX_SIZE_KB           = :IMG_MAX_SIZE_KB, " +
                        "       IMG_TYPE                  = :IMG_TYPE, " +
                        "       SHOW_COMPANY              = :SHOW_COMPANY, " +
                        "       LOG_SCHEMA_NAME           = :LOG_SCHEMA_NAME, " +
                        "       LOCATION_FLAG             = :LOCATION_FLAG, " +
                        "       ADVANCE_BILL_FLAG         = :ADVANCE_BILL_FLAG, " +
                        "       USER_WISE_BU_FLAG         = :USER_WISE_BU_FLAG, " +
                        "       CS_OFFER_ITEM_FLAG        = :CS_OFFER_ITEM_FLAG, " +
                        "       FOREIGN_SPELLOUT_FLAG     = :FOREIGN_SPELLOUT_FLAG, " +
                        "       CHECK_AUDIT_VALUE         = :CHECK_AUDIT_VALUE, " +
                        "       REPORT_PATH               = :REPORT_PATH, " +
                        "       DOMAIN_NAME               = :DOMAIN_NAME, " +
                        "       LOCALIP_URL               = :LOCALIP_URL, " +
                        "       CHEQUE_SHOW_COMPANY       = :CHEQUE_SHOW_COMPANY, " +
                        "       DEFAULT_PAGE_SIZE         = :DEFAULT_PAGE_SIZE, " +
                        "       DEFAULT_THEME             = :DEFAULT_THEME, " +
                        "       GOVT_LOGO                 = :GOVT_LOGO, " +
                        "       LOGIN_OTP_FLAG            = :LOGIN_OTP_FLAG, " +
                        "       EXT_TAB_DIR_LOC_NODE2     = :EXT_TAB_DIR_LOC_NODE2, " +
                        "       SS_CREATOR                = :SS_CREATOR, " +
                        "       SS_MODIFIER               = :SS_MODIFIER, " +
                        "       SS_MODIFIED_ON            = TO_CHAR(SYSDATE,'DD-MON-RRRR  HH24:MI:SS'), " +
                        "       HELP_LINE                 = :HELP_LINE, " +
                        "       APEX_APP_ID               = :APEX_APP_ID, " +
                        "       APEX_LANDING_PAGE_ID      = :APEX_LANDING_PAGE_ID, " +
                        "       APEX_REALIPURL            = :APEX_REALIPURL, " +
                        "       APEX_LOCALIPURL           = :APEX_LOCALIPURL, " +
                        "       APEX_LOCALIP_PORT         = :APEX_LOCALIP_PORT, " +
                        "       APEX_REALIP_PORT          = :APEX_REALIP_PORT, " +
                        "       BI_REALIPURL              = :BI_REALIPURL, " +
                        "       BI_LOCALIP_URL            = :BI_LOCALIP_URL, " +
                        "       APEX_WORKSPACE_ALIAS      = :APEX_WORKSPACE_ALIAS, " +
                        "       APEX_LOCALREALIP_FLAG     = :APEX_LOCALREALIP_FLAG, " +
                        "       MSG_FILE_SERVER_URL       = :MSG_FILE_SERVER_URL, " +
                        "       MSG_FILE_SERVER_PORT      = :MSG_FILE_SERVER_PORT, " +
                        "       MSG_ATT_FOLDER_NAME       = :MSG_ATT_FOLDER_NAME, " +
                        "       MSG_GET_ATT_URL           = :MSG_GET_ATT_URL, " +
                        "       MSG_GET_ATT_PORT          = :MSG_GET_ATT_PORT, " +
                        "       SS_DT_FMT                 = :SS_DT_FMT, " +
                        "       SS_LOCAL_FONT_SIZE        = :SS_LOCAL_FONT_SIZE, " +
                        "       SS_DEFAULT_FONT_SIZE      = :SS_DEFAULT_FONT_SIZE, " +
                        "       SS_TIME_FMT               = :SS_TIME_FMT, " +
                        "       SS_LOCALCURRENCY_NAME     = :SS_LOCALCURRENCY_NAME, " +
                        "       SS_FOREIGNCURRENCY_NAME   = :SS_FOREIGNCURRENCY_NAME, " +
                        "       SS_FOREIGNCURRENCY_SYMBOL = :SS_FOREIGNCURRENCY_SYMBOL, " +
                        "       SS_CURRENCY_FMT           = :SS_CURRENCY_FMT, " +
                        "       SS_PATH_OTHER_ATTACHEDFILE= :SS_PATH_OTHER_ATTACHEDFILE, " +
                        "       SS_QTY_FORMAT             = :SS_QTY_FORMAT, " +
                        "       SS_LOCAL_FONT_NAME        = :SS_LOCAL_FONT_NAME, " +
                        "       SS_DEFAULT_FONT_NAME      = :SS_DEFAULT_FONT_NAME, " +
                        "       MSG_GET_ATT_TOMCAT_ALIAS  = :MSG_GET_ATT_TOMCAT_ALIAS, " +
                        "       JASPER_SERVER_URL         = :JASPER_SERVER_URL, " +
                        "       HPDF_SERVER_URL           = :HPDF_SERVER_URL " +
                        "       WHERE  SA_CONFIG_NO       = :SA_CONFIG_NO " );
             db.update(sqldtl.toString(), params);
             
             
             sqldtl2.append("UPDATE BMS.BM_MAILSERVER_EX " +
                        " SET    OG_NO                    = :OG_NO, " +
                        "       INCOMING_PROTOCOL         = :INCOMING_PROTOCOL, " +
                        "       SS_MODIFIER               = :SS_MODIFIER, " +
                        "       SS_MODIFIED_ON            = TO_CHAR(SYSDATE,'DD-MON-RRRR  HH24:MI:SS'), " +
                        "       INCOMING_SERVER           = :INCOMING_SERVER, " +
                        "       INCOMING_PORT             = :INCOMING_PORT, " +
                        "       OUTGOING_PROTOCOL         = :OUTGOING_PROTOCOL, " +
                        "       OUTGOING_SERVER           = :OUTGOING_SERVER, " +
                        "       OUTGOING_PORT             = :OUTGOING_PORT, " +
                        "       EX_MAIL_ALLOW             = :EX_MAIL_ALLOW " +
                        " WHERE  MAILSERVER_NO            = :MAILSERVER_NO " );
             db.update(sqldtl2.toString(), params);
             
//              sqldtl3.append("UPDATE BMS.AP_CONFIG " +
//                        " SET    AP_LOCAL_IP             = :AP_LOCAL_IP, " +
//                        "        AP_LOCAL_PORT           = :AP_LOCAL_PORT, " +
//                        "        SS_MODIFIER             = :SS_MODIFIER, " +
//                        "        SS_MODIFIED_ON          = TO_CHAR(SYSDATE,'DD-MON-RRRR  HH24:MI:SS'), " +
//                        "        AP_LOCALREALIP_FLAG     = :AP_LOCALREALIP_FLAG, " +
//                        "        AP_PATH                 = :AP_PATH, " +
//                        "        AP_PROTOCOL             = :AP_PROTOCOL, " +
//                        "        AP_REAL_IP              = :AP_REAL_IP, " +
//                        "        AP_REAL_PORT            = :AP_REAL_PORT, " +
//                        " WHERE  AP_CONFIG_NO            = :AP_CONFIG_NO " );
//             db.update(sqldtl3.toString(), params);
             
        return data;
    
    }
    
    
    @Override
    public SaFileAttachLoc updateSaFileAttachLoc(SaFileAttachLoc data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("SA_FILE_ATTACH_NO" ,data.SA_FILE_ATTACH_NO);
        params.put("SUBMENU_NO" ,data.SUBMENU_NO);
        params.put("SS_MODIFIER" ,auth.getUserNo());
        params.put("FILE_LOC" ,data.FILE_LOC);
        params.put("DIRC" ,data.DIRC);
        params.put("EFFECTIVE_DATE" ,data.EFFECTIVE_DATE);
        params.put("COMPANY_NO" ,data.COMPANY_NO);
        String sqldtl = " UPDATE SA_FILEATTACH_LOC SET  "
                + "         SUBMENU_NO    =:SUBMENU_NO, "
                + "         SS_MODIFIER   =:SS_MODIFIER, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), "
                + "         FILE_LOC      =:FILE_LOC, "
                + "         DIRC          =:DIRC, "
                + "         COMPANY_NO    =:COMPANY_NO, "
                + "         EFFECTIVE_DATE=:EFFECTIVE_DATE "
                + " WHERE SA_FILE_ATTACH_NO=:SA_FILE_ATTACH_NO ";
            db.update(sqldtl, params);
        return  data;
    
    }
    
    @Override
    public boolean deleteSaReportServer(SaReportServer data){
        Map<String,Object> params = new HashMap<>();
        params.put("SL_NO", data.SL_NO);
        params.put("COMPANY_NO", data.COMPANY_NO);
        String sqlMst = "DELETE FROM SA_REPORT_SERVER WHERE SL_NO=:SL_NO AND COMPANY_NO=:COMPANY_NO";
        try {
        db.update(sqlMst, params);
        } catch (Exception e){
            return false;
        }
        return true;
    };
    
    @Override
    public List<SaReportServer> saveSaReportServer(SaReportServer data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("SERVER_NAME",data.SERVER_NAME);
        params.put("SL_NO",data.SL_NO);
        params.put("ACTIVE_STATUS",data.ACTIVE_STATUS);
        params.put("SS_CREATOR",auth.getUserNo());
        params.put("COMPANY_NO",auth.getCompanyNo());
        params.put("DEFAULT_FLAG",data.DEFAULT_FLAG);
        String sqldtl = " INSERT INTO SA_REPORT_SERVER (SERVER_NAME, SL_NO, SS_CREATOR, COMPANY_NO, ACTIVE_STATUS, DEFAULT_FLAG)"
                + " VALUES (:SERVER_NAME, :SL_NO, :SS_CREATOR, :COMPANY_NO, :ACTIVE_STATUS, :DEFAULT_FLAG) ";
       
        db.update(sqldtl, params);
        return (List<SaReportServer>) data;
    };
    
    @Override
    public List<SaReportServer> updateSaReportServer(SaReportServer data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("SL_NO",data.SL_NO);
        params.put("SERVER_NAME",data.SERVER_NAME);
        params.put("ACTIVE_STATUS",data.ACTIVE_STATUS);
        params.put("SS_CREATOR",data.SS_CREATOR);
        params.put("SS_MODIFIER" ,auth.getUserNo());
        params.put("COMPANY_NO",data.COMPANY_NO);
        params.put("DEFAULT_FLAG",data.DEFAULT_FLAG);
        String sqldtl = " UPDATE SA_REPORT_SERVER SET  "
                + "         SERVER_NAME=:SERVER_NAME, "
                + "         SS_CREATOR=:SS_CREATOR, "
                + "         SS_MODIFIER=:SS_MODIFIER, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), "
                + "         ACTIVE_STATUS=:ACTIVE_STATUS, "
                + "         DEFAULT_FLAG=:DEFAULT_FLAG "
                + "       WHERE SL_NO=:SL_NO AND COMPANY_NO=:COMPANY_NO";
            db.update(sqldtl, params);
        return (List<SaReportServer>) data;
    
    }
    
    @Override
    public boolean deleteSaReportFormat(SaReportFormat data){
        Map<String,Object> params = new HashMap<>();
        params.put("SL_NO", data.SL_NO);
        params.put("COMPANY_NO", data.COMPANY_NO);
        String sqlMst = "DELETE FROM SA_REPORT_FORMAT WHERE SL_NO=:SL_NO AND COMPANY_NO=:COMPANY_NO";
        try {
        db.update(sqlMst, params);
        } catch (Exception e){
            return false;
        }
        return true;
    };
    
    
    @Override
    public List<SaReportFormat> saveSaReportFormat(SaReportFormat data){
        
        Map<String,Object> params = new HashMap<>();
        
        params.put("SL_NO",data.SL_NO);
        params.put("FORMAT_NAME",data.FORMAT_NAME);
        params.put("FORMAT_SHORT_NAME",data.FORMAT_SHORT_NAME);
        params.put("SS_CREATOR",auth.getUserNo());
        params.put("COMPANY_NO",auth.getCompanyNo());
        params.put("ACTIVE_STATUS",data.ACTIVE_STATUS);
        params.put("DEFAULT_FLAG",data.DEFAULT_FLAG);
        String sqldtl = " INSERT INTO SA_REPORT_FORMAT (SL_NO, FORMAT_NAME, SS_CREATOR, COMPANY_NO, FORMAT_SHORT_NAME, ACTIVE_STATUS, DEFAULT_FLAG)"
                + " VALUES (:SL_NO, :FORMAT_NAME, :SS_CREATOR, :COMPANY_NO, :FORMAT_SHORT_NAME, :ACTIVE_STATUS, :DEFAULT_FLAG) ";
       
        db.update(sqldtl, params);
        return (List<SaReportFormat>) data;
    };
    
    @Override
    public List<SaReportFormat> updateSaReportFormat(SaReportFormat data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("FORMAT_NAME",data.FORMAT_NAME);
        params.put("FORMAT_SHORT_NAME",data.FORMAT_SHORT_NAME);
        params.put("SS_CREATOR",data.SS_CREATOR);
        params.put("SS_MODIFIER" ,auth.getUserNo());
        params.put("COMPANY_NO",data.COMPANY_NO);
        params.put("ACTIVE_STATUS",data.ACTIVE_STATUS);
        params.put("DEFAULT_FLAG",data.DEFAULT_FLAG);
        String sqldtl = " UPDATE SA_REPORT_FORMAT SET  "
                + "         FORMAT_NAME=:FORMAT_NAME, "
                + "         SS_CREATOR=:SS_CREATOR, "
                + "         SS_MODIFIER=:SS_MODIFIER, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), "
                + "         FORMAT_SHORT_NAME=:FORMAT_SHORT_NAME, "
                + "         ACTIVE_STATUS=:ACTIVE_STATUS, "
                + "         DEFAULT_FLAG=:DEFAULT_FLAG "
                + "       WHERE SL_NO=:SL_NO AND COMPANY_NO=:COMPANY_NO";
            db.update(sqldtl, params);
        return (List<SaReportFormat>) data;
    
    }
    
    @Override
    public boolean updateSaCustomAttr(SaCustomAttr data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("ATTR_NO",data.ATTR_NO);
        params.put("REQUIRED_FLAG",data.REQUIRED_FLAG);
        params.put("ARRAY_FLAG",data.ARRAY_FLAG);
        params.put("SS_CREATOR",data.SS_CREATOR);
        params.put("SS_MODIFIER" ,auth.getUserNo());
        params.put("COMPANY_NO",data.COMPANY_NO);
        params.put("ACTIVE_STAT",data.ACTIVE_STAT);
        params.put("DESCRIPTION",data.DESCRIPTION);
        params.put("TABLE_NAME",data.TABLE_NAME);
        params.put("COLUMN_NAME",data.COLUMN_NAME);
        params.put("DISPLAY_NAME",data.DISPLAY_NAME);
        params.put("DATA_TYPE_NO",data.DATA_TYPE_NO);
        params.put("DEFAULT_VALUE",data.DEFAULT_VALUE);
        params.put("ARRAY_LIST",data.ARRAY_LIST);
        params.put("ALL_COMPANY_FLAG",data.ALL_COMPANY_FLAG);
        params.put("TECHNICAL_DESCRIPTION",data.TECHNICAL_DESCRIPTION);
        
        String sqldtl = " UPDATE SA_CUSTOM_ATTR SET  "
                + "         REQUIRED_FLAG=:REQUIRED_FLAG, "
                + "         SS_CREATOR=:SS_CREATOR, "
                + "         SS_MODIFIER=:SS_MODIFIER, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), "
                + "         COMPANY_NO=:COMPANY_NO, "
                + "         ARRAY_FLAG=:ARRAY_FLAG, "              
                + "         DESCRIPTION=:DESCRIPTION, "
                + "         TABLE_NAME=:TABLE_NAME, "
                + "         COLUMN_NAME=:COLUMN_NAME, "
                + "         DISPLAY_NAME=:DISPLAY_NAME, "
                + "         DATA_TYPE_NO=:DATA_TYPE_NO, "
                + "         DEFAULT_VALUE=:DEFAULT_VALUE, "
                + "         ARRAY_LIST=:ARRAY_LIST, "
                + "         ALL_COMPANY_FLAG=:ALL_COMPANY_FLAG, "
                + "         TECHNICAL_DESCRIPTION=:TECHNICAL_DESCRIPTION, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), "
                + "         ARRAY_FLAG=:ARRAY_FLAG, "
                + "         COMPANY_NO=:COMPANY_NO, "

                + "         ACTIVE_STAT=:ACTIVE_STAT "
                + "       WHERE ATTR_NO=:ATTR_NO ";
            db.update(sqldtl, params);
        return true;
    
    }
    
    @Override
    public boolean updateSaCustomAttrData(SaCustomAttrData data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("ATTR_NO",data.ATTR_NO);
        params.put("ATTR_DATA_NO",data.ATTR_DATA_NO);
        params.put("DATA_ROW_ID",data.DATA_ROW_ID);
        params.put("DATA_VALUE",data.DATA_VALUE);
        params.put("SS_CREATOR",data.SS_CREATOR);
        params.put("SS_MODIFIER" ,auth.getUserNo());
        params.put("COMPANY_NO",data.COMPANY_NO);
        params.put("ACTIVE_STAT",data.ACTIVE_STAT);
        String sqldtl = " UPDATE SA_CUSTOM_ATTR_DATA SET  "
                + "         ATTR_NO=:ATTR_NO, "
                + "         SS_CREATOR=:SS_CREATOR, "
                + "         SS_MODIFIER=:SS_MODIFIER, "
                + "         SS_MODIFIED_ON=TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), "
                + "         DATA_ROW_ID=:DATA_ROW_ID, "
                + "         COMPANY_NO=:COMPANY_NO, "
                + "         DATA_VALUE=:DATA_VALUE, "
                + "         ACTIVE_STAT=:ACTIVE_STAT "
                + "       WHERE ATTR_DATA_NO=:ATTR_DATA_NO ";

            db.update(sqldtl, params);
        return true;
    
    }
    
}
