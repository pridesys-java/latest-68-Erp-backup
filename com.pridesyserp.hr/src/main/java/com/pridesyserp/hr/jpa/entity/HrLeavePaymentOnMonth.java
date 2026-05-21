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

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name = "HR_LEAVE_PAYMENT_ON_MONTH")
public class HrLeavePaymentOnMonth extends Model{
    
    @Id
    @Column(updatable = false)
    public Long PAYMENT_MONTH_NO;

    @Column
    public Long LEAVE_PAYMENT_NO;

    @Column
    public Date SALEND_DATE;

    @Column
    public Long EMP_NO;

    @Column
    public Date SALSTART_DATE;

    
    
}
