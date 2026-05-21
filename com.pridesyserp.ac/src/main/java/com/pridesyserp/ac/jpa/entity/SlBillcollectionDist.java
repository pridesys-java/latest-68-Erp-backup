package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Md. Meher Dewan
 */

@Entity
@Table(name = "SL_BILLCOLLECTION_DIST")
public class SlBillcollectionDist extends Model {

	@Id
	@Column(updatable = false)
	public Long COLLDISTNO;

	@Column
	public Date TRAN_DATE;

	@Column
	public Long COLL_NO;

	@Column
	public Long ACC_NO;

	@Column
	public Long DR;

	@Column
	public Long CR;

	@Column
	public String DESCR;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long COST_NO;

	@Column
	public Long BA_NO;

	@Column
	public String CHEQUE_NO;

	@Column
	public Date CHEQUE_DATE;

	@Column
	public String BANK_NAME;

	@Column
	public String BANK_ACCNO;

	@Column
	public String CHK_REC_NO;

	@Column
	public Date CHK_REC_DATE;

	@Column
	public Date CHK_DEP_DATE;

	@Column
	public Date CHK_VOID_DATE;

	@Column
	public String CHK_DESCRIPTION;

	@Column
	public String DR_CR_TYPE;

}
