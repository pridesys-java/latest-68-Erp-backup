package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_IND_CONTRACTDTL")
public class SlIndContractdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long IND_CONTDTL_NO;

	@Column
	public Long IND_CONTRACT_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Double QTY;

	@Column
	public Double RATE;

	@Column
	public String ORDER_NO;

	@Column
	public String AGENCY_COM_TYPE;

	@Column
	public Double AGENCY_COMMISSION;

	@Column
	public Double FAGENCY_COMMISSION;

	@Column
	public String DESTINATION;

	@Column
	public Date SHIPMENT_DATE;

	@Column
	public Double CNF_COMMISSION;

	@Column
	public Double AGENCY_AMT_PCT;

	@Column
	public Double FAGENCY_AMT_PCT;

	@Column
	public Long INDDTL_NO;

	@Column
	public Double PER_PACK_UOC_QNTY;

	@Column
	public String BATCH_NO;

	@Column
	public String COL1;

	@Column
	public String COL2;

	@Column
	public String COL3;

	@Column
	public String COL4;

	@Column
	public String COL5;

	@Column
	public String COL6;

	@Column
	public String COL7;

	@Column
	public String COL8;

	@Column
	public String COL9;

	@Column
	public String COL10;

	@Column
	public Long ORDERTYPE_NO;

	@Column
	public Long DESIGN_NO;

	@Column
	public Long UOM_NO;

	@Column
	public String HS_CODE;

	@Column
	public String ITEM_NAME_DISPLAY;

	@Column
	public Double CONTACT_UNIT_AMT;

	@Column
	public Double COM_UNIT_AMT;

	@Column
	public Double SP_AMOUNT;

}
