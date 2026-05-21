package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_RAWITEM_COST")
public class HcRawitemCost extends Model {

	@Id
	@Column(updatable = false)
	public Long RAWITEM_COST_NO;

	@Column
	public Long COST_NO;

	@Column
	public Long CONS_NO;

	@Column
	public Long USED_PLACE;

	@Column
	public Double USED_PCT;

	@Column
	public Double QUANTITY;

	@Column
	public Long ITEM_NO;

	@Column
	public Long UOM_NO;

	@Column
	public Double RATE;

	@Column
	public String REMARKS;

}
