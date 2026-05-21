/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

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
@Table(name = "AC_CHARTPRIV")
public class AcChartpriv extends Model{
    
    @Id
    @Column(updatable = false)
    public Long CHARTPRIV_NO;
    
    @Column
    public String CHARTPRIV_ID;

    @Column
    public Date GRAND_DATE;

    @Column
    public Long USER_NO;

    @Column
    public Long ACC_NO;
    
    @Column
    public String DESCR;

    @Column
    public Long PARENT_ACC_NO;
    
}
