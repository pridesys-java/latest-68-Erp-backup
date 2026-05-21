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
@Table(name = "HR_ATTN_LOCK_MST")
public class HrAttendanceLockMst extends Model{
    
    @Id
    @Column(updatable = false)
    public Long ATTN_LOCK_MST_NO;

    @Column
    public String ATTN_LOCK_ID;

    @Column
    public Date LOCK_FROM;

    @Column
    public Date LOCK_TO;

    @Transient
    public List<HrAttendanceLockDtl> HrAttendanceLockDtl;

    
}
