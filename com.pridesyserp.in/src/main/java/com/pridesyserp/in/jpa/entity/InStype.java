package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_STYPE")
public class InStype extends Model {

	@Id
	@Column(updatable = false)
	public Long S_TYPE_NO;

	@Column
	public String TYPE_NAME;

	@Column
	public String DESCR;

	@Column
	public Long ACC_NO;

}
