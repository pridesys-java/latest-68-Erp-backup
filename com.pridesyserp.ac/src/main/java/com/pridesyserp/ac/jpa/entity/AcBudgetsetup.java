/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name = "AC_BUDGET_SETUP")
public class AcBudgetsetup extends Model{
    
    @Id
    @Column(updatable = false)
    public Long B_SL_NO;

    @Column
    public Long QUARTER_NO;
    
    @Column
    public String TITLE;

    @Column
    public Date FROM_DATE;

    @Column
    public Date TO_DATE;

    @Column
    public String YEAR;
    
    @Column
    public Long BUDGET_PERIOD_NO;
        
    @Column
    public Long GROUP_BUDGET_NO;
    
}
