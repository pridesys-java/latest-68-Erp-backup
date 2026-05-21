package com.pridesyserp.kn.jpa.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name = "GR_QTNQTYDTL")
public class GrQtnDtl extends Model {

	@Id
	@Column(updatable = false)
	public Long QTNQTYDTL_NO;

	@Column
	public Long QTN_NO;

	@Column
	public Long LOT;

	@Column
	public String PO_NO;

	@Column
	public Date DELIVERY_DATE;

	@Column
	public Long QUANTITY;

	@Column
	public Long DELIVERY_MODE;

	@Column
	public Long WEEK_NO;
}
