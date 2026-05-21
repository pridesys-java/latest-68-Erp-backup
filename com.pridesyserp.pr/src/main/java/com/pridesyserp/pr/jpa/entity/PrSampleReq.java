package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "PR_SAMPLE_REQ")
public class PrSampleReq extends Model {

	@Id
	@Column(updatable = false)
	public Long SAMPLE_REQ_NO;

	@Column
	public String SAMPLE_REQ_ID;

	@Column
	public Date REQ_DATE;

	@Column
	public Date SAMPLE_REQUIRED_DATE;

	@Column
	public String SAMPLE_TYPE;

	@Column
	public String STYLE;

	@Column
	public String PRODUCTION_TYPE;

	@Column
	public Long FAB_ANALYSIS_NO;

	@Column
	public Long PRE_COST_NO;

	@Column
	public String FINISH_CONSTRUCTION;

	@Column
	public String CONSTRUCTION_EFF;

	@Column
	public String EMARIZING;

	@Column
	public String PRIMARY_LIGHT_SOURCE;

	@Column
	public String SECONDARY_LIGHT_SOURCE;

	@Column
	public String FINISH_TYPE;

	@Column
	public Double NO_OF_COLOR;

	@Column
	public Double GREIGE_EPI;

	@Column
	public Double GREIGE_PPI;

	@Column
	public Double GREIGE_GSM;

	@Column
	public Double FINISH_CUT_WIDTH;

	@Column
	public Double GREIGE_WIDTH_OVERALL;

	@Column
	public String REMARKS;

	@Column
	public String GREIGE_CONSTRUCTION;

	@Column
	public String PROPOSED_SHRINKAGE_WARP;

	@Column
	public String PROPOSED_SHRINKAGE_WEPT;

	@Column
	public String REF_SAMPLE;

	@Column
	public Double STATUS_NO;

	@Column
	public Double NEXT_STATUS_NO;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public String APPROVE_STATUS;


	@Transient
	public List<PrSampleReqdtl> PR_SAMPLE_REQDTL;

	@Transient
	public List<PrSampleReqProcess> PR_SAMPLE_REQ_PROCESS;

}
