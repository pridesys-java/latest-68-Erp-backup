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
@Table(name = "AC_BA")
public class SaBusinessArea extends Model{
    
    @Id
    @Column(updatable = false)
    public Long BA_NO;

    @Column
    public Long BA_NO_PARENT;
    
    @Column
    public String BA_NAME;

    @Column
    public String DESCR;

    @Column
    public Long INACTIVE_STAT;

    @Column
    public Long MASTER_BA_FLAG;

    @Transient
    public List<AcBaUser> DTL_LIST;

    
}
