package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_ORDER_WASHSUPPLIER")
public class GrOrderWashsupplier extends Model {

	@Id
	@Column(updatable = false)
	public Long ORDER_WASHSUPPLIER_NO;

	@Column
	public Long ORDER_SL;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long ORDER_NO;

}
