/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name = "AC_EFTSCHEDULE")
public class AcEftschedule extends Model{
    
    @Id
    @Column
    public Long EFTSCHEDULE_NO;
        
    @Column(updatable = false)
    public String EFTSCHEDULE_ID;
       
    @Column
    public Date EFTSCHEDULE_DATE;
        
    @Column
    public Long SCHEDULE_AMT;
        
    @Column
    public Long EFTREQ_NO;
        
    @Column
    public Long EFTREQDTL_NO;
        
    @Column
    public Long SUPPLIER_NO;
        
    @Column
    public Long APPROVE_BY;
        
    @Column
    public Date APPROVE_DATE;
        
    @Column
    public Long APPROVE_FLAG;
        
    @Column
    public Long STATUS_NO;
        
    @Column
    public Long NEXT_STATUS_NO;
        
    @Column
    public Long GRAND_TOTAL;
        
    @Column
    public String STAT;
       
    @Column
    public Long APPSET_NO;
    
    @Transient
    public Long TOTAL_AMT;
          
}
