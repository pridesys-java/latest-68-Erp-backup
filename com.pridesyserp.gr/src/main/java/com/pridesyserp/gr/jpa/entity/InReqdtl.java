package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_REQDTL")
public class InReqdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long REQDTL_NO;

	@Column
	public Long REQ_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Double REQ_QTY;

	@Column
	public Double APPROVED_QTY;

	@Column
	public String ISSUED_FLAG;

	@Column
	public Double PENDING_QTY;

	@Column
	public Long UOM_NO;

	@Column
	public Long APP_UOM_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Long REQ_TO;

	@Column
	public String ITEM_DESCRIPTION;

	@Column
	public String ITEM_COLOR;

	@Column
	public String ITEM_SIZE;

	@Column
	public Double UNIT_CONVERSION;

	@Column
	public Long OUR_REF_NO;

	@Column
	public Long LOT;

	@Column
	public Double WIDTH;

	@Column
	public Long ORDERFAB_NO;

	@Column
	public Long ORDERACC_NO;

	@Column
	public Long BOOKINGMANUAL_NO;

	@Column
	public Long GMT_QTY;

	@Column
	public Double UNIT_CONSUMP;

	@Column
	public Double WASTAGE_PC;

	@Column
	public Double REF_COMPANY_NO;

	@Column
	public String PO_NO;

	@Column
	public String QC_NOTES;

	@Column
	public String ITEM_CODE_SPEC;

	@Column
	public Double LOT_BOM_NO;

	@Column
	public Double WARP_QTY;

	@Column
	public String REF_CODE;

	@Column
	public Double ACTUAL_QTY;

	@Column
	public Double MARKER_LENGTH;

	@Column
	public Double PACK_UOM_NO;

	@Column
	public Double PACK_REQ_QTY;

	@Column
	public String DISPLAY_ITEM_NAME;

	@Column
	public Double SOURCE_NO;

	@Column
	public Double USEDPLACE_NO;

	@Column
	public Long REF_TRND_NO;

	@Column
	public Long ORDERDTL_NO;

	@Column
	public Long KNITJOB_NO;

	@Column
	public Long ORDERCOLOR_NO;

	@Column
	public Long ORDERPI_NO;

	@Column
	public Long KN_CONTRACT_NO;

	@Column
	public Double DEMAND_NO;

	@Column
	public Double APPROVED_QTY_PCS;

	@Column
	public Double REQ_QTY_PCS;

	@Column
	public Long DYEINGJOBDTL_NO;

	@Column
	public Long PRODORDDTL_NO;

	@Column
	public String ITEM_QUALITY;

	@Column
	public Long PRODORD_NO;

	@Column
	public Double PURGROUP_NO;

	@Column
	public Double PURGROUPED_QTY;

	@Column
	public Double UNIT_PRICE;

	@Column
	public Long MAP_ITEM_NO;

	@Column
	public String MODEL_INFO;

}
