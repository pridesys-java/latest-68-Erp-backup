package com.pridesyserp.gr.jpa.entity;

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
@Table(name ="GR_ORDERBUDGETVAL") 
public class GrOrderbudgetval extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERBUDGETVAL_NO;

	@Column
	public Long ORDERBUDGET_NO;

	@Column
	public Long GMT_QTY;

	@Column
	public Double RATE;

	@Column
	public Double VALUE;

	@Column
	public String REMARKS;

	@Column
	public String BUDGET_BASED_NO;

	@Column
	public Long CONTRACT_NO;

	@Column
	public Long SL;

	@Column
	public Double COMMERCIAL_COST;

	@Column
	public Double COMMISSION_COST;

	@Column
	public Double AIT_COST;

	@Column
	public Double CM_COST;

	@Column
	public Double COMMISSION_COST_PCT;

	@Column
	public Double CORPORATE_COST;

	    @Transient
    public List<GrOrderbudgetvaldtl> GR_ORDERBUDGETVALDTL;

    //#IMPORT_SECTION#

} 
