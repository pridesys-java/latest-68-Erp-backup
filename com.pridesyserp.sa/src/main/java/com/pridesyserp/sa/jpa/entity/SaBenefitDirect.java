/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name = "SA_ERPBENEFIT_DIRECT")
public class SaBenefitDirect extends Model{
    
    @Id
    @Column(updatable = false)
    public Long DIRECT_NO;

    @Column
    public String DIRECT_ID;

    @Column
    public Long BENEFIT_NO;
    
    @Column
    public Long FACTOR_NO;
    
    @Column
    public Long SL_NO;

    @Column
    public String MODULE_NAME;
    
    @Column
    public String SUBMODULE_NAME;
    
    @Column
    public String KEY_FACTOR;
    
    @Column
    public String BENEFITS;

    @Column
    public String FIXED_AMT_DESC;
    
    @Column
    public Long CALCULATE_VALUE;
    
    @Column
    public Long CURRENCY_NO;

    @Column
    public String REMARKS;
    
    @Column
    public Long EXCHANGE_RATE;
    
    
    
}
