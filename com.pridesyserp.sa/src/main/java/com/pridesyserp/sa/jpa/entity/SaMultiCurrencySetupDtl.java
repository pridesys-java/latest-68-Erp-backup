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

@Entity
@Table(name = "SA_CURRENCYDTL")
public class SaMultiCurrencySetupDtl extends Model{
    
    @Id
    @Column(updatable = false)
    public Long CURDTL_NO;

    @Column
    public Long BASE_NO;
    
    @Column
    public Long CUR_NO;

    @Column
    public Date EFFECTIVE_DATE;

    @Column
    public Long EXCHANGE_RATE;

    
    
}
