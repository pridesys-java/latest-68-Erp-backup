
package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.anotation.TableId;
import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author rajuanul
 */
@Entity
@Table(name = "IN_WORKORDER_ADD_CHARGE")
public class InWorkorderAddCharge extends Model{
    
    @Id
    @Column(updatable = false)
    public Long WORKORDER_ADD_CHARGE_NO;
    
    @Column
    public Long WO_NO;
    
    @Column
    public Long SUPPLIER_NO;
    
    @Column
    public Long ADDITIONAL_CHARGE_NO;
    
    @Column
    public Long CHARGE_ID;
    
    @Column
    public Long ACC_NO;
    
    @Column
    public Double AMOUNT;
    
    @Column
    public String NOTE;
    
    @Column
    public String ADDITIONAL_CHARGE_PAYEE_FLAG;
    
    @Transient
    public Long ADDITIONAL_CHARGE_PAYEE_FLAG_CTRL;
    
    @Transient
    public String CHARGE_TERM;
    
    @Transient
    public Long TOTAL_BASE_VALUE;
    
    @Transient
    public String WORKORDER_ADD_CHARGE_ID;
    
}
