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
@Table(name = "SA_WITHHOLDTAXSLAB")
public class SaWithHoldingTaxSlab extends Model{
    
    @Id
    @Column(updatable = false)
    public Long SLAB_NO;

    @Column
    public Long POL_NO;
    
    @Column
    public Long LOW_R;

    @Column
    public Long HI_R;

    @Column
    public Long PERS;

    
}
