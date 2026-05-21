package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_CS_SUPPLIER")
public class InCsSupplier extends Model {

	@Id
	@Column(updatable = false)
	public Long CS_SUPPLIER_NO;

	@Column
	public Long GRAND_TOTAL;

	@Column
	public Double DISCOUNT_PCT;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long VAT_PCT;

	@Column
	public Long TAX_PCT;

	@Column
	public Long CS_NO;

	@Column
	public Long PAYMODE;

	@Column
	public Long ADD_COST;

	@Column
	public String NOTE;

	@Column
	public Long VAT_COST;

	@Column
	public Long TAX_COST;

	@Column
	public Long ADVANCE_FLAG;

	@Column
	public Long ADVANCE;

	@Column
	public Long VAT_INCLUDED_FLAG;

	@Column
	public Long TAX_INCLUDED_FLAG;

	@Column
	public Long VAT_PAYEE_FLAG;

	@Column
	public Long TAX_PAYEE_FLAG;

	@Column
	public Long ADVANCE_PCT;

	@Column
	public Long VAT_AMT;

	@Column
	public Long TAX_AMT;

}
