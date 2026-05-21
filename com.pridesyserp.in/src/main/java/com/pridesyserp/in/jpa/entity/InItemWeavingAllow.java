package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_ITEM_WEAVING_ALLOW")
public class InItemWeavingAllow extends Model {

	@Id
	@Column(updatable = false)
	public Long ITEM_WEAVING_ALLOW_NO;

	@Column
	public String ITEM_WEAVING_ALLOW_ID;

	@Column
	public Long ITEM_NO;

	@Column
	public Double ALLOW_FROM;

	@Column
	public Double ALLOW_TO;

	@Column
	public Double PCT;

}
