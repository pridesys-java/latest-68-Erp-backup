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
public class SystemErr extends Model {
    
    public String SYSTEMERR_NO;
    public String ERR_MSG;
    public String ERR_URL;
    public String ERR_LINENO;
    public String ERR_COLUMNNO;
    public String ERR_CODE; 
    public String ERR_DETAILS;    
    public Long ERR_SOLVE_STATUS;
    public Date ERR_TIMESTAMP;
    public Long LOGIN_USER_NO;
    public Long LOGIN_COMPANY_NO;
    public Long ERR_SOLVE_BY;
    public Date ERR_SOLN_TIME;
    public Long ERR_SOLN_TYPE;
    public String DEV_COMMENT;
    public Long SQL_STATE;
   
    
}