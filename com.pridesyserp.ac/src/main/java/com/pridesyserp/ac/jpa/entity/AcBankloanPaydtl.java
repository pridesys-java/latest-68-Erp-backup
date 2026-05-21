package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Md. Meher Dewan
 */

@Entity
@Table(name = "AC_BANKLOAN_PAYDTL")
public class AcBankloanPaydtl extends Model {

	@Id
	@Column(updatable = false)
	public Long BANKLOAN_PAYDTL_NO;

	@Column
	public Long BANKLOAN_PAY_NO;

	@Column
	public Long LOANDTL_NO;

	@Column
	public Long PRINCIPAL_PAYMENT;

	@Column
	public Long INTEREST_PAYMENT;

	@Column
	public Long EXTRA_PAYMENT;

	@Column
	public Long TOTAL_AMOUNT;

	@Column
	public Long PRINCIPAL_DUE;

	@Column
	public Long INTEREST_DUE;

	@Column
	public Long EXTRA_DUE;

}
