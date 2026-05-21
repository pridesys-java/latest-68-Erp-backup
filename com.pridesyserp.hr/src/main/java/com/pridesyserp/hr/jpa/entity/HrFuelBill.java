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
@Table(name = "HR_FUEL_BILL")
public class HrFuelBill extends Model{
    
    @Id
    @Column(updatable = false)
    public Long FUEL_BILL_NO;

    @Column
    public String FUEL_BILL_ID;

    @Column
    public Date FUEL_BILL_DATE;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long FUEL_BILL_MST_NO;

    @Column
    public Long PAID_AMT;

    @Column
    public Long APPROVED_BY;

    @Column
    public Long EMP_NO;
    
    @Column
    public Long HR_TYPE_NO;

    @Column
    public Long EMP_TYPE_NO;

    @Column
    public Long JOBLOC_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long BU_NO;
    
    @Column
    public Long JOB_TYPE_NO;
    
}
