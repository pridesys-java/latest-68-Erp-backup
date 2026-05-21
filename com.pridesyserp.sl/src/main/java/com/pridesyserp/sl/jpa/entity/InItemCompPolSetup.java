package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_ITEM_COMP_POL_SETUP")
public class InItemCompPolSetup extends Model {

	@Id
	@Column(updatable = false)
	public Long BU_ITEM_TYPE_NO;

	@Column
	public Long BU_NO;

	@Column
	public String ITEM_TYPE;

	@Column
	public Date ST_DATE;

	@Column
	public Date END_DATE;

	@Column
	public String ALIAS;

	@Column
	public Long SALES_TYPE_NO;

	@Column
	public String INVOICE_ADDRESS;
	
	@Transient
	public String SALES_TYPE_SHORT;
	
	@Transient
	public String COMPANY_NAME;
	
	@Transient
	public List<InItemGroupCompPolSetup> IN_ITEM_GROUP_COMP_POL_SETUP;

}
