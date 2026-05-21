package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_SAMPLETRACK_ACTION")
public class HcSampletrackAction extends Model {

	@Id
	@Column(updatable = false)
	public Long SAMPLETRACK_ACTION_NO;

	@Column
	public String ACTION_NAME;

}
