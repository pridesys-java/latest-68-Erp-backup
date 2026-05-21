/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_PENSION_SALARY")
public class HrPensionSalary extends Model{
   
    @Id
    @Column(updatable = false)
    public Long PENSION_SALARY_NO;

    @Column
    public Date SALSTART_DATE;

    @Column
    public Date SALEND_DATE;

    @Column
    public Date PROCESS_DATE;

    @Column
    public Long PPO_NO;
    
    @Column
    public Date PAID_DATE;

    @Column
    public Long PAID_FLAG;
    
    @Column
    public Long MSG_FLAG;
        
    @Column
    public Long BANK_SALARY_RETURN_FLAG;

    @Transient
    public List<HrPensionSalaryDtl> HrPensionSalaryDtl;
    
}
