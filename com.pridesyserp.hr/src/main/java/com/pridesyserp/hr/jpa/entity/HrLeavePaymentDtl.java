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
@Table(name = "HR_LEAVE_PAYMENT_DTL")
public class HrLeavePaymentDtl extends Model{
    
    @Id
    @Column(updatable = false)
    public Long LEAVE_PAYDTL_NO;

    @Column
    public Long LEAVE_PAYMENT_NO;

    @Column
    public Long INSTALLMENT_NO;

    @Column
    public Date PAID_DATE;

    @Column
    public Long PAID_AMT;

    @Column
    public Long PAID_FLAG;

    @Column
    public String DESCR;

    @Column
    public Date START_DATE;

    @Column
    public Date END_DATE;

    @Column
    public Date NOTIFIACTION_DATE;
    
    @Column
    public Long REVENUE_STAMP;
    
}
