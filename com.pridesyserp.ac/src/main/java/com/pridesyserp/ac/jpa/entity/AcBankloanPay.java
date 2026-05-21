package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Md. Meher Dewan
 */

@Entity
@Table(name = "AC_BANKLOAN_PAY")
public class AcBankloanPay extends Model {

	@Id
	@Column(updatable = false)
	public Long BANKLOAN_PAY_NO;

	@Column(updatable = false)
	public String BANKLOAN_PAY_ID;

	@Column
	public Date PAYMENT_DATE;

	@Column
	public Long BANKLOAN_NO;

	@Column
	public Long PAYMENT_AMOUNT;

	@Column
	public Long V_NO;

	@Column
	public Date GL_POSTING_DATE;

	@Column
	public Long PAY_VTYPE_NO;

	@Column
	public String DESCR;

	@Transient
	public List<AcBankloanPaydtl> acBankloanPaydtl;

}
