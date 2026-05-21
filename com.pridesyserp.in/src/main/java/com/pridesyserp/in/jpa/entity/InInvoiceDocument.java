package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author Md. Meher Dewan on 24th Feb 2025
 */

@Entity
@Table(name = "IN_INVOICE_DOCUMENT")
public class InInvoiceDocument extends Model {

	@Id
	@Column(updatable = false)
	public Long DOCUMENT_NO;

	@Column
	public String DOCUMENT_NAME;

	@Column
	public Long OG_NO;

}
