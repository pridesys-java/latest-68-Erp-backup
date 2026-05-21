/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.sl.dto;

/**
 *
 * @author LENOVO
 */
public class SL1004DtlDto extends Model {
    
// @Id
    //@Column(updatable = false)
    public Long SR_DTL_NO;

  
    public Long SR_NO;

  
    public Long ITEM_NO;

  
    public Double QNTY;


    public Double SALES_AMOUNT;


    public Long TRND_NO;

 
    public Double ADJ_DISC_AMOUNT;


    public Long COST_NO;

  
    public Double ADJ_COM_AMT;

 
    public Double ADJ_VAT_AMT;

    
    public Double ADJ_OTHERS_AMT;

 
    public Double ADJ_AIT_AMT;


    public Long PER_PACK_UOC_QNTY;


    public Long SO_DTL_NO;


    public Long LO_DTL_NO;

   // @Transient
    public String LABEL_ONE;

    public String LABEL_TWO;

    public Double ADJ_AMT;


    public String ADJ_COMM;

    public String ADJ_AIT;
 
    public Double ADJ_RTN_AMT;

}
