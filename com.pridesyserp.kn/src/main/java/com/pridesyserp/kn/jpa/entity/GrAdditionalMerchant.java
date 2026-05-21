package com.pridesyserp.kn.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name = "GR_ADDITIONAL_MERCHANT")
public class GrAdditionalMerchant extends Model {

	@Id
	@Column(updatable = false)
	public Long ADDITIONAL_MERCHANT_NO;

	@Column
	public Long MERCHAN_USER_NO;
}