package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_QTNACC")
public class GrQtnacc extends Model {

	@Id
	@Column(updatable = false)
	public Long QTNACC_NO;

	@Column
	public Long QTN_NO;

	@Column
	public String USED_PLACE;

	@Column
	public Long ITEM_NO;

	@Column
	public String ITEM_DESC;

	@Column
	public String NOTE;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public String NOMINEE_STATUS;

	@Column
	public Long UOM_NO;

	@Column
	public Long PACK_UOM_NO;

	@Column
	public Double ORDER_SL;

	@Column
	public String COLOR_CODE;

	@Column
	public Long COSTHEAD_NO;

	@Column
	public String ITEM_COLOR;

	@Column
	public Double WIDTH;

	@Column
	public Double ACT_CONSUMP;

	@Column
	public Double WASTAGE_PC;

	@Column
	public Double TOTAL_CONSUMP;

	@Column
	public Double UNIT_RATE;

	@Column
	public Double QUOTED_RATE;

	@Column
	public Double UNIT_CONVERSION;

	@Transient
	private Double AMOUNT_DEVIA;

	@Transient
	private Double AMOUNTPERPCS;

	@Transient
	private Double AMOUNTPERDZ;

}
