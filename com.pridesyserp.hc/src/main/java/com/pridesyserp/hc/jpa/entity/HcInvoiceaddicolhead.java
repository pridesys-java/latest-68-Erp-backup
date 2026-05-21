package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_INVOICEADDICOLHEAD")
public class HcInvoiceaddicolhead extends Model {

	@Id
	@Column(updatable = false)
	public Long INVOICEADDICOLHEAD_NO;

	@Column
	public String INVOICEADDICOLHEAD_ID;

	@Column
	public String COLHEAD_NAME;

}
