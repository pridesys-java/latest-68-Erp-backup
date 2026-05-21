/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SA_CURRENCY")
public class SaMultiCurrencySetup extends Model{
    
    @Id
    @Column(updatable = false)
    public Long CUR_NO;

    @Column
    public Long BASE_FLAG;
    
    @Column
    public Long BASE_FLAG_LC;

    @Column
    public String CUR_ID;

    @Column
    public String CUR_NAME;

    @Column
    public String ISO_CODE;
    
    @Column
    public String SYMBOL;

    @Column
    public String UNIT_NAME;
    
    @Transient
    public List<SaMultiCurrencySetupDtl> SaMultiCurrencySetupDtl;
    
    
}
