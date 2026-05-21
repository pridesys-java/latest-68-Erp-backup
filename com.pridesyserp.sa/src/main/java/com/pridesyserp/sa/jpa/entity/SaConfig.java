/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SA_CONFIG")
public class SaConfig extends Model {
    
    @Id
    @Column(updatable = false)
    public Long SA_CONFIG_NO;

    @Column
    public String REALIPURL;
    
    @Column
    public String APX_SERVER;

    @Column
    public String REP_SERVER;

    @Column
    public String DEF_REPORT_FORMAT;

    @Column
    public Long OTHER_MAX_FILE_SIZE;

    
    @Column
    public String EXT_TAB_DIR_LOC;
    
    @Column
    public String EXT_TAB_DIR_PATH;

    @Column
    public Long USER_DIGITAL_SIG;

    @Column
    public String DIGITAL_SIG_FILE_PATH;

    @Column
    public String EXCEL_PATH;

    
    @Column
    public Long IMG_MAX_SIZE_KB;
    
    
    @Column
    public String IMG_TYPE;
    
    @Column
    public Long SHOW_COMPANY;
    
    @Column
    public String LOG_SCHEMA_NAME;

    @Column
    public Long LOCATION_FLAG;


    @Column
    public Long ADVANCE_BILL_FLAG;

    
    @Column
    public Long USER_WISE_BU_FLAG;
    
    
    @Column
    public Long CS_OFFER_ITEM_FLAG; 
    
    @Column
    public Long FOREIGN_SPELLOUT_FLAG;
    
    @Column
    public Long CHECK_AUDIT_VALUE;

    @Column
    public String REPORT_PATH;

    @Column
    public String DOMAIN_NAME;

    @Column
    public String LOCALIP_URL;

    
    @Column
    public Long CHEQUE_SHOW_COMPANY;
    
    
    @Column
    public String DEFAULT_PAGE_SIZE;
   
    @Column
    public String DEFAULT_THEME;

    @Column
    public String GOVT_LOGO;

    @Column
    public Long LOGIN_OTP_FLAG;   
    
    @Column
    public String EXT_TAB_DIR_LOC_NODE2;
    
    @Column
    public String HELP_LINE;

    @Column
    public String APEX_APP_ID;


    @Column
    public String APEX_LANDING_PAGE_ID;

    
    @Column
    public String APEX_REALIPURL;
    
    
    @Column
    public String APEX_LOCALIPURL; 
    
    @Column
    public Long APEX_LOCALIP_PORT;
    
    @Column
    public Long APEX_REALIP_PORT;

    @Column
    public String BI_REALIPURL;

    @Column
    public String BI_LOCALIP_URL;

    @Column
    public String APEX_WORKSPACE_ALIAS;

    
    @Column
    public Long APEX_LOCALREALIP_FLAG;
    
    
    @Column
    public String MSG_FILE_SERVER_URL;
   
    @Column
    public String MSG_FILE_SERVER_PORT;

    @Column
    public String MSG_ATT_FOLDER_NAME;

    @Column
    public String MSG_GET_ATT_URL;   
    
    @Column
    public String MSG_GET_ATT_PORT;
    
    @Column
    public String MSG_GET_ATT_TOMCAT_ALIAS;

    @Column
    public String JASPER_SERVER_URL;   
    
    @Column
    public String HPDF_SERVER_URL;
    
    @Column
    public String SS_DT_FMT;

    @Column
    public Long SS_LOCAL_FONT_SIZE;
    
    @Column
    public Long SS_DEFAULT_FONT_SIZE;
    
    
    @Column
    public String SS_TIME_FMT;
   
    @Column
    public String SS_LOCALCURRENCY_SYMBOL;

    @Column
    public String SS_LOCALCURRENCY_NAME;

    @Column
    public String SS_FOREIGNCURRENCY_NAME;   
    
    @Column
    public String SS_FOREIGNCURRENCY_SYMBOL;
    
    @Column
    public String SS_CURRENCY_FMT;

    @Column
    public String SS_PATH_OTHER_ATTACHEDFILE;   
    
    @Column
    public String SS_QTY_FORMAT;
    
    @Column
    public String SS_LOCAL_FONT_NAME;

    @Column
    public String SS_DEFAULT_FONT_NAME;   
    
    
    
    @Transient
    public List<SaApConfig> Ap_Config;
    
}
