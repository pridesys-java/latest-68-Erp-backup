package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_BILLCOLLECTION_DTL")
public class SlBillcollectionDtl extends Model {

	@Id
	@Column(updatable = false)
	public Long COLLDTL_NO;

	@Column
	public Long SALES_TYPE_NO;

	@Column
	public Long COLL_NO;

	@Column
	public Long SI_NO;

	@Column
	public Date INVOICE_DATE;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public String SALES_TYPE;

	@Column
	public Double GRAND_TOTAL;

	@Column
	public Double SALES_TOTAL;

	@Column
	public Double VAT;

	@Column
	public Double DISCOUNT;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Long CUR_NO;

	@Column
	public Long COST_NO;

	@Column
	public Double DEDUCTION;

	@Column
	public Double AMOUNT;

	@Transient
	public String CUSTOMER_NAME;

	@Transient
	public String TYPE_NAME;

	@Transient
	public Long INVOICE_NO;

	@Transient
	public String SI_ID;

	@Transient
	public String CURRENCY;

	@Transient
	public String SALES_TYPE_NAME;

}
