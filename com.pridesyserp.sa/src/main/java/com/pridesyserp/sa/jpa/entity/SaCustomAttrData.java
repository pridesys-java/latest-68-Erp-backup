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
@Table(name = "SA_CUSTOM_ATTR_DATA")
public class SaCustomAttrData extends Model{
    
    @Id
    @Column(updatable = false)
    public Long ATTR_DATA_NO;

    @Column
    public Long ATTR_NO;
    
    @Column
    public Long DATA_ROW_ID;

    @Column
    public String DATA_VALUE;

    @Column
    public Long ACTIVE_STAT;

    
}
