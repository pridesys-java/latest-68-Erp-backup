package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_BUYERDEPT")
public class HcBuyerdept extends Model {

	@Id
	@Column(updatable = false)
	public Long BUYERDEPT_NO;

	@Column
	public Long BUYER_NO;

	@Column
	public String BUYERDEPT_NAME;

	@Column
	public Long ACC_HOLDER_NO;

}
