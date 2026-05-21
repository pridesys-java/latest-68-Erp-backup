
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "HR_LOANADVPAY_ORDERDTL")
public class HrLoanAdvPayOrderDtl extends Model{
    
    @Id
    @Column(updatable = false)
    public Long LOANADVPAY_ORDERDTL_NO;
  
    @Column
    public Long LOANADVPAY_ORDER_NO;
    
    @Column
    public Long LOANADVOFF_ORDER_NO;

    @Column
    public Long LOANADVREQ_NO;

}
