package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_ITEMRATE_CHANGESDTL")
public class SlItemrateChangesdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long ITEMRATE_CHANGES_DTL_NO;

	@Column
	public Long ITEMRATE_CHANGES_NO;

	@Column
	public String DESCR;

	@Column
	public Long ITEM_NO;

	@Column
	public Double CASH_PRICE;

	@Column
	public Double CREDIT_PRICE;

	@Column
	public Double INST_PRICE;

	@Column
	public Double LOAN_PRICE;

	@Column
	public Long APPROVE_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long APPROVE_FLG;

}
