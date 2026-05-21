package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_SAMPLE_REQ_PROCESS")
public class PrSampleReqProcess extends Model {

	@Id
	@Column(updatable = false)
	public Long SAMPLE_REQ_PROCESS_NO;

	@Column
	public Long SAMPLE_REQ_NO;

	@Column
	public Long SL_NO;

	@Column
	public Long PROCESS_NO;

}
