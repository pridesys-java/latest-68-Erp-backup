/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.jpa.entity;

/**
 *
 * @author Sohel Ahmed
 */
import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_ACCDEFLOC")
public class KnAccdefloc extends Model {

    @Id
    @Column(updatable = false)
    public Long ACCDEFLOC_NO;

    @Column
    public Long BUYER_NO;

    @Column
    public Long OUR_REF_NO;

    @Column
    public String ITEM_COLOR;

    @Column
    public Long ITEM_NO;

    @Column
    public Long BU_NO;

    @Column
    public Long LOCATION_NO;

    //#IMPORT_SECTION#
}

