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
@Table(name = "HR_LEAVEBALDTL")
public class HrLeaveRegisterDtl extends Model{
    
    @Id
    @Column(updatable = false)
    public Long LEAVEBALDTL_NO;

    @Column
    public Long LEAVEBAL_NO;

    @Column
    public Date ST_DATE;

    @Column
    public Date END_DATE;

    @Column
    public String LEAVE_FOR;

    @Column
    public String INSIDEOROUTSIDE;

    @Column
    public Long TOTAL_DAYS;

    @Column
    public Long LEAVE_EARN;

    @Column
    public Long LEAVE_ENJOY;

    
}
