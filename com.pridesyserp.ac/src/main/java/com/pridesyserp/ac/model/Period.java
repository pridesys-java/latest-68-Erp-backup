/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.model;

import java.sql.Date;
//import java.util.List;
/**
 *
 * @author pridesys
 */


public class Period extends Model{
    
    public String PERIOD_NO;
    public Date START_PERIOD_DATE;
    public Date END_PERIOD_DATE;
    public Long SQL_STATE;
    public Long CLOSE_FLAG;
    public Long MIN_PERIOD_NO;
    public Long MAX_PRO;
    public Date MIN_START_PERIOD_DATE;
    public Date MIN_END_PERIOD_DATE;
    public Long MAX_CLOSE_FLAG;
    public Long MAX_PERIOD_NO;
    
    //public List<VoucherDtl> voucherDtlList;
}
