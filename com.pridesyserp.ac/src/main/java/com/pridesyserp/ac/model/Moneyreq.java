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
public class Moneyreq extends Model {
  //@Table(name = "AC_MONEYREQ")  

public Long MONEYREQ_NO;

public String MONEYREQ_ID;

public Date REQ_DATE;

public Long REQ_FROM;

public Long REQ_TO;

public Long REQ_BY;

public String STAT;

public String DESCRIPTION;

public Date EXPECTED_DATE;

public Date POSSIBLE_ADJDATE;

public Long COST_NO;

public Long APPROVE_BY;

public Date APPROVE_DATE;

public Long SETTLEMENT_FLAG;

public Long APPROVE_FLAG;

public Long PRIORITY_LEVEL;

public Long STATUS_NO;

public Date PAYMENT_DATE;

public String PAYMENT_TYPE;

public Double PAYMENT_DAYS;

public Date EXPIRED_DATE;

public String CONDITIONS;

public Long CUR_NO;

public Double EXCHANGE_RATE;

public Double GRAND_TOTAL;

public Double PREV_GRAND_TOTAL;

public Long NEXT_STATUS_NO;

public Long APPSET_NO;

//transac

public String BU_NAME;
public String EMP_NAME_ID;
public String DESIGNATION;
public String PHONE_MOBILE;
public String COST_NAME;
public String CUR_NAM;
public String C_NAM;
public String PREQ_LIST;
public String REQ_BY_NAME;
public String CUR_NAME;
public String TO_BU_NAME;
public String FROM_BU_NAME;

 public Date NewDate;


public List<Moneyreqdtl> DTL_LIST;




} 
