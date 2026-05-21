package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "PR_MACHINE")
public class PrMachine extends Model {

	@Id
	@Column(updatable = false)
	public Long MACHINE_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String DESCR;

	@Column
	public String QTY_TYPE;

	@Column
	public Long INACTIVE_FLAG;

	@Column
	public Long OP_QTY;

	@Column
	public String QTY_ON;

	@Column
	public String MACHINE_NAME;

	@Column
	public Long REPORT_SL;

	@Column
	public Long MAX_QTY_PER_SHIFT;

	@Column
	public String MC_TYPE;

	@Column
	public Long MC_COMPANY_NO;

	@Column
	public Long SL_NO;

	@Column
	public Long RATE;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long CUR_NO;

	@Column
	public String MACHINE_ID;

	@Column
	public Long MACHINE_CATEGORY_NO;

	@Column
	public Long RUNNING_SPINDLE_NO;

	@Column
	public Long RPM;

	@Column
	public String MACHINE_SECTION;

	@Column
	public Long TM;

	@Column
	public Long TPI;

	@Column
	public Long EFFICIENCY;

	@Column
	public Long JOBLOC_NO;

	@Transient
	public List<PrMachinefg> PR_MACHINEFG;
}
