/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SA_REPORT_FORMAT")
public class SaReportFormat extends Model{
    
    @Id
    @Column(updatable = false)
    public Long SL_NO;

    @Column
    public String FORMAT_NAME;

    @Column
    public String FORMAT_SHORT_NAME;
    
    @Column
    public String ACTIVE_STATUS;

    @Column
    public String DEFAULT_FLAG;

     
}
