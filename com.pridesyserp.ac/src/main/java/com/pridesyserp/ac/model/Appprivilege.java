/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.pridesyserp.ac.model;

/**
 *
 * @author LENOVO
 */
public class Appprivilege extends Model {
    //@Table(name = "SA_APPPRIVILEGE")  

   public Long APPPRIVILEGE_NO;    
    public Long APPSETDTL_NO;  
    public Long PRIVILEGE_NO;
    public String REMARKS;   

    //Non DB
    public String PRIV_NAME;


}
