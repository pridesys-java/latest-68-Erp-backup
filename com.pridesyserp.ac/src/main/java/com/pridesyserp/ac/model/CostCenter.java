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
public class CostCenter extends Model {
// Table AC_COSTCENTER

    public Long COST_NO;
    public Long COST_NO_PARENT;
    public String COST_NAME;
    public String DESCR;
    public Long INACTIVE_STAT;
    public Long OPER_NO;
    public Long PP_FLAG;
    public Long RECURRING_FLAG;
    public Date PP_DATE;
    public Long COST_SALESCONTRACT_NO;
    public Long ACC_NO;

    public List<CostCompany> DTL_LIST;
    public List<CostModule> MODULE_DTL_LIST;
    public String ACC_CODE_NAME;
    public String REF_NAME;
    public String REF_NO_PARENT;
    public String REF_INVOICE_NO;
    public String ACC_NAME;
     public String PARENT_COST_NAME;
}
