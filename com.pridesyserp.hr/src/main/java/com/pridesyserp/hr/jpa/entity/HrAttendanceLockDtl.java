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
@Table(name = "HR_ATTN_LOCK_DTL")
public class HrAttendanceLockDtl extends Model{
    
    @Id
    @Column(updatable = false)
    public Long ATTN_LOCK_DTL_NO;

    @Column
    public Long ATTN_LOCK_MST_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long LOCK_STAT;
    
}
