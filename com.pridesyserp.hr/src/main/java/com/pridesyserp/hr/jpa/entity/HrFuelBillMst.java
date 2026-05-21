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
@Table(name = "HR_FUEL_BILL_MST")
public class HrFuelBillMst extends Model{
    
    @Id
    @Column(updatable = false)
    public Long FUEL_BILL_MST_NO;

    @Column
    public String FUEL_BILL_MST_ID;

    @Column
    public Date FUEL_BILL_START_DATE;

    @Column
    public Date FUEL_BILL_END_DATE;

    @Column
    public Long FS_PROCESS;

    @Column
    public Long APPROVED_BY;

    @Column
    public String DESCR;

    @Column
    public Long PAID;
    
    
    @Transient
    public List<HrFuelBill> HrFuelBill;
    
}
