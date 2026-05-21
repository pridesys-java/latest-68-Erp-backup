package com.pridesyserp.sl.jpa.entity;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name="SL_PAYMODE")
public class SlPayMode extends Model {
    @Id
	@Column(updatable = false)
    public Long PAYMODE_NO;
        
    @Column
    public String PAYMODE_NAME;
       
    @Column
    public Long ACTIVE_STATUS;
        
    @Column
    public Long IF_FREIGHT_OWN_COST;
        
    @Transient
    public List<SlPayModeDtl> DTL_LIST;

}

