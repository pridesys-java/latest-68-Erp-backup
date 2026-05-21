package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_REQ")
public class InReq extends Model {

	@Id
	@Column(updatable = false)
	public Long REQ_NO;

	@Column
	public String REQ_ID;

	@Column
	public Date REQ_DATE;

	@Column
	public Long REQ_FROM;

	@Column
	public Long REQ_TO;

	@Column
	public Date EXPECTED_DATE;

	@Column
	public Long EMR_FLAG;

	@Column
	public Long ACK_FLAG;

	@Column
	public Long ACK_BY;

	@Column
	public String DESCR;

	@Column
	public String ISSUED_FLAG;

	@Column
	public Long REQ_BY;

	@Column
	public String RCV_FLAG;

	@Column
	public String REQ_STATUS;

	@Column
	public Long CUR_NO;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Long COST_NO;

	@Column
	public Long FILE_NO;

	@Column
	public Long FILE_SIZE;

	@Column
	public String FILE_NAME;

	@Column
	public String FILE_EXT;

	@Column
	public Long PARENT_REQ_NO;

	@Column
	public Long BOMGROUP_NO;

	@Column
	public String PRIORITY_LEVEL;

	@Column
	public String REQ_TYPE;

	@Column
	public String PRIORITY_NOTE;

	@Column
	public String ITEM_TYPE;

	@Column
	public Double REF_COMPANY_NO;

	@Column
	public Long SETTLEMENT_FLAG;

	@Column
	public Double PROGRAM_NO;

	@Column
	public Long SUBCON_NO;

	@Column
	public Long REQ_TO_COMPANY;

	@Column
	public Double WASHJOB_NO;

	@Column
	public Double RECIPE_NO;

	@Column
	public Double MARKER_LENGTH;

	@Column
	public Long COMPLETE_FLAG;

	@Column
	public Long LINE_NO;

	@Column
	public Double PENDING_QTY;

	@Column
	public Double SMPJOB_NO;

	@Column
	public Long LOAN_FLAG;

	@Column
	public Double CUSTOMER_NO;

	@Column
	public Double BUYER_NAME;

	@Column
	public String ORDER_NO;

	@Column
	public String SR_ID;

	@Column
	public Double STATUS_NO;

	@Column
	public Double NEXT_STATUS_NO;

	@Column
	public Long APPROVE;

	@Column
	public Long SEND_BACK_STATUS_NO;

	@Column
	public Double FLOOR_NO;

	@Column
	public Double APPROVED_BY;

	@Column
	public Date APPROVED_DATE;

	@Column
	public Long KNITPLAN_NO;

	@Column
	public Long KNITJOB_NO;

	@Column
	public Long DYERECIPE_NO;

	@Column
	public Long DIRECT_APPROVE_FLAG;

	@Column
	public Long APPSET_NO;

	@Column
	public Long PRODBATCHRECIPE_NO;

	@Column
	public Long FABYARNDEMAND_NO;

	@Column
	public Long DEMAND_FLAG;

	@Column
	public Double DEMAND_NO;

	@Column
	public Long KNITTINGJOB_NO;

	@Column
	public Double KN_CONTRACT_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long KN_BOOKING_NO;

	@Column
	public String SERVICE_ORDER_TYPE;

	@Column
	public Long PRODORD_NO;

	@Column
	public Double BOOKING_NO;

	@Column
	public Long DYEINGJOB_NO;

	@Column
	public String RECEIVE_BY_NAME;

	@Column
	public Double SOURCE_NO;

	@Column
	public String STATUS_NAME;

	@Column
	public Long RECEIVE_BY;

	@Column
	public Long APRV_SUBMIT;

	@Column
	public Date APRV_SUBMIT_DATE;

	@Column
	public Long APRV_SUBMITBY;

	@Transient
	public List<InReqdtl> IN_REQDTL;

	@Transient
	public List<GrReqcutting> GR_REQCUTTNG;
	
	@Transient
	public List<GrLayplanreq> GR_LAYPLANREQ;

}
