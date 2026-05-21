package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HC_INVOICE")
public class HcInvoice extends Model {

	@Id
	@Column(updatable = false)
	public Long INVOICE_NO;

	@Column
	public String INVOICE_ID;

	@Column
	public Date INVOICE_DATE;

	@Column
	public Double INVOICE_VAL;

	@Column
	public String LOAD_PORT_NO;

	@Column
	public String DEST_PORT_NO;

	@Column
	public Long CARTON_QTY;

	@Column
	public String EXP_NO;

	@Column
	public Date EXP_DATE;

	@Column
	public Long GMT_QTY;

	@Column
	public String SHIPPING_MARK;

	@Column
	public String NOTE;

	@Column
	public Double NET_WEIGHT;

	@Column
	public Double GROSS_WEIGHT;

	@Column
	public Double ANNUAL_BONUS_DEDUCT_PCT;

	@Column
	public Double LATE_PENALTIES_PCT;

	@Column
	public String BUYER_LC_REF_NO;

	@Column
	public String FCR_NO;

	@Column
	public Date FCR_DATE;

	@Column
	public String VESSEL_NO;

	@Column
	public String CONTAINER_NAME;

	@Column
	public String CONTAINER_SIZE;

	@Column
	public String TRANSPORTATION_TO;

	@Column
	public String HS_CODE;

	@Column
	public String BL_NO;

	@Column
	public Date BL_DATE;

	@Column
	public Date EXFECTORY_DATE;

	@Column
	public Date DOCUMENT_SUBMIT_DATE;

	@Column
	public Long CONTRACT_NO;

	@Column
	public Long PAYMODE_NO;

	@Column
	public String DESC_OF_GOODS;

	@Column
	public Long DEL_MODE_NO;

	@Column
	public String CAT;

	@Column
	public Long DEST_COUNTRY_NO;

	@Column
	public Date DUE_DATE;

	@Column
	public Date SHIPPING_BILL_DATE;

	@Column
	public Date SAILING_DATE;

	@Column
	public String LC_OPENER_ADDRESS;

	@Column
	public Double CBM;

	@Column
	public String SHIPPING_BILL_NO;

	@Column
	public String COUNTRY_CODE;

	@Column
	public String LC_OPENER;

	@Column
	public Double FREIGHT_CHARGE;

	@Column
	public String VOYAGE_NO;

	@Column
	public Date POST_DATE;

	@Column
	public Long POST_FLAG;

	@Column
	public Long POST_BY;

	@Column
	public String IF_AIG;

	@Column
	public Date GL_POSTDATE;

	@Column
	public Long V_NO;

	@Column
	public String AIG;

	@Column
	public String CONSINEE_ADDRESS;

	@Column
	public String CARGO_SHIP_ADDRESS;

	@Column
	public Date INSPECTION_DATE;

	@Column
	public Date CARGO_RCV_DATE;

	@Column
	public Date SHIPPING_BILL_RCV_DATE;

	@Column
	public String FEEDER_VESSEL_NAME;

	@Column
	public Date ETD;

	@Column
	public String MOTHER_VESSEL_NAME;

	@Column
	public Date ETA_DESTINATION;

	@Column
	public String TRACKING_NO;

	@Column
	public String BILL_STATUS;

	@Column
	public Date GSP_BILL_ISSUE_DATE;

	@Column
	public Date ORGINAL_BL_DATE;

	@Column
	public Date SHIP_DOC_DATE;

	@Column
	public Double CNF_BILL_AMT;

	@Column
	public Long MFG_SUPPLIER_NO;

	@Column
	public Date ETA_VESSEL;

	@Column
	public Date ETA_AIR;

	@Column
	public Long BUYER_NO;

	@Column
	public Long AIT_FLAG;

	@Column
	public Double AIT_VALUE;

	@Column
	public String ORDER_FORM;

	@Column
	public Long ORDER_TYPE;

	@Column
	public Double SALES_COMMISSION_VALUE;

	@Column
	public Double INCENTIVE_VALUE;

	@Column
	public String BOE_OFFICE_CODE;

	@Column
	public String CPC_CODE;

	@Column
	public String BOE_ITEM_NO;

	@Column
	public Long DELMODE_NO;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Double PACKING_FLAG;

	@Column
	public Long COLOR_WISE_FLAG;

	@Transient
	List<HcInvoicedtl> HC_INVOICEDTL;

	@Transient
	List<HcInvoicediscount> HC_INVOICEDISCOUNT;

	@Transient
	List<HcInvoiceaddicol> HC_INVOICEADDICOL;

}
