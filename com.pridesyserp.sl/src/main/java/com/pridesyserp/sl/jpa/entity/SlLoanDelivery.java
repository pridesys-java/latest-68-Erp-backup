package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_LOAN_DELIVERY")
public class SlLoanDelivery extends Model {

	@Id
	@Column(updatable = false)
	public Long LOANBILL_NO;

	@Column
	public Long LO_NO;

	@Column
	public Long TRN_NO;

	@Column
	public Double RCV_VAL;

	@Column
	public Double ALLOCATE_VAL;

	@Column
	public Long LREQ_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public String DESCR;

	@Column
	public Double PENDING_VAL;

	@Column
	public Long ITEM_NO;

	@Column
	public Double LOAN_RATE;

	@Column
	public Double ALLOCATE_QTY;

	@Column
	public Long LO_DTL_NO;

	@Column
	public Double LN_RCV_QTY;

	@Column
	public Double PENDING_QTY;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Long SO_NO;

	@Transient
	public String LOAN_ID;

	@Transient
	public String LOAN_RCV_ID;

}
