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
@Table(name = "PR_FAB_ANALYSIS")
public class PrFabAnalysis extends Model {

	@Id
	@Column(updatable = false)
	public Long FAB_ANALYSIS_NO;

	@Column
	public String ANALYSIS_CODE;

	@Column
	public Date RECEIVED_DATE;

	@Column
	public Date DELIVERY_DATE;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public String REF_BUYER;

	@Column
	public Long SALES_EMP_NO;

	@Column
	public Long MARKETING_EMP_NO;

	@Column
	public String WASH_TYPE;

	@Column
	public String WEAVE;

	@Column
	public Long COMPOSITION_NO;

	@Column
	public Long ANALYSED_EPI;

	@Column
	public Long ANALYSED_PPI;

	@Column
	public String ANALYSIS_FABRIC_GSM;

	@Column
	public String STYLE;

	@Column
	public String FABRIC_TYPE;

	@Column
	public String SHADE_TYPE;

	@Column
	public String FINISH_TYPE;

	@Column
	public String PRINT_TYPE;

	@Column
	public String SHRINKAGE_WARP;

	@Column
	public String SHRINKAGE_WEFT;

	@Column
	public String PROCESS_ROUTE;

	@Column
	public Long GROWTH_PCT;

	@Column
	public Long RECOVERY_PCT;

	@Column
	public Long ELONGATION_PCT;

	@Column
	public Long TEAR_FROM;

	@Column
	public Long TEAR_TO;

	@Column
	public Long TEAR_UOM_NO;

	@Column
	public Long TENSILE_FROM;

	@Column
	public Long TENSILE_TO;

	@Column
	public Long TENSILE_UOM_NO;

	@Column
	public Long WARP_SLUB_LENGTH;

	@Column
	public Long WARP_PAUSE_LENGTH;

	@Column
	public Long WARP_SLUB_DIA;

	@Column
	public Long WARP_FILAMENT_NO;

	@Column
	public Long WEPT_SLUB_LENGTH;

	@Column
	public Long WEPT_PAUSE_LENGTH;

	@Column
	public Long WEPT_SLUB_DIA;

	@Column
	public Long WEPT_FILAMENT_NO;

	@Column
	public Long PROPOSED_EPI;

	@Column
	public Long PROPOSED_PPI;

	@Column
	public Long PROPOSED_FINISH_WIDTH;

	@Column
	public String PROPOSED_GSM;

	@Column
	public Long PROPOSED_REED_COUNT;

	@Column
	public Long PROPOSED_ENDS_DENT;

	@Column
	public Long PROPOSED_TOTAL_ENDS;

	@Column
	public String PROPOSED_FABRIC_COMPOSITION;

	@Column
	public String PROPOSED_WEAVE;

	@Column
	public Long PROPOSED_GREY_FABRIC_WIDTH;

	@Column
	public Long PROPOSED_FINISH_FABRIC_WIDTH;

	@Column
	public String PROPOSED_SHRINKAGE_WARP;

	@Column
	public String PROPOSED_SHRINKAGE_WEPT;

	@Column
	public String PROPOSED_SPECIAL_NOTE;

	@Column
	public Long CONSIDERED_GRAY_EPI;

	@Column
	public Long CONSIDER_GREY_PPI;

	@Column
	public Long ANALYSIS_TYPE_NO;

	@Column
	public String DYEING_TYPE;

	@Column
	public Long EXISTING_CLOSER_ITEM_NO;

	@Column
	public String COMPOSITION_NAME;

	@Column
	public Double STATUS_NO;

	@Column
	public Double NEXT_STATUS_NO;

	@Column
	public Long APPROVE_FLAG;

	@Column
	public String APPROVE_STATUS;

	@Column
	public String CONSTRUCTION_NAME;

	@Column
	public String PROPOSED_CONSTRUCTION_NAME;

	@Transient
	public List<PrFabAnalysisProcess> PR_FAB_ANALYSIS_PROCESS;

	@Transient
	public List<PrFabAnalysisConstruct> PR_FAB_ANALYSIS_CONSTRUCT;

	@Transient
	public List<PrFabProposedConstruct> PR_FAB_PROPOSED_CONSTRUCT;

}
