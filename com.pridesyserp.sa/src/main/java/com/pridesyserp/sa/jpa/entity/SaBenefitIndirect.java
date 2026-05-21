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
@Table(name = "SA_ERPBENEFIT_INDIRECT")
public class SaBenefitIndirect extends Model{
    
    @Id
    @Column(updatable = false)
    public Long INDIRECT_NO;

    @Column
    public String INDIRECT_ID;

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

    
    
}
