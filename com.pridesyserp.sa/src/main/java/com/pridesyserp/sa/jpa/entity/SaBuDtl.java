/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_BUDTL")
public class SaBuDtl extends Model {
    
    @Id
    @Column(updatable = false)
    public Long BUDTL_NO;
    
    @Column(updatable = false)
    public Long BU_NO;

    @Column
    public String DESCR;
    
    @Column
    public Long IN_CHARGE_TYPE;
    
    @Column
    public Long EMP_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Date START_DATE;
    
    @Column
    public Date END_DATE;

    @Column
    public Long ACTIVE_STAT;
    
}
