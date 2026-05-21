/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.model;

import java.sql.Date;

/**
 *
 * @author LENOVO
 */
//@Table(name = "AC_EMP_COSTCENTER")
public class EmpCostcenter extends Model {

  
    public Long EMP_COST_NO;

 
    public Long COST_NO_PARENT;


    public Long EMP_NO;

 
    public String COST_NAME;

   
    public String DESCR;


    public Long INACTIVE_STAT;


    public Long OPER_NO;


    public Long PP_FLAG;

 
    public Long RECURRING_FLAG;

   
    public Date PP_DATE;


    public Long COST_SALESCONTRACT_NO;

    public Long ACC_NO;


    public Long COST_NO;

 // @Transient
    public String EMP_ID;

    public String EMP_NAME;

  
    public String JOBTITLE;

   
    public String BU_NAME;
  
    public String COMPANY_NAME;

 
    public Long COMPANY_NO;

   
    public String ACC_NAME;
//
//    @Transient
//    public Long SQL_STATE;

}
