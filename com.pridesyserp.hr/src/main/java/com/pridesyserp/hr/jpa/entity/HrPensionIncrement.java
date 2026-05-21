/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_PENSION_INCREMENT")
public class HrPensionIncrement extends Model{
    
    @Id
    @Column(updatable = false)
    public Long PENSION_INCREMENT_NO;

    @Column
    public Date INCREMENT_DATE;

    @Column
    public String INCREMENT_TYPE;

    @Column
    public Long PPO_NO;

    @Column
    public Long NEW_BASIC;

    @Column
    public Long OLD_GROSS;

    @Column
    public Long NEW_GROSS;

    @Column
    public Long INCR_AMT;

    @Column
    public String INCR_ON;

    @Column
    public Long INCR_PER;

    @Column
    public Long PENSION_PAYROLL_NO;

    @Column
    public Long PEN_PAYROLL_CATEGORY_NO;

    @Column
    public String REMARKS;

    @Transient
    public List<HrPensionIncrementSch> HrPensionIncrementSch;
    
}
