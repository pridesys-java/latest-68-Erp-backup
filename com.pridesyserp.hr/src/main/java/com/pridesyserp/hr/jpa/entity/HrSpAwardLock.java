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

@Entity
@Table(name = "HR_SP_AWARD_LOCK")
public class HrSpAwardLock extends Model{
    
    @Id
    @Column(updatable = false)
    public Long SP_AWARD_LOCK_NO;

    @Column
    public Long SP_AWARD_SETUP_LOCK_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long LOCK_STAT;


    
}
