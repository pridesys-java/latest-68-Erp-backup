package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_ADJ_INVOICE")
public class SlAdjInvoice extends Model {

	@Id
	@Column(updatable = false)
	public Long SI_ADJ_INVOICE_NO;

	@Column
	public Long SI_DTL_NO;

	@Column
	public String SI_ID;

	@Column
	public Long QNTY;

	@Column
	public Long RATE;

	@Column
	public Long PIDTL_NO;

	@Column
	public Long ITEM_NO;

}
