package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model; 
import com.pridesyserp.core.anotation.*;
import java.util.Date; 
import java.util.List; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name ="GR_ORDERBUDGETCOST") 
public class GrOrderbudgetcost extends Model{ 
    
	@Id
	@Column(updatable = false)
	public Long ORDERBUDGETCOST_NO;

	@Column
	public Long ORDERBUDGETDTL_NO;

	@Column
	public Long ORDERFAB_COSTHEAD_NO;

	@Column
	public Double COST_RATE;

	@Column
	public Double WASTAGE_PCT;
	
	@Column
	public Double UOM_NO;
        

} 
