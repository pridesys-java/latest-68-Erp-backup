
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "PF_ADVANCE_PAYMENT")
public class PfAdvancePayment extends Model{

    @Id
    @Column(updatable = false)
    public Long ADVANCE_PAYMENT_NO;
    
    @Column
    @TableId
    public String ADVANCE_PAYMENT_ID;

    @Column
    public Long EMP_NO;

    @Column
    public Long PERIOD_NO;

    @Column
    public Long CURR_PRINCIPAL;

    @Column
    public Long CURR_INTEREST;

    @Column
    public Date ADV_PAYMENT_DATE;

    @Column
    public Long PAYABLE_PRINCIPAL;

    @Column
    public Long PAYABLE_INTEREST;

    @Column
    public Long PAID_PRINCIPAL;

    @Column
    public Long APPROVE_BY;

    @Column
    public String REMARKS;

    @Column
    public Date ADV_APPLY_DATE;

    @Column
    public Long PAID_INTEREST;

    @Column
    public Long PAYABLE_PCT;

    @Column
    public Long PAID_PCT;

    @Column
    public String RETURN_TYPE;

    @Column
    public String MEMO_NO;
    
    @Column
    public Long PAID_FLAG;

    @Column
    public Date PAYMENT_DATE;

    @Column
    public Date MEMO_DATE;

    @Column
    public Long OPENING_PRINCIPAL;

    @Column
    public Long TOT_SAL;

    @Column
    public Long TOT_COLLECTION;
    
    @Column
    public Long OPENING_INTEREST;

    @Column
    public Long INTEREST;
    
    
    @Transient
    public Long TOT_PAYABLE;
    
    @Transient
    public Long TOT_BAL;

    //#IMPORT_SECTION#

}
