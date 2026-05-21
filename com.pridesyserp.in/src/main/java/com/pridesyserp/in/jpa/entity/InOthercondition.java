package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_OTHERCONDITION")
public class InOthercondition extends Model {

	@Id
	@Column(updatable = false)
	public Long IN_OCONDITION_NO;

	@Column
	public Long PURCONTRACT_NO;

	@Column
	public Long CONDITION_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public String CONDITION_TERM_NAME;

}
