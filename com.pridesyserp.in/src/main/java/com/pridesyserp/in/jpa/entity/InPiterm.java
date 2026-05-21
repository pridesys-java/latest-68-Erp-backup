package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_PITERM")
public class InPiterm extends Model {

	@Id
	@Column(updatable = false)
	public Long TERM_NO;

	@Column
	public Long SUPPOFFER_NO;

	@Column
	public String TERM_NAME;

	@Column
	public String DESCR;

}
