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
@Table(name ="GR_ORDERBUDGETCOSTDTL") 
public class GrOrderbudgetcostdtl extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERBUDGETCOSTDTL_NO;

	@Column
	public Long ORDERBUDGETCOST_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Double WASTAGE_PCT;

	@Column
	public Double CONSUMPTION_PCT;

	@Column
	public Long GSM_MAX;

	@Column
	public Long GSM_MIN;

	@Column
	public String ITEM_COLOR;

	@Column
	public String COLOR_CODE;

	@Column
	public String STRIPE_MEASUREMENT;

	@Column
	public String NOTE;

	@Column
	public Double COST_RATE;

	
    //#IMPORT_SECTION#

} 
