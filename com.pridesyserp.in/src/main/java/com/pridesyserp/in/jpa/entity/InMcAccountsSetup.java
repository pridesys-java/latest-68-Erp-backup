package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_MC_ACCOUNTS_SETUP")
public class InMcAccountsSetup extends Model {

	@Id
	@Column(updatable = false)
	public Long SETUP_NO;

	@Column
	public Long FROM_COMPANY_NO;

	@Column
	public Long FROM_ACCOUNT_NO;

	@Column
	public Long TO_COMPANY_NO;

	@Column
	public Long TO_ACCOUNT_NO;

	@Column
	public String TTYPE;

	@Column
	public String ITEM_TYPE;

}
