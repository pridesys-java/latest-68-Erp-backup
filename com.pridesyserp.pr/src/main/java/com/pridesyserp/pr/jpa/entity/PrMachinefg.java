package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "PR_MACHINEFG")
public class PrMachinefg extends Model {

	@Id
	@Column(updatable = false)
	public Long MACHINEFG_NO;

	@Column
	public Long MACHINE_NO;

	@Column
	public Long BOM_NO;

	@Column
	public String FORMULA;

	@Column
	public String FORMULA_DESCR;

	@Column
	public String PRD_ITEM_ALIAS;

	@Column
	public Long ITEM_NO;

	@Column
	public Long READING_FACTOR;

	@Column
	public String ROUND_TYPE;

	@Column
	public Long ROUND_FACTOR;

	@Column
	public Long MACHINEFG_OP_QTY;

	@Column
	public Long TARGET_MANPOWER;

	@Column
	public Long QTY_PER_FG_UOM;

	@Column
	public Long START_TIME;

	@Column
	public Long END_TIME;

	@Column
	public Long MACHINEFG_QTY;

	@Column
	public String MACHINEFG_DESCR;

	@Column
	public Long OVERHEAD;

	@Column
	public String OVERHEAD_TYPE;
	
	@Transient
	public List<PrFgformuladtl> PR_FGFORMULADTL;
	
	@Transient
	public List<PrInItemcost> IN_ITEMCOST;

}
