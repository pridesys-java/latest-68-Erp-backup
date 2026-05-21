package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_PITERM_SETUP")
public class InPitermSetup extends Model {

	@Id
	@Column(updatable = false)
	public Long TSET_NO;

	@Column
	public String TERM_NAME;

	@Column
	public String DESCR;

}
