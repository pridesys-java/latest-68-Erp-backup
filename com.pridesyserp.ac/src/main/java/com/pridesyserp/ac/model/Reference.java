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
 * @author pridesys
 */
public class Reference extends Model {
    
    public String REF_NO;
    public String REF_NAME;
    public String DESCR;
    public Long REF_NO_PARENT;
    public Long REF_PI_NO;
    public Long REF_INVOICE_NO;
    public String INACTIVE_STAT;  
    public static String REF_NUMBER;
    
    public Long SQL_STATE;
    public List<RefCompany> RefCompanyList;
    
}