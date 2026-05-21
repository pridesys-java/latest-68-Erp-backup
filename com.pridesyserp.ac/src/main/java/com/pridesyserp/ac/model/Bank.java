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
public class Bank extends Model {
    
    public String  BANK_NO;
    public String BRANCH_NAME;
    public String BANK_NAME;
    public String ALIAS;
    public String BRANCH_ADDR;
    public String PHONE1;
    public String PHONE2;
    public String PHONE3;   
    public String PHONE4;
    public String FAX;
    public String EMAIL;
    public String WEB;     
    public String DIST_STATE;    
    public String DESCR;
    public String SWIFT_CODE;        
    public String TELEX;
    public String SUBBANK_OF;
    public String DTL_NAME;
    public Long SQL_STATE;
    public String ROUTING_NO;
    public static String  BANK_NUMBER;
    public List<BankDtl> bankDtls;
     public Integer  VALID;  
    
}