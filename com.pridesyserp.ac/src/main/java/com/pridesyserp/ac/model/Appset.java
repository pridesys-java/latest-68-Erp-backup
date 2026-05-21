/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.ac.model;

import java.sql.Date;
import java.util.List;

/**
 *
 * @author LENOVO
 */
public class Appset extends Model {
    //@Table(name = "SA_APPSET")  

    public Long APPSET_NO;
    public Long BU_NO;
    public String SUBMENU_ID;
    public Long ORDER_SL;
    public Long START_STATUS_NO;
    public Long LAST_STATUS_NO;
    public Long APP_PROCESSTYPE_NO;
    public Long USER_PERMISSION_TYPE;
    public String PAYMENT_MODE;

    public Long MODULE_NO;
    public Long ISSUE_TYPE;

    public Long VAL_RANGE_FROM;
    public Long VAL_RANGE_TO;
    public Date EFFECT_DATE;

    //Non DB
    public String COMPANY_NAME;
    public String BU_NAME;
    public String SUBMENU_NAME_USER;
    
    public List<AppsetDtl> DTL_LIST;

}
