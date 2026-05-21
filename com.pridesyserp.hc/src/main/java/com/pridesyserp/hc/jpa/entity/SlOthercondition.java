package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_OTHERCONDITION")
public class SlOthercondition extends Model {

	@Id
	@Column(updatable = false)
	public Long SL_OCONDITION_NO;

	@Column
	public Long SL_CONTRACT_NO;

	@Column
	public Long CONDITION_NO;

	@Column
	public String DESCRIPTION;

}
