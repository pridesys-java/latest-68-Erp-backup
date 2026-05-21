package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Md. Meher Dewan
 */

@Entity
@Table(name = "AC_EFTPAYMENTDTL")
public class AcEftpaymentdtl extends Model{
    
    @Id
    @Column
    public Long EFTPAYMENTDTL_NO;
        
    @Column
    public Long EFTPAYMENT_NO;
        
    @Column
    public Long EFTSCHEDULE_NO;
        
    @Column
    public Long SUPPLIER_NO;
        
    @Column
    public Long EFT_AMT;
        
    @Column
    public Long APPROVE_BY;
        
    @Column
    public Date APPROVE_DATE;
        
    @Column
    public Long APPROVE_FLAG;
        
    @Column
    public Long STATUS_NO;
        
    @Column
    public Long NEXT_STATUS_NO;
        
    @Column
    public Long APPSET_NO;
        
    @Column
    public Long GRAND_TOTAL;
        
    @Column
    public String STAT;
       
    @Column
    public Date GL_POSTDATE;
        
    @Column
    public Long V_NO;
        
    @Column
    public Long POST_FLAG;
        

          
}
