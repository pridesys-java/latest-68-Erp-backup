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
@Table(name = "HR_PENSION_INCREMENT")
public class HrPensionIncrementSch extends Model{
    
    @Id
    @Column(updatable = false)
    public Long PENSION_INCREMENT_SCH_NO;

    @Column
    public Date INCREMENT_DATE;

    @Column
    public String INCREMENT_TYPE;

    @Column
    public Long INCR_AMT;

    @Column
    public String INCR_ON;

    @Column
    public Long INCR_PER;

    @Column
    public String REMARKS;

    
    
}
