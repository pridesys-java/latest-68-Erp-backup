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
@Table(name = "IN_LOANORDER")
public class InLoanorder extends Model {

	@Id
	@Column(updatable = false)
	public Long LO_NO;

	@TableId
	@Column(updatable = false)
	public String LO_ID;

	@Column
	public Long STATUS_NO;

	@Column
	public Long NEXT_STATUS_NO;

	@Column
	public Long APPSET_NO;

	@Column
	public Long APPROVE;

	@Column
	public Long BU_NO;

	@Column
	public Date ORDER_DATE;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public String DESCRIPTION;

	@Column
	public Date DELIVERY_FROM;

	@Column
	public Date DELIVERY_TO;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public String ORDER_STATUS;

	@Column
	public Long REQUIRED_BY;

	@Column
	public Long LREQ_NO;

	@Column
	public Long AMENDMENT_NO;

	@Column
	public Date AMENDMENT_DATE;

	@Column
	public Long DELIVERY_BY;

	@Column
	public String DESTINATION;

	@Column
	public String RATE_SHOW_FLAG;

	@Column
	public Long ORDER_TYPE;

	@Column
	public Long SETTLE_FLAG;

	@Column
	public String SETTLE_REASON;

	@Column
	public Long CANCEL_FLAG;

	@Column
	public Long APPROVE_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long SALES_EMP_NO;

	@Column
	public Long RECEIVE_LO_STORE_NO;

	@Transient
	public Long ITEM_NO;

	@Transient
	public List<InLoanorderdtl> DTL_LIST;

	@Transient
	public String CUST_ID;
	
	
	@Transient
	public String CUSTOMER_ID;
	

}
