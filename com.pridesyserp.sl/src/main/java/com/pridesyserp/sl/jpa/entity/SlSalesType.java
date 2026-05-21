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
@Table(name = "SL_SALES_TYPE")
public class SlSalesType extends Model {

	@Id
	@Column(updatable = false)
	public Long SALES_TYPE_NO;

	@Column
	public Long FAIRSHOP_DEFAULT_FLAG;

	@Column
	public String SALES_TYPE;

	@Column
	public String SALES_TYPE_SHORT;

	@Column
	public Long DEFAULT_FLAG;

	@Column
	public String SALES_TYPE_ALIAS;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public Long APPROVAL_REQUIRED_FLAG;

	@Column
	public Long APPROVAL_REQ_FROM_VALUE;

	@Column
	public Long TRADING_DISCOUNT_FLAG;

	@Column
	public Long POS_FLAG;

	@Column
	public Long PROVISION_VOUCHER_FLAG;

	@Column
	public Long FAIRSHOP_FLAG;

	@Transient
	public String SHORT;

}
