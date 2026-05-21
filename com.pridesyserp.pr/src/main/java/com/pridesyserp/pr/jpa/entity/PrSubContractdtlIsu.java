package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_SUB_CONTRACTDTL_ISU")
public class PrSubContractdtlIsu extends Model {

	@Id
	@Column(updatable = false)
	public Long SUBISU_DTL_NO;

	@Column
	public Long SUBISU_NO;

	@Column
	public Long ROLL_REF_NO;

	@Column
	public Long PROGRAM_NO;

	@Column
	public Long ISU_QTY;

	@Column
	public String DESCR;

	@Column
	public Long BEAM_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long TRANSFER_FLAG;

	@Column
	public Date TRN_DATE;

	@Column
	public Long UOM_NO;

	@Column
	public Long RATE;

	@Column
	public String PRODUCTION_TYPE;

}
