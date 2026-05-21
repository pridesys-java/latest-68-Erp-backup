package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_SUPPLIERBANK")
public class InSupplierBank extends Model {

	@Id
	@Column(updatable = false)
	public Long SL_NO;

	@Column
	public Long BANKDTL_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long BANK_NO;

}
