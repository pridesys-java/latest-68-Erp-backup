/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_QTNQTYDTL")
public class GrQtnDtl extends Model{
    
    @Id
    @Column(updatable = false)
    public Long QTNQTYDTL_NO;

    @Column
    public Long QTN_NO;

    @Column
    public Long LOT;

    @Column
    public String PO_NO;

    @Column
    public Date DELIVERY_DATE;

    @Column
    public Long QUANTITY;

    @Column
    public Long DELIVERY_MODE;

    @Column
    public Long WEEK_NO;
    
    
}
