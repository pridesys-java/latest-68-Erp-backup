package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HC_COST")
public class HcCost extends Model {

	@Id
	@Column(updatable = false)
	public Long COST_NO;

	@Column
	public String COST_ID;

	@Column
	public Date COST_DATE;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long BUYERSEASON_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long BUYER_NO;

	@Column
	public Long ACC_HOLDER_NO;

	@Column
	public Long ORDER_QTY;

	@Column
	public Double OVERHEAD_COST_PCT;

	@Column
	public Double OVERHEAD_COST;

	@Column
	public Double MARGIN_PCT;

	@Column
	public Double MARGIN;

	@Column
	public Double DEPRICIATION_PCT;

	@Column
	public Double DEPRICIATION_COST;

	@Column
	public Double COMMISSION_PCT;

	@Column
	public Double COMMISSION_COST;

	@Column
	public String DESCRIPTION;

	@Column
	public Double WASTAGE_PCT;

	@Transient
	public List<HcCostdtl> HC_COSTDTL;

	@Transient
	public List<HcRawitemCost> HC_RAWITEM_COST;

}
