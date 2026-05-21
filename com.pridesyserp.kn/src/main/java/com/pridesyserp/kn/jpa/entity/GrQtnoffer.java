package com.pridesyserp.kn.jpa.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name = "GR_QTNOFFER")
public class GrQtnoffer extends Model {
	@Id
	@Column(updatable = false)
	public Long QTNOFFER_NO;

	@Column
	public Long QTN_NO;

	@Column
	public Long OFFER_NO;

	@Column
	public Date OFFER_DATE;

	@Column
	public Long OFFER_PRICE;

	@Column
	public Long OFFER_UNIT;

	@Column
	public Long STATUS;

	@Column
	public String REMARKS;
}
