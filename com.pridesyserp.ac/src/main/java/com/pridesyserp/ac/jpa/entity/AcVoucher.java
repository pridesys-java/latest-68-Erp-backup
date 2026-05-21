/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name = "AC_VOUCHER")
public class AcVoucher extends Model{
    
    @Id
    @Column
    public Long V_NO;
    
    @TableId
    @Column
    public String V_ID;
       
    @Column
    public Long VTYPE_NO;
        
    @Column
    public String NARRATION;
       
    @Column
    public Long POST_FLG;
        
    @Column
    public Long OP_PERIODNO;
        
    @Column
    public Date V_DATE;
        
    @Column
    public String MODULE;
       
    @Column
    public String VOID_FLAG;
       
    @Column
    public Long CHECK_FLAG;
        
    @Column
    public Long CHECK_BY;
        
    @Column
    public Date CHECK_DATE;
        
    @Column
    public Long POST_BY;
        
    @Column
    public Date POST_DATE;
        
    @Column
    public String FILE_EXT;
       
    @Column
    public Long FILE_SIZE;
        
    @Column
    public String ATTACH_FILE_NAME;
       
    @Column
    public Long ATTACH_FILE_NO;
        
    @Column
    public Date OLD_V_DATE;
        
    @Column
    public Long OTHER_SRC_JOURNAL;
        
    @Column
    public Long QJ_NO;
        
    @Column
    public Long MCQJ_V_NO;
        
    @Column
    public String GRP_V_ID;
       
    @Column
    public Long PAID_TO;
        
    @Column
    public Long RECEIVE_FROM;
        
    @Column
    public Long REF_V_NO;
        
    @Column
    public String ANAN_V_ID;
       
//    @Column
//    public Long OLD_VOUCHERID;
    
    @Transient
    public List<AcVoucherdtl> DTL_LIST;
    
}
