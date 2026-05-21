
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
@Table(name = "HR_LOANADVOFF_ORDERDTL")
public class HrLoanadvoffOrderDtl extends Model{
    
    @Id
    @Column(updatable = false)
    public Long LOANADVOFF_ORDERDTL_NO;

    @Column
    public Long LOANADVOFF_ORDER_NO;

    @Column
    public Long LOANADVREQ_NO;

    @Column
    public String DESCR;

}
