/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.kn.jpa.entity;

/**
 *
 * @author Md. Muhaiminul Islam
 */
import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_ORDERSIZE")
public class GrOrdersize extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDERSIZE_NO;

    @Column
    public Long ORDER_NO;

    @Column
    public String GMT_SIZE;

    @Column
    public Long ORDER_SL;

    @Column
    public Long BOOK_ORDER_QTY;

    @Column
    public String ORDER_GROUP_NAME;

    @Column
    public Double DIA;

    @Column
    public Double STITCH_LENGTH;

    @Column
    public Double GAUGE;

    @Column
    public Long FORMATION_TYPE;

    //#IMPORT_SECTION#
}

