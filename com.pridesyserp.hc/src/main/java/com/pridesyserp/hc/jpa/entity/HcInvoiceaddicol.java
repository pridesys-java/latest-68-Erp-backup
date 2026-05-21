package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_INVOICEADDICOL")
public class HcInvoiceaddicol extends Model {

	@Id
	@Column(updatable = false)
	public Long INVOICEADDICOL_NO;

	@Column
	public Long INVOICE_NO;

	@Column
	public Long INVOICEADDICOLHEAD_NO;

	@Column
	public String COL_VALUE;

}
