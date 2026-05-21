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
@Table(name = "HR_LEAVEBAL")
public class HrLeaveRegister extends Model{
    
    @Id
    @Column(updatable = false)
    public Long LEAVEBAL_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String EMP_ID;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long BU_NO;

    @Column
    public Long LEAVE_NO;

    @Column
    public Long LEAVE_OP;

    @Column
    public Long LEAVE_EARN;

    @Column
    public Long LEAVE_ENJOY;

    @Column
    public Long LEAVE_CLOSING;

    @Column
    public Date ST_DATE;

    @Column
    public Date END_DATE;

    @Column
    public Long LEAVE_ENCASHED;

    @Column
    public Long HOW_MANY_TIMES;

    @Column
    public Long TOTAL_DAYS;

    @Column
    public Long TOTAL_LEAVES;

    @Column
    public Long DUE;

//    @Transient
//    public List<HrLeaveRegisterDtl> HrLeaveRegisterDtl;
    
}
