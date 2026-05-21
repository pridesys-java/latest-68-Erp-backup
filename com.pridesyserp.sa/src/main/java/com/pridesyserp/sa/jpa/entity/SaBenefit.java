/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name = "SA_ERPBENEFIT")
public class SaBenefit extends Model{
    
    @Id
    @Column(updatable = false)
    public Long BENEFIT_NO;

    @Column
    public String BENEFIT_ID;

    @Column
    public Long BENEFIT_FOR_COMPANY;
    
    @Column
    public Long BENEFIT_FOR_COMPGROUP;
    
    @Column
    public Date PERIOD_START;

    @Column
    public Date PERIOD_END;
    
    @Column
    public Long EXCHANGE_RATE;
    
    @Column
    public Long CURRENCY_NO;
    
    @Transient
    public List<SaBenefitDirect> SaBenefitDirect;
    
    @Transient
    public List<SaBenefitIndirect> SaBenefitIndirect;
    
    @Transient
    public List<SaBenefitForcast> SaBenefitForcast;
    
}
