package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_CONDITION")
public class SlCondition extends Model {

	@Id
	@Column(updatable = false)
	public Long CONDITION_NO;

	@Column
	public String CONDITION_NAME;

	@Column
	public String CONDITION_ID;

}
