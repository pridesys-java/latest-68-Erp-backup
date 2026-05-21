/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.dto;

import com.pridesyserp.sa.jpa.entity.SaFileAttachLoc;
import java.util.Date;
import java.util.List;
import javax.persistence.Transient;

public class SaConfigurationsDto extends Model{
    
    //SaConfig
    public Long SA_CONFIG_NO;

    
    public String REALIPURL;
    
    
    public String APX_SERVER;

    
    public String REP_SERVER;

    
    public String DEF_REPORT_FORMAT;

    
    public Long OTHER_MAX_FILE_SIZE;

    
    
    public String EXT_TAB_DIR_LOC;
    
    
    public String EXT_TAB_DIR_PATH;

    
    public Long USER_DIGITAL_SIG;

    
    public String DIGITAL_SIG_FILE_PATH;

    
    public String EXCEL_PATH;

    
    
    public Long IMG_MAX_SIZE_KB;
    
    
    
    public String IMG_TYPE;
    
    
    public Long SHOW_COMPANY;
    
    
    public String LOG_SCHEMA_NAME;

    
    public Long LOCATION_FLAG;


    
    public Long ADVANCE_BILL_FLAG;

    
    
    public Long USER_WISE_BU_FLAG;
    
    
    
    public Long CS_OFFER_ITEM_FLAG; 
    
    
    public Long FOREIGN_SPELLOUT_FLAG;
    
    
    public Long CHECK_AUDIT_VALUE;

    
    public String REPORT_PATH;

    
    public String DOMAIN_NAME;

    
    public String LOCALIP_URL;

    
    
    public Long CHEQUE_SHOW_COMPANY;
    
    
    
    public String DEFAULT_PAGE_SIZE;
   
    
    public String DEFAULT_THEME;

    
    public String GOVT_LOGO;

    
    public Long LOGIN_OTP_FLAG;   
    
    
    public String EXT_TAB_DIR_LOC_NODE2;
    
    
    public String HELP_LINE;

    
    public String APEX_APP_ID;


    
    public String APEX_LANDING_PAGE_ID;

    
    
    public String APEX_REALIPURL;
    
    
    
    public String APEX_LOCALIPURL; 
    
    
    public Long APEX_LOCALIP_PORT;
    
    
    public Long APEX_REALIP_PORT;

    
    public String BI_REALIPURL;

    
    public String BI_LOCALIP_URL;

    
    public String APEX_WORKSPACE_ALIAS;

    
    
    public Long APEX_LOCALREALIP_FLAG;
    
    
    
    public String MSG_FILE_SERVER_URL;
   
    
    public String MSG_FILE_SERVER_PORT;

    
    public String MSG_ATT_FOLDER_NAME;

    
    public String MSG_GET_ATT_URL;   
    
    
    public String MSG_GET_ATT_PORT;
    
    
    public String MSG_GET_ATT_TOMCAT_ALIAS;

    
    public String JASPER_SERVER_URL;   
    
    
    public String HPDF_SERVER_URL;

    public String SS_DT_FMT;

    public Long SS_LOCAL_FONT_SIZE;

    public Long SS_DEFAULT_FONT_SIZE;

    public String SS_TIME_FMT;

    public String SS_LOCALCURRENCY_SYMBOL;

    public String SS_LOCALCURRENCY_NAME;

    public String SS_FOREIGNCURRENCY_NAME;   

    public String SS_FOREIGNCURRENCY_SYMBOL;

    public String SS_CURRENCY_FMT;

    public String SS_PATH_OTHER_ATTACHEDFILE;   
    
    public String SS_QTY_FORMAT;
    
    public String SS_LOCAL_FONT_NAME;

    public String SS_DEFAULT_FONT_NAME;   
    
   //Ap_config
    public Long AP_CONFIG_NO;

    public String AP_LOCAL_IP;
    
    public String AP_LOCAL_PORT;

    public String AP_LOCALREALIP_FLAG;
    
    public String AP_PATH;
    
    public String AP_PROTOCOL;

    public String AP_REAL_IP;
    
    public String AP_REAL_PORT;
    
    //SaFileAttachLoc
    
    public Long SA_FILE_ATTACH_NO;


    public Long SUBMENU_NO;
    
    
    public String FILE_LOC;

   
    public String DIRC;

   
    public Date EFFECTIVE_DATE;
    
    
    //BmMailServerEx
    
     public Long MAILSERVER_NO;


    public Long OG_NO;
    

    public String INCOMING_PROTOCOL;


    public String INCOMING_SERVER;


    public Long INCOMING_PORT;


    public String OUTGOING_PROTOCOL;

    

    public String OUTGOING_SERVER;
    

    public Long OUTGOING_PORT;

    
    public Long EX_MAIL_ALLOW;
     

    @Transient
    public List<SaFileAttachLoc> SaFileAttachLoc;
    
//    @Transient
//    public List<Ap_Config> SaApConfig;
    
 
    
}
