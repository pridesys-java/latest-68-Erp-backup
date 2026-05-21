package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_SALESTYPE_SALES_ACC")
public class SlSalestypeSalesAcc extends Model {

	@Id
	@Column(updatable = false)
	public Long SALESTYPE_SALES_ACC_NO;

	@Column
	public Long ACC_NO;

	@Column
	public Double DISCOUNT;

	@Column
	public Long POS_ROUND_ADJ_OF_PREC_ONLY;

	@Column
	public String POS_ROUND_ADJ_VALUE_1;

	@Column
	public Double POS_ROUND_ADJ_OF_PREC_AMT;

	@Column
	public Long POS_ROUND_ADJ_FVAL;

	@Column
	public Long POS_ROUND_ADJ_LVAL;

	@Column
	public Long POS_ROUND_ADJ_FACTOR;

	@Column
	public Long SALES_TYPE_NO;

	@Column
	public Long VTYPE_NO;

	@Transient
	public String SALES_TYPE;

	@Transient
	public String ACCOUNT_NAME;

	@Transient
	public String VOUCHER_TYPE;

}
