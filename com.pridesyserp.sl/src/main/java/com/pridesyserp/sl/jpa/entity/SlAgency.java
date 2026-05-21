package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_AGENCY")
public class SlAgency extends Model {

	@Id
	@Column(updatable = false)
	public Long AGENCY_NO;

	@Column
	public String AGENCY_NAME;

}
