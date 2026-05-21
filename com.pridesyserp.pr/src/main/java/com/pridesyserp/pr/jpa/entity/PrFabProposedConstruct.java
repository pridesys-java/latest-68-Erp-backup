package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_FAB_PROPOSED_CONSTRUCT")
public class PrFabProposedConstruct extends Model {

	@Id
	@Column(updatable = false)
	public Long FAB_PROPOSED_CONSTRUCT_NO;

	@Column
	public Long FAB_ANALYSIS_NO;

	@Column
	public Long ORDER_SL;

	@Column
	public Long USEDPLACE_NO;

	@Column
	public String YARN_COUNT;

	@Column
	public Long ITEM_NO;

	@Column
	public Long RATIO;

	@Column
	public Long CRIMP;

	@Column
	public Long COMPOSITION_PCT;

	@Column
	public Long COMPOSITION_NO;

	@Column
	public Long TWIST;

	@Column
	public Long PLY;

	@Column
	public Long DYEING_FLAG;

	@Column
	public String COMPOSITION_NAME;

}
