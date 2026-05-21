/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name = "AC_VOUCHERDTL")
public class AcVoucherdtl extends Model{
    
    @Id
    @Column
    public Long VDTL_NO;
        
    @Column
    public Long V_NO;
        
    @Column
    public Long ACC_NO;
        
    @Column
    public String NARRATION;
       
    @Column
    public Long DR;
        
    @Column
    public Long CR;
        
    @Column
    public String CHEQUE_NO;
       
    @Column
    public Date CHEQUE_DATE;
        
    @Column
    public String BANK_NAME;
       
    @Column
    public String BANK_ACCNO;
       
    @Column
    public Long COST_NO;
        
    @Column
    public Long IN_BILL_NO;
        
    @Column
    public String CREDIT_CARD_NO;
       
    @Column
    public Long CUR_NO;
        
    @Column
    public Long EXCHANG_RATE;
        
    @Column
    public String VOID_FLAG;
       
    @Column
    public Long ALLOCATION_FLAG;
        
    @Column
    public Long FUND_DISTRIBUTION_NO;
        
    @Column
    public Long COST_UPD_ONLY_FLG;
        
    @Column
    public Long BA_NO;
        
    @Column
    public Long CTRL_ACC_FLG;
        
    @Column
    public Long QJ_ACC_FLG;
        
    @Column
    public Long QJDTL_NO;
        
    @Column
    public String CHK_REC_NO;
       
    @Column
    public Date CHK_REC_DATE;
        
    @Column
    public Date CHK_DEP_DATE;
        
    @Column
    public Date CHK_VOID_DATE;
        
    @Column
    public String CHK_DESCRIPTION;
       
    @Column
    public Long REF_NO;
        
//    @Column
//    public Long OLD_VDTL_NO;
    
}
