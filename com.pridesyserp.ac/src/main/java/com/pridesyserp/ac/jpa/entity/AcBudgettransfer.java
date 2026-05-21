package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.PrePersist;
import javax.persistence.Table;

@Entity
@Table(name = "AC_BUDGETTRANSFER")
public class AcBudgettransfer extends Model {

	@Id
	@Column
	public Long BUDGETTRANS_NO;

	@Column(updatable = false)
	public String BUDGETTRANS_ID;

	@Column
	public Date TRANSFER_DATE;

	@Column
	public Long PERIOD_NO;

	@Column
	public Long FROM_BUDGET_NO;

	@Column
	public Long FROM_BU_NO;

	@Column
	public Long FROM_ACC_NO;

	@Column
	public Long TO_BUDGET_NO;

	@Column
	public Long TO_BU_NO;

	@Column
	public Long TO_ACC_NO;

	@Column
	public Long TRANS_AMT;

	@Column
	public String DESCR;

	@Column
	public Long SUBMIT_BY;

	@Column
	public Date SUBMIT_DATE;

	@Column
	public Long APP_FLAG;

	@Column
	public Long APP_BY;

	@Column
	public Date APP_DATE;

	@Column
	public Long DENY_BY;

	@Column
	public Date DENY_DATE;

	@Column
	public String DENY_REASON;

	@Column
	public String TRANSFER_TYPE;

	@Column
	public Long ACCEPT_FLAG;

	@Column
	public Long ACCEPT_BY;

	@Column
	public Date ACCEPT_DATE;

	@Column
	public String APP_COMMENTS;

	@Column
	public String ACCEPT_COMMENTS;

	@Column
	public Long TO_QUARTER_NO;

	@Column
	public Long FROM_QUARTER_NO;

	@Column
	public Long REQ_AMT;

	@Column
	public Long APP_AMT;

	@Column
	public Long CONSUMED_AMT;

	@Column
	public Long AVAILABLE_AMT;

	@PrePersist
	public void onPrePersist() {
		if (this.BUDGETTRANS_NO != null) {
			this.BUDGETTRANS_ID = String.valueOf(this.BUDGETTRANS_NO);
		}
	}

}
