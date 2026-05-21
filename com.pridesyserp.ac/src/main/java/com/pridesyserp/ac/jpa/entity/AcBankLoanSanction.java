/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author masum
 */
@Entity
@Table(name = "AC_BANKLOAN_SANCTION")
public class AcBankLoanSanction extends Model {

    @Id
    @Column
    public Long BANKLOAN_SANCTION_NO;
    @Column
    public String BANKLOAN_SANCTION_ID;
    @Column
    public Long BANK_NO;
    @Column
    public Long LOAN_TYPE_NO;
    @Column
    public Long LOAN_NATURE;
    @Column
    public Long LOAN_CATEGORY;
    @Column
    public Long LOAN_SANCTION_AMT;
    @Column
    public Date SANCTION_DATE;
    @Column
    public Long FUNDED;

    @Transient
    public List<BankLoan> BANK_LOAN_DTL_LIST;

}
