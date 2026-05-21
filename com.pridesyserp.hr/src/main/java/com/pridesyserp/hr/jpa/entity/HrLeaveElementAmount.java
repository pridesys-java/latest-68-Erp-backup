/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.jpa.entity;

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
@Table(name = "HR_LEAVE_ELEMENT_AMOUNT")
public class HrLeaveElementAmount extends Model{
    
    @Id
    @Column(updatable = false)
    public Long LEAVE_ELEMENT_AMT_NO;

    @Column
    public Long LEAVE_PAYMENT_NO;

    @Column
    public Long SALARY_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long AMT;
    
    @Column
    public Long REF_NO;
    
}
