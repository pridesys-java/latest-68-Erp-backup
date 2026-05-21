package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_SAMPLE_TRACKDTL")
public class HcSampleTrackdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long SAMPLE_TRACKDTL_NO;

	@Column
	public Long SAMPLE_TRACK_NO;

	@Column
	public Long SAMPLETRACK_ACTION_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Date ACTION_DATE;

	@Column
	public Long ACTION_BY;

	@Column
	public Date ACT_ACTION_DATE;

	@Column
	public String RESULT;

	@Column
	public String DELAY_RESON;

}
