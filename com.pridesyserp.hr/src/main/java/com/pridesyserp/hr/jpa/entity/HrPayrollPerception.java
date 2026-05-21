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
@Table(name = "HR_PAYROLLPERCENTON")
public class HrPayrollPerception extends Model{
    
    @Id
    @Column(updatable = false)
    public Long PAYROLLPERCENTON_NO;

    @Column
    public String NAME;

    @Column
    public Long AMT;

    @Column
    public String DESCR;

    @Column
    public String ALIAS;

    @Column
    public Long FACTOR_NO;

    
}
