package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_BUYERCOUNTRY")
public class HcBuyercontry extends Model {

	@Id
	@Column(updatable = false)
	public Long BUYERCOUNTRY_NO;

	@Column
	public Long BUYER_NO;

	@Column
	public Long COUNTRY_NO;

	@Column
	public String COUNTRY_CODE;

	@Column
	public String ADDRESS;

	@Column
	public Long PORT_NO;

	@Column
	public String SHIPPING_MARK;

	@Column
	public String CONSINEE_ADDRESS;

	@Column
	public String CARGO_SHIP_ADDRESS;

}
