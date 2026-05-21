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

@Entity
@Table(name = "SA_BU_REG_INFO")
public class SaVatRegistration extends Model{
    
    @Id
    @Column(updatable = false)
    public Long BU_REG_INFO_NO;

    @Column
    public String BBANK_PERMISSION_NO;
    
    @Column
    public String EXP_REG_CERTIFICATE;

    @Column
    public String IMP_REG_CERTIFICATE;

    @Column
    public String INDENT_REG_CERTIFICATE;
    
    @Column
    public Long REG_BU_NO;
    
    @Column
    public Long REG_COMPANY_NO;

    @Column
    public String VAT_REG_CERTIFICATE;
    
}
