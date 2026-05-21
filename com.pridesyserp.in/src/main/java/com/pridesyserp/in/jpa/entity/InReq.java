package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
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

	@TableId
	@Column(updatable = false)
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
	public Long REF_COMPANY_NO;

	@Column
	public Long SETTLEMENT_FLAG;

	@Column
	public Long PROGRAM_NO;

	@Column
	public Long SUBCON_NO;

	@Column
	public Long REQ_TO_COMPANY;

	@Column
	public Long WASHJOB_NO;

	@Column
	public Long RECIPE_NO;

	@Column
	public Long MARKER_LENGTH;

	@Column
	public Long COMPLETE_FLAG;

	@Column
	public Long LINE_NO;

	@Column
	public Double PENDING_QTY;

	@Column
	public Long SMPJOB_NO;

	@Column
	public Long LOAN_FLAG;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long BUYER_NAME;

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
	public Long SUPPLIER_NO;

	@Column
	public Long SOURCE_NO;

	@Column
	public Long APRV_SUBMIT;

	@Column
	public Long RECEIVE_BY;

	@Column
	public String RECEIVE_BY_NAME;

	@Transient
	public List<InReqdtl> DTL_LIST;

	@Transient
	public List<InReqdtlSrl> SRL_BATCH_ITEM_LIST;

	@Transient
	public String COMPANY_NAME;

	@Transient
	public String BU_NAME;

	@Transient
	public String COST_NAME;

	@Transient
	public String GROUP_NAME;

	@Transient
	public String SALESDOCUMENT_ID;

	@Transient
	public Long BU_NO;

	@Transient
	public Long PP_FLAG;

	@Transient
	public Long APPROVE_FLAG;

	@Transient
	public Long SETTELMENT_OPTION;

	@Transient
	public String REQ_FROM_NAME;
	@Transient
	public String REMARKS;

	@Transient
	public Long APPLY_BY;

	@Transient
	public String INVENTORY_STATUS;

	@Transient
	public Long TRN_FLAG;

	@Transient
	public Long STORE_FLAG;

	@Transient
	public String STATUS;
	@Transient
	public String SAMPLE_TYPE;
	@Transient
	public String REQ_BY_NAME_ID;

	@Transient
	public String RECIPE_NAME;

	@Transient
	public Long COST_PP_FLAG;

	@Transient
	public Long COST_SALESCONTRACT_NO;

	@Transient
	public String COST_SALESDOCUMENT_ID;

	@Transient
	public String PARENT_REQ_ID;

	@Transient
	public InReqapproval InReqapproval;

	@Transient
	public String REQ_LIST;

	@Transient
	public String SUPPLIER_NAME;

	@Transient
	public Long FLOOR_NO;

	@Transient
	public String FLOOR_NAME;

	@Transient
	public String STORE_NAME;

}
