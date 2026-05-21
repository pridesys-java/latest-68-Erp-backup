package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author Md. Meher Dewan on 10th April 2025
 */

@Entity
@Table(name = "IN_PURCONINSURANCE")
public class InPurconinsurance extends Model {

	@Id
	@Column(updatable = false)
	public Long PURCONINSURANCE_NO;

	@Column
	public Long PURCONTRACT_NO;

	@Column
	public String COVER_NOTE;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Long INSURANCE_VALUE;

	@Column
	public Long NET_PREMIUM;

	@Column
	public Long COMMISSION;

	@Column
	public Long STAMP;

	@Column
	public Long ACTUAL_VALUE;

	@Column
	public Long BANKDTL_NO;

	@Column
	public String CHEQUE_NO;

	@Column
	public String REMARKS;

	@Column
	public Date CHEQUE_DATE;

	@Column
	public Long VAT;

	@Column
	public Long CASHBACK_AMT;

	@Column
	public Date RCV_DATE;

	@Column
	public Long CB_BANKDTL_NO;

	@Column
	public Long PAY_AMT;

}
