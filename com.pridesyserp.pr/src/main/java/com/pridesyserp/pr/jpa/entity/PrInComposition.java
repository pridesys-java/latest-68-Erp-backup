package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_COMPOSITION")
public class PrInComposition extends Model {

	@Id
	@Column(updatable = false)
	public Long COMPOSITION_NO;

	@Column
	public String COMPOSITION_NAME;

	@Column
	public Long ORDER_SL;

}
