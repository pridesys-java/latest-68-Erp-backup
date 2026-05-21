package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_INVOICEDTL")
public class GrInvoicedtl extends Model {

	@Id
	@Column(updatable = false)
	public Long INVOICEDTL_NO;

	@Column
	public Long INVOICE_NO;

	@Column
	public Long ORDERDTL_NO;

	@Column
	public Double EXP_QTY;

	@Column
	public Double RATE;

	@Column
	public Double VALUE;

	@Column
	public Double CARTON_QTY;

	@Column
	public Long CARTON_LENGTH;

	@Column
	public Long CARTON_HEIGHT;

	@Column
	public Long CARTON_WIDTH;

	@Column
	public Long COMM_PO_NO;

	@Transient
	public Double PRE_EXP_QTY;

	@Transient
	public Double EXPORTED_QTY;

	@Transient
	public String TXT_PO;

	@Transient
	public Double TXT_GMT_QTY;

	@Transient
	public String STYLE;

	@Transient
	public Long OUR_REF;

	@Transient
	public Double FOB;

	@Transient
	public List<GrInvoicesizedtl> DTL_LIST;

}
