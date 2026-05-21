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
@Table(name = "HR_FUEL_POL")
public class HrFuelLubricantBillPolicy extends Model{
    
    @Id
    @Column(updatable = false)
    public Long FUEL_POL_NO;

    @Column
    public String FUEL_POL_ID;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Date START_DATE;

    @Column
    public Long BU_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Date END_DATE;

    @Column
    public Long ALLOW_AMT;

    @Column
    public Long PCT;

    @Column
    public String PCTON;
    
    @Column
    public Long DAYS;

    @Column
    public String DAYS_OF;

    @Column
    public String POLICY_ON;

    @Column
    public Long MONTHLY_COUNT;
    
    @Column
    public String CALC_ON;

    @Column
    public Long PERSONNEL_SAL_ACC_FLAG;


    
}
