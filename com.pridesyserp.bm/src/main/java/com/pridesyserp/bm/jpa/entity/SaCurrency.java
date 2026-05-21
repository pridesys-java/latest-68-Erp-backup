/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.bm.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "")
public class SaCurrency extends Model {
    @Id
    @Column(updatable = false)
    public Long CUR_NO;

    @Column
    public String CUR_NAME;
    
    @Column
    public String CUR_ID;

    @Column
    public String SYMBOL;

    @Column
    public String ISO_CODE;

    @Column
    public Long BASE_FLAG;

    
    @Column
    public String UNIT_NAME;
    
    
    @Column
    public String BASE_FLAG_LC;


}
