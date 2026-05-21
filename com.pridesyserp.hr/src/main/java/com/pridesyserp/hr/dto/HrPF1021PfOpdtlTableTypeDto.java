/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.hr.dto;

import java.sql.Date;

/**
 *
 * @author LENOVO
 */
public class HrPF1021PfOpdtlTableTypeDto {
    
    public Long PF_OPENING_DTL_EMP_NO;
    public Long PF_OPENING_MST_PERIOD_NO;
    public Long PF_OPENING_DTL_OPENING_MST_NO;
    public Long PF_OPENING_DTL_OPENING_DTL_NO;
    
    public HrPF1021PfOpdtlTableTypeDto(Long pF_OPENING_DTL_EMP_NO,
     Long pF_OPENING_MST_PERIOD_NO,
     Long pF_OPENING_DTL_OPENING_MST_NO,
     Long pF_OPENING_DTL_OPENING_DTL_NO){
    
    this.PF_OPENING_DTL_EMP_NO = pF_OPENING_DTL_EMP_NO;
    this.PF_OPENING_MST_PERIOD_NO = pF_OPENING_MST_PERIOD_NO;
    this.PF_OPENING_DTL_OPENING_MST_NO = pF_OPENING_DTL_OPENING_MST_NO;
    this.PF_OPENING_DTL_OPENING_DTL_NO = pF_OPENING_DTL_OPENING_DTL_NO;
        
    }
    
}
