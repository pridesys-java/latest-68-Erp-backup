package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_CUSTTYPE")
public class SlCusttype extends Model {

	@Id
	@Column(updatable = false)
	public Long CUSTTYPE_NO;

	@Column
	public String TYPE_NAME;

	@Column
	public String DESCR;

	@Column
	public Long SUB_CUSTTYPE_OF;

	@Column
	public Double ACC_NO;

	@Column
	public Long DEFAULT_FLAG;

	@Column
	public Long POS_FLAG;

	@Column
	public Double FAIRSHOP_FLAG;

	@Transient
	public List<SlCusttypeinstpol> DTL_LIST_CUSTTYPEINSTPOL;

	@Transient
	public List<SlCusttypeDiscountPol> DTL_LIST_CUSTTYPE_DISCOUNT_POL;

	@Transient
	public List<SlCusttypeprice> DTL_LIST_CUSTTYPEPRICE;

	@Transient
	public List<SlAgingperiod> DTL_LIST_AGINGPERIOD;

	@Transient
	public String ACC_NAME;

	@Transient
	public Long ORIG_SQL_STATE;

}
