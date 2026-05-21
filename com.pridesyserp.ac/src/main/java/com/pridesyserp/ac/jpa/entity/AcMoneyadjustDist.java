/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.*;
import java.sql.Date;
import java.util.List;

/**
 *
 * @author Kawshik Banerjee
 */
@Entity
@Table(name = "AC_MONEYADJUST_DIST")
public class AcMoneyadjustDist extends Model{
    
    @Id
    @Column(updatable = false)
    public Long MONEYADJUST_DIST_NO;

    @Column
    public Long ACC_NO;

    @Column
    public Long BA_NO;

    @Column
    public String BANK_ACCNO;

    @Column
    public String BANK_NAME;

    @Column
    public Date CHEQUE_DATE;

    @Column
    public Long CHEQUE_NO;

    @Column
    public Date CHK_DEP_DATE;

    @Column
    public String CHK_DESCRIPTION;

    @Column
    public Date CHK_REC_DATE;

    @Column
    public String CHK_REC_NO;

    @Column
    public Date CHK_VOID_DATE;

    @Column
    public Long COST_NO;

    @Column
    public Long CR;

    @Column
    public Long CURRENCY_NO;

    @Column
    public String DESCR;

    @Column
    public Long DR;

    @Column
    public String DR_CR_TYPE;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Long MONEYADJUST_MSTR_NO;

    @Column
    public Date TRAN_DATE;
}
