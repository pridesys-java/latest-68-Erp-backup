/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name = "SA_BENEFITFACTOR")
public class SaFactorSetup extends Model{
    
    @Id
    @Column(updatable = false)
    public Long FACTOR_NO;

    @Column
    public String FACTOR_ID;

    @Column
    public String BENEFIT_TYPE;
    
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
    public Long CUR_NO;
    
    @Column
    public String FIXED_AMT_DESC;
    
    @Column
    public Long FIXED_AMOUNT;

    @Column
    public Long AMOUNT_ON;
    
    @Column
    public String AMT_FUNCTION;
    
    @Column
    public Long REDUCE_VAL;

    @Column
    public String REDUCE_UNIT;
    
    @Column
    public Long ACTIVE_STAT;
    
    @Column
    public Long MODULE_MENU_NO;

    @Column
    public Long SUBMODULE_MENU_NO;
    
    
}
