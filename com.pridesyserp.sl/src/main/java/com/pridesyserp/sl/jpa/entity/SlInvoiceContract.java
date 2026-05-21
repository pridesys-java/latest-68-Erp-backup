package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_INVOICE_CONTRACT")
public class SlInvoiceContract extends Model {

	@Id
	@Column(updatable = false)
	public Long INVDTL_NO;

	@Column
	public Long SI_NO;

	@Column
	public Long CONTRACT_NO;

	@Column
	public Long CONTRACT_VALUE;

	@Column
	public Long USED_VALUE;

}
