package com.pridesyserp.sa.jpa.entity;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "SA_COMP_REPFOOTER")
public class SaCompRepfooter extends Model{
    @Id
    @Column(updatable = false)
    Long COMP_REPFOOTER_NO;

    @Column
    Long SUBMENU_NO;

    @Column
    String HEADER1;

    @Column
    String HEADER2;

    @Column
    String HEADER3;
    
}
