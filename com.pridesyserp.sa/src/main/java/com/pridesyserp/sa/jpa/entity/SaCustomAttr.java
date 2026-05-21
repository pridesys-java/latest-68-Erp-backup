/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SA_CUSTOM_ATTR")
public class SaCustomAttr extends Model{
    @Id
    @Column(updatable = false)
    public Long ATTR_NO;

    @Column
    public String DESCRIPTION;
    
    @Column
    public String TABLE_NAME;

    @Column
    public String COLUMN_NAME;

    @Column
    public String DISPLAY_NAME;

    @Column
    public String DATA_TYPE_NO;

    
    @Column
    public Long ARRAY_FLAG;
    
    @Column
    public Long REQUIRED_FLAG;

    @Column
    public String DEFAULT_VALUE;
    
    @Column
    public String ARRAY_LIST;

    @Column
    public Long ACTIVE_STAT;

    @Column
    public Long ALL_COMPANY_FLAG;
    
    @Column
    public String TECHNICAL_DESCRIPTION;
    
    @Transient
    public List<SaCustomAttrData> SaCustomAttrData;
    
    
}
