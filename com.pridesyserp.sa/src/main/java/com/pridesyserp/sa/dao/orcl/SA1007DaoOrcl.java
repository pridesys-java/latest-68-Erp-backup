/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.dao.orcl;

import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.AuthService;
import com.pridesyserp.sa.dao.SA1007Dao;
import com.pridesyserp.sa.jpa.entity.SaSubMenu;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class SA1007DaoOrcl implements SA1007Dao{
    private final NamedParameterJdbcTemplate db;
    @Autowired
    SpRepo spRepo;
    @Autowired
    AuthService auth;

    @Autowired
    public SA1007DaoOrcl(NamedParameterJdbcTemplate _db) {
        this.db = _db;
    }
    
    @Override
    public SaSubMenu saveMenuTitle(SaSubMenu data){
        Map<String,Object> params = new HashMap<>();
        
        params.put("SUBMENU_NO",data.SUBMENU_NO);
        params.put("SUBMENU_ID",data.SUBMENU_ID);
        params.put("MENU_NO",data.MENU_NO);
        params.put("SUBMENU_NAME_USER",data.SUBMENU_NAME_USER);
        params.put("COMPANY_NO",auth.getCompanyNo());
        params.put("SUBMENU_TYPE",data.SUBMENU_TYPE);
        params.put("RP_OUTPUT",data.RP_OUTPUT);
        params.put("RP_SHOW_PRINTED_BY",data.RP_SHOW_PRINTED_BY);
        params.put("CAN_VIEW",data.CAN_VIEW);
        params.put("SS_CREATOR",auth.getUserNo());
        params.put("CAN_MODIFY",data.CAN_MODIFY);
        params.put("CAN_REMOVE",data.CAN_REMOVE);
        params.put("CAN_CREATE",data.CAN_CREATE);
        params.put("ACTIVE_STAT",data.ACTIVE_STAT);
        params.put("DESCR",data.DESCR);
        params.put("SUBMENU_NAME_SYS",data.SUBMENU_NAME_SYS);
        params.put("PARA_SUBMENU_NO",data.SUBMENU_NO);
        params.put("MY_DESK",data.MY_DESK);
        params.put("SL_NO",data.SL_NO);
        params.put("RP_SHOW_PRINT_DATE",data.RP_SHOW_PRINT_DATE);
        params.put("RP_SHOW_PAGE_NO",data.RP_SHOW_PAGE_NO);
        params.put("RP_SHOW_HEADER",data.RP_SHOW_HEADER);
        params.put("RP_SHOW_FOOTER",data.RP_SHOW_FOOTER); 
        params.put("DEF_REPORT_SERVER",data.DEF_REPORT_SERVER);
        params.put("ALTERNATE_OG_NAME",data.ALTERNATE_OG_NAME);
        params.put("ALTERNATE_OG_ADDR1",data.ALTERNATE_OG_ADDR1);
        params.put("ALTERNATE_OG_ADDR2",data.ALTERNATE_OG_ADDR2);
        params.put("ALTERNATE_REP_FOOTER1",data.ALTERNATE_REP_FOOTER1);
        params.put("ALTERNATE_REP_FOOTER2",data.ALTERNATE_REP_FOOTER2);
        params.put("APEX_PAGE_NO",data.APEX_PAGE_NO);
        params.put("APEX_PAGE_NAME",data.APEX_PAGE_NAME);
        params.put("ENABLE_PENDING_JOB",data.ENABLE_PENDING_JOB);
        params.put("MAINTAIN_PENDING_JOB",data.MAINTAIN_PENDING_JOB);
        params.put("PENDING_JOB_LABEL",data.PENDING_JOB_LABEL);
        params.put("HEADER1",data.HEADER1);
        params.put("HEADER2",data.HEADER2);
        params.put("HEADER3",data.HEADER3);
        params.put("APPLY_ALTERNATIVE",data.APPLY_ALTERNATIVE);
        params.put("SUBMENU_NAME",data.SUBMENU_NAME);
        params.put("SUBMENU_NAME_NLS",data.SUBMENU_NAME_NLS);
        params.put("MASTER_MODULE_FLAG",data.MASTER_MODULE_FLAG);
        params.put("DEFAULT_FONT_NAME",data.DEFAULT_FONT_NAME);
        params.put("DEFAULT_FONT_SIZE",data.DEFAULT_FONT_SIZE);
        params.put("DEFAULT_ALLIGNMENT",data.DEFAULT_ALLIGNMENT);
        params.put("DEFAULT_HEADING_FONT_SIZE",data.DEFAULT_HEADING_FONT_SIZE);
        params.put("APPS_FLAG",data.APPS_FLAG);
        params.put("PHP_FLAG",data.PHP_FLAG);
        params.put("ERP_FLAG",data.ERP_FLAG);
        params.put("HIDE_FROM_MENU",data.HIDE_FROM_MENU);
        params.put("DEFAULT_GRAPH_NO",data.DEFAULT_GRAPH_NO);
        params.put("SUBMENU_ICON",data.SUBMENU_ICON);
        params.put("WEB_ERP_FLAG",data.WEB_ERP_FLAG);
        params.put("COMPLIANCE_FLAG",data.COMPLIANCE_FLAG);
        params.put("GRANTSEARCHPRIV",data.GRANTSEARCHPRIV);
        params.put("REF_SUBMENU_NO",data.REF_SUBMENU_NO);
        params.put("PORTAL_FLAG",data.PORTAL_FLAG);
        params.put("PORTAL_TYPE",data.PORTAL_TYPE);
        params.put("APEX_FLAG",data.APEX_FLAG);
        params.put("SQLQUERY",data.SQLQUERY);
        params.put("SUBMENU_NAME_NLS_UNI",data.SUBMENU_NAME_NLS_UNI);
        params.put("REPORT_TECH_FLAG",data.REPORT_TECH_FLAG);
        
        String sqldtl = " INSERT INTO SA_SUBMENU (SUBMENU_NO, SUBMENU_ID, MENU_NO, SUBMENU_NAME_USER, SS_CREATED_ON, COMPANY_NO, SUBMENU_TYPE, RP_OUTPUT, RP_SHOW_PRINTED_BY, CAN_VIEW, CAN_MODIFY, CAN_REMOVE, CAN_CREATE, ACTIVE_STAT, DESCR, SUBMENU_NAME_SYS, PARA_SUBMENU_NO, MY_DESK, SL_NO, RP_SHOW_PRINT_DATE, RP_SHOW_PAGE_NO, RP_SHOW_HEADER, RP_SHOW_FOOTER, DEF_REPORT_SERVER, ALTERNATE_OG_NAME, ALTERNATE_OG_ADDR1, ALTERNATE_OG_ADDR2, ALTERNATE_REP_FOOTER1, ALTERNATE_REP_FOOTER2, APEX_PAGE_NO, APEX_PAGE_NAME, ENABLE_PENDING_JOB, MAINTAIN_PENDING_JOB, PENDING_JOB_LABEL, HEADER1, HEADER2, HEADER3, APPLY_ALTERNATIVE, SUBMENU_NAME, SUBMENU_NAME_NLS, MASTER_MODULE_FLAG, DEFAULT_FONT_NAME, DEFAULT_FONT_SIZE, DEFAULT_ALLIGNMENT, DEFAULT_HEADING_FONT_SIZE, APPS_FLAG, PHP_FLAG, ERP_FLAG, HIDE_FROM_MENU, DEFAULT_GRAPH_NO, SUBMENU_ICON, WEB_ERP_FLAG, COMPLIANCE_FLAG, GRANTSEARCHPRIV, REF_SUBMENU_NO, PORTAL_FLAG, PORTAL_TYPE, APEX_FLAG, SQLQUERY, REPORT_TECH_FLAG)"
                + " VALUES (:SUBMENU_NO, :SUBMENU_ID, :MENU_NO, :SUBMENU_NAME_USER, TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS'), :COMPANY_NO, :SUBMENU_TYPE, :RP_OUTPUT, :RP_SHOW_PRINTED_BY, :CAN_VIEW, :CAN_MODIFY, :CAN_REMOVE, :CAN_CREATE, :ACTIVE_STAT, :DESCR, :SUBMENU_NAME_SYS, :SUBMENU_NO, :MY_DESK, :SL_NO, :RP_SHOW_PRINT_DATE, :RP_SHOW_PAGE_NO, :RP_SHOW_HEADER, :RP_SHOW_FOOTER, :DEF_REPORT_SERVER, :ALTERNATE_OG_NAME, :ALTERNATE_OG_ADDR1, :ALTERNATE_OG_ADDR2, :ALTERNATE_REP_FOOTER1, :ALTERNATE_REP_FOOTER2, :APEX_PAGE_NO, :APEX_PAGE_NAME, :ENABLE_PENDING_JOB, :MAINTAIN_PENDING_JOB, :PENDING_JOB_LABEL, :HEADER1, :HEADER2, :HEADER3, :APPLY_ALTERNATIVE, :SUBMENU_NAME, :SUBMENU_NAME_NLS, :MASTER_MODULE_FLAG, :DEFAULT_FONT_NAME, :DEFAULT_FONT_SIZE, :DEFAULT_ALLIGNMENT, :DEFAULT_HEADING_FONT_SIZE, :APPS_FLAG, :PHP_FLAG, :ERP_FLAG, :HIDE_FROM_MENU, :DEFAULT_GRAPH_NO, :SUBMENU_ICON, :WEB_ERP_FLAG, :COMPLIANCE_FLAG, :GRANTSEARCHPRIV, :REF_SUBMENU_NO, :PORTAL_FLAG, :PORTAL_TYPE, :APEX_FLAG, :SQLQUERY, :REPORT_TECH_FLAG) ";
       
        db.update(sqldtl, params);
        return data;
    };
    
    
    
}
