package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_ORDERFABCONSUMCOST")
public class GrOrderfabConsumeCost extends Model {

	@Id
	@Column(updatable = false)
	public Long ORDERFABCONSUMCOST_NO;

	@Column
	public Long ORDERFABCONSUMDTL_NO;

	@Column
	public Long ORDERFAB_COSTHEAD_NO;

	@Column
	public Long COST_RATE;

	@Column
	public Long WASTAGE_PCT;

}
