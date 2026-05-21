package com.pridesyserp.kn.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "KN_DEMANDFABDTL")
public class KnDemandfabdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long DEMANDFABDTL_NO;

	@Column
	public Long DEMANDITEM_NO;

	@Column
	public Long ORDERSIZEDTL_NO;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Long USEDPLACE_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long UOM_NO;

	@Column
	public String ITEM_COLOR;

	@Column
	public String GMT_SIZE;

	@Column
	public String ITEM_SIZE;

	@Column
	public Long GMT_QTY;

	@Column
	public Double REQUIRED_QTY;

	@Column
	public Long ORDER_NO;

	@Column
	public Long DEMANDORDER_NO;

	@Column
	public Long DIA;

	@Column
	public Long FORMATION_TYPE;

	@Column
	public Long GSM;

	@Column
	public Long DYEING_TYPE;

	@Column
	public Double MARKET_RATE;

	@Column
	public Double UNIT_CONVERSION;

	@Column
	public Double WEIGHT_PER_UNIT;

	@Column
	public Long SIZE_LENGTH;

	@Column
	public Long SIZE_WIDTH;

	@Column
	public Double PCS_REQ_QTY;
	
	@Column
	public Double REQUIRED_QTY_YARN;
	
	@Column
	public Double SAMPLEFAB_QTY;

}
