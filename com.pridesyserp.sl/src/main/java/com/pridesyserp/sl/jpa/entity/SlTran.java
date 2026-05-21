package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_TRAN")
public class SlTran extends Model {

	@Id
	@Column(updatable = false)
	public Long TRN_NO;

	@Column
	public Long DOC_NO;

	@Column
	public String DOC_ID;

	@Column
	public String DOC_TYPE;

	@Column
	public Date TRN_DATE;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public Long PERIOD_NO;

	@Column
	public Long DR;

	@Column
	public Long CR;

	@Column
	public String DESCR;

	@Column
	public Long INV_NO;

	@Column
	public Long COST_NO;

	@Column
	public String VOID_FLAG;

	@Column
	public Long ACC_NO;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long PI_NO;

	@Column
	public Long POST_FLG;

	@Column
	public Long BU_NO;

	@Column
	public Long PROCESS_BY_SYSTEM_FLAG;

	@Column
	public Long LO_NO;

}
