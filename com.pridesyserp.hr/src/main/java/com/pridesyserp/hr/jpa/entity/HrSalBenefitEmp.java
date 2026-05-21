/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_SAL_BENEFIT_EMP")
public class HrSalBenefitEmp extends Model {
    
    @Id
    @Column(updatable = false)
    public Long SAL_BENEFIT_EMP_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long SAL_BENEFIT_MST_NO;

    @Column
    public Long SAL_BENEFIT_DTL_NO;

    @Column
    public Long AMT;
    
    @Column
    public Long ACTIVE;

    @Column
    public Long MAX_AMT;

    
}
