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
 * @author Md. Meher Dewan
 */

@Entity
@Table(name = "AC_EFTPAYMENT")
public class AcEftpayment extends Model{
    
    @Id
    @Column
    public Long EFTPAYMENT_NO;
        
    @Column
    @TableId
    public String EFTPAYMENT_ID;
       
    @Column
    public Date EFTPAYMENT_DATE;
        
    @Column
    public Long BANKDTL_NO;
    
    @Transient
    public List<AcEftpaymentdtl> DTL_LIST;
          
}
