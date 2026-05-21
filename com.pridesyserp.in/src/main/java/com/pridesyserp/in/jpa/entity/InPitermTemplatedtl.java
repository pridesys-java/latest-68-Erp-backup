package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_PITERM_TEMPLATEDTL")
public class InPitermTemplatedtl extends Model {

	@Id
	@Column(updatable = false)
	public Long SLDTL_NO;

	@Column
	public Long TEMPLATE_NO;

	@Column
	public Long TSET_NO;

	@Column
	public String TERM_NAME;

	@Column
	public String DESCR;

	@Column
	public Long ACTIVE_STATUS;

}
