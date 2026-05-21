package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_WASHTEAR")
public class InWashtear extends Model {

	@Id
	@Column(updatable = false)
	public Long WASHTEAR_NO;

	@Column
	public Long LOOKUP_NO;

	@Column
	public Long WASH_TYPE_NO;

	@Column
	public String WASH_TYPE_NAME;

	@Column
	public String TEAR_STRENGTH_WITH_STONE;

	@Column
	public String TEAR_STRENGTH_WITHOUT_STONE;

	@Column
	public Long ITEM_NO;

}
