/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SP_AWARD_SETUP_LOCK")
public class HrSpAwardSetupLock extends Model{
    
    @Id
    @Column(updatable = false)
    public Long SP_AWARD_SETUP_LOCK_NO;

    @Column
    public Long SP_AWARD_SETUP_NO;


    @Transient
    public List<HrSpAwardLock> HrSpAwardLock;
    
}
