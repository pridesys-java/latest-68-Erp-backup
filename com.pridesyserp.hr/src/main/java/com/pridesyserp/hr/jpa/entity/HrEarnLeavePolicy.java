/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_EARNLEAVEPOL")
public class HrEarnLeavePolicy extends Model{
    
    @Id
    @Column(updatable = false)
    public Long EARNLEAVEPOL_NO;

    @Column
    public Long PRESENT_DAY;

    @Column
    public Long ALTERNET_DAY;

    @Column
    public Long EL_ELEMENT_NO;

    @Column
    public String GROSS_TYPE;
    
    @Column
    public Long DAY_DIV_FACTOR;

    @Column
    public Date EFECTIVE_DATE;
    
    @Column
    public String PAYMENT_POLICY;
        
    @Column
    public Long PAYMENT_PCT;
    
    @Column
    public Long BU_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long JOB_TYPE_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long SERVICE_FROM;
    
    @Column
    public Long SERVICE_TO;

    @Column
    public String PAYMENT_PCTON;
    
    @Column
    public Long HR_TYPE_NO;
        
    @Column
    public Long LEAVE_NO;
    
    @Column
    public Long HOLIDAY;
        
    @Column
    public Long WEEKEND;
    
    
}
