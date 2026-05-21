package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_PIDTL")
public class SlPidtl extends Model {

	@Id
	@Column(updatable = false)
	public Long PIDTL_NO;

	@Column
	public Double QTY;

	@Column
	public Double RATE;

	@Column
	public Double UNIT_CONVERSION;

	@Column
	public Double PER_UNIT_COST;

	@Column
	public Double ADJ_QTY;

	@Column
	public Double ADJ_RATE;

	@Column
	public Double SI_DTL_NO;

	@Column
	public Double PACK_UOM_NO;

	@Column
	public Double PACK_QTY;

	@Column
	public Double PACK_RATE;

	@Column
	public Double ADJ_TOTAL;

	@Column
	public Long PI_NO;

	@Column
	public String ORDER_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String DESCR;

	@Column
	public String HS_CODE;

	@Column
	public String COLOR_NAME;

	@Column
	public String ITEM_QUALITY;

	@Column
	public String ITEM_REF_CODE;

	@Column
	public String ORDER_REF;

	@Column
	public Long ALTERNET_UOM;

	@Column
	public Long ALTERNET_QTY;

	@Column
	public String YARN_TYPE;

	@Column
	public Long COST_NO;

	@Column
	public Long COST_REF_NO;

	@Column
	public String GMT_STYLE;

	@Column
	public String ORGANIC_TYPE;

	@Column
	public Long VAT_NOTE_NO;

	@Column
	public String WARP_YARN_SOURCE;

	@Column
	public String WARP_YARN_AV;

	@Column
	public String WEFT_YARN_SOURCE;

	@Column
	public String WEFT_YARN_AV;

	@Column
	public String SHRINKAGE_DEC;

	@Column
	public String WIDTH_DEC;

	@Column
	public String BW_WEIGHT;

	@Column
	public String TARGET_WASH_REQ;

	@Column
	public String QUALITY_REQ;

	@Column
	public String PURREQ_ID;

	@Column
	public String PREQ_DATE;

	@Column
	public Long SOURCE_NO;

	@Column
	public Date DEL_COMPLETE_DATE;

	@Column
	public String SUPPOFFER_ID;

	@Column
	public String LC_STATUS;

	@Column
	public String TRN_DATE;

	@Column
	public String REMARKS;

	@Column
	public Date PLAN_DYEING_DATE;

	@Column
	public Date PLAN_WEAVING_DATE;

	@Column
	public Date PLAN_FINISHING_DATE;

	@Column
	public Date DYEING_DATE;

	@Column
	public Date WEAVING_DATE;

	@Column
	public Date FINISHING_DATE;

	@Column
	public Long QA;

	@Column
	public Long INSPECTION_PASS;

	@Column
	public Long YARN;

	@Column
	public Long SHADE;

	@Column
	public Long SHRINKAGE;

	@Column
	public Long CONTRACT_FINISHITEM_NO;

	@Column
	public Long REF_PIDTL_NO;

	@Transient
	public List<SlAdjInvoice> DTL_LIST;

}
