package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_DOC_DCDIST")
public class SlDocDcdist extends Model {

	@Id
	@Column(updatable = false)
	public Long DOC_DCDIST_NO;

	@Column
	public Long DOC_NO;

	@Column
	public Long PIDTL_NO;

	@Column
	public Long TRN_NO;

	@Column
	public Long TRND_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long ROLL_COUNT;

	@Column
	public Long QTY;

	@Column
	public Long RATE;

	@Column
	public Date CHALLAN_DATE;

	@Column
	public Long AMOUNT;

}
