package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_ORDERTERMS")
public class HcOrderterms extends Model {

	@Id
	@Column(updatable = false)
	public Long ORDERTERMS_NO;

	@Column
	public Long TERMSCONDITION_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Long ORDER_NO;

}
