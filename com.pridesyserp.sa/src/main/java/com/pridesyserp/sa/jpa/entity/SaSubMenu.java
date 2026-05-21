/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SA_SUBMENU")
public class SaSubMenu extends Model {
    @Id
    @Column(updatable = false)
    public Long SUBMENU_NO;
    
    @Column
    public String SUBMENU_ID;

    @Column
    public Long MENU_NO;

    @Column
    public String SUBMENU_NAME_USER;
    
    @Column
    public String SUBMENU_TYPE;

    @Column
    public String RP_OUTPUT;

    @Column
    public Long RP_SHOW_PRINTED_BY;
    
    @Column
    public Long CAN_VIEW;

    @Column
    public Long CAN_MODIFY;

    @Column
    public Long CAN_REMOVE;
    
    @Column
    public Long CAN_CREATE;

    @Column
    public Long ACTIVE_STAT;

    @Column
    public String DESCR;
    
    @Column
    public String SUBMENU_NAME_SYS;

    @Column
    public Long PARA_SUBMENU_NO;

    @Column
    public Long MY_DESK;
    
    @Column
    public Long SL_NO;

    @Column
    public Long RP_SHOW_PRINT_DATE;

    @Column
    public Long RP_SHOW_PAGE_NO;
    
    @Column
    public Long RP_SHOW_HEADER;

    @Column
    public Long RP_SHOW_FOOTER;

    @Column
    public String DEF_REPORT_SERVER;
    
    @Column
    public String ALTERNATE_OG_NAME;

    @Column
    public String ALTERNATE_OG_ADDR1;

    @Column
    public String ALTERNATE_OG_ADDR2;
    
    @Column
    public String ALTERNATE_REP_FOOTER1;

    @Column
    public String ALTERNATE_REP_FOOTER2;

    @Column
    public Long APEX_PAGE_NO;
    
    @Column
    public String APEX_PAGE_NAME;

    @Column
    public Long ENABLE_PENDING_JOB;

    @Column
    public Long MAINTAIN_PENDING_JOB;
    
    @Column
    public String PENDING_JOB_LABEL;

    @Column
    public String HEADER1;

    @Column
    public String HEADER2;
    
    @Column
    public String HEADER3;

    @Column
    public Long APPLY_ALTERNATIVE;

    @Column
    public String SUBMENU_NAME;
    
    @Column
    public String SUBMENU_NAME_NLS;

    @Column
    public Long MASTER_MODULE_FLAG;
    
    @Column
    public String DEFAULT_FONT_NAME;

    @Column
    public Long DEFAULT_FONT_SIZE;

    @Column
    public Long DEFAULT_ALLIGNMENT;
    
    @Column
    public Long DEFAULT_HEADING_FONT_SIZE;

    @Column
    public Long APPS_FLAG;

    @Column
    public Long PHP_FLAG;
    
    @Column
    public Long ERP_FLAG;

    @Column
    public Long HIDE_FROM_MENU;

    @Column
    public Long DEFAULT_GRAPH_NO;
    
    @Column
    public String SUBMENU_ICON;

    @Column
    public String WEB_ERP_FLAG;

    @Column
    public Long COMPLIANCE_FLAG;
    
    @Column
    public Long GRANTSEARCHPRIV;

    @Column
    public Long REF_SUBMENU_NO;

    @Column
    public Long PORTAL_FLAG;
    
    @Column
    public Long PORTAL_TYPE;

    @Column
    public Long APEX_FLAG;

    @Column
    public String SQLQUERY;
    
    @Column
    public String SUBMENU_NAME_NLS_UNI;

    @Column
    public String REPORT_TECH_FLAG;

    
}
