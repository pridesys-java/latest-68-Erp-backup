/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AC_BA")
public class AcBusinessArea extends Model{
    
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
    
}
