package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_BUYERSEASON")
public class HcBuyerseason extends Model {

	@Id
	@Column(updatable = false)
	public Long BUYERSEASON_NO;

	@Column
	public Long BUYER_NO;

	@Column
	public String SEASON_CODE;

	@Column
	public String SEASON_NAME;

}
