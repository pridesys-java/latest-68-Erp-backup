package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_SITERM")
public class SlSiterm extends Model {

	@Id
	@Column(updatable = false)
	public Long SITERM_NO;

	@Column
	public String TNAME;

	@Column
	public String DESCRIPTION;

	@Column
	public Long SI_NO;

}
