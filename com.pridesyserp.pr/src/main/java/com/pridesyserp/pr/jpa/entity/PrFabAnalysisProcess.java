package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_FAB_ANALYSIS_PROCESS")
public class PrFabAnalysisProcess extends Model {

	@Id
	@Column(updatable = false)
	public Long FAB_ANALYSIS_PROCESS_NO;

	@Column
	public Long FAB_ANALYSIS_NO;

	@Column
	public Long ORDER_SL;

	@Column
	public Long PROCESS_NO;

}
