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
@Table(name = "HR_PENSION_SALARYDTL")
public class HrPensionSalaryDtl  extends Model{
    
    @Id
    @Column(updatable = false)
    public Long PENSION_SALARYDTL_NO;

    @Column
    public Long PENSION_SALARY_NO;

    @Column
    public Long PENSION_ELEMENT_NO;

    @Column
    public Long AMT;

    @Column
    public Long NO_OF_DAY;
    
    @Column
    public Long NO_OF_HOUR;

    @Column
    public String POLICY_NO;
    

}
