/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SA_COMPANYINSURANCE")
public class SaCompanyInsurance extends Model {
    
    @Id
    @Column(updatable = false)
    public Long COMPANYINSURANCE_NO;

    @Column
    public String COMPANYINSURANCE_ID;
    
    @Column
    public Long INSURANCE_FOR;

    @Column
    public String INSUCOMPANY_NAME;
    
    @Column
    public String INSUCOMPANY_ADDRESS;
    
    @Column
    public String INSUCOMPANY_PHONE;

    @Column
    public String INSURANCE_DOC_NO;
    
    @Column
    public String CERTIFICATE_NO;
    
    @Column
    public String MR_NO;

    @Column
    public Date EFFECTIVE_DATE;
    
    @Column
    public Date EXPIRY_DATE;
    
   
    
}
