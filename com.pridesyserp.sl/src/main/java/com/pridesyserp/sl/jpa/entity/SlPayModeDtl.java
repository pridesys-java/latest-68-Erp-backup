package com.pridesyserp.sl.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name="SL_PAYMODEDTL")
public class SlPayModeDtl extends Model{
    @Id
	@Column(updatable = false)
    public Long PAYMODEDTL_NO;
        
    @Column
    public Long PAYMODE_NO;
        
    @Column
    public String PAYMODEDTL_NAME;
       
    @Column
    public Long ACTIVE_STATUS;
        
    @Column
    public Long IF_FREIGHT_OWN_COST;
        
    @Column
    public Double CHARGE;
        

}