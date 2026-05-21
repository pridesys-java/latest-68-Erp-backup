package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_BUYERSTYLE")
public class HcBuyerstyle extends Model {

	@Id
	@Column(updatable = false)
	public Long BUYERSTYLE_NO;

	@Column
	public String BUYERSTYLE_ID;

	@Column
	public Long BUYER_NO;

	@Column
	public String STYLE;

	@Column
	public Long OG_NO;

	@Column
	public Double ACTIVE_STAT;

}
