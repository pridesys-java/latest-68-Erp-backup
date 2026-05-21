package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_COLLECTION_ADJ_SI_DIST")
public class SlCollectionAdjSiDist extends Model {

	@Id
	@Column(updatable = false)
	public Long DIST_NO;

	@Column
	public Long SI_NO;

	@Column
	public Long ADJ_NO;

	@Column
	public Long SC_NO;

	@Column
	public Long AMT;

	@Column
	public Date DIST_DATE;

	@Column
	public Long CUR_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long BU_NO;

	@Column
	public Long PI_NO;

	@Column
	public Long ADJ_OPENPERIOD_NO;

	@Column
	public Long SR_NO;

	@Column
	public Long OPENPERIOD_NO;

	@Column
	public String BILL_ID;

	@Column
	public Long BILL_NO;

	@Column
	public Long RECEIVABLE_COLL_FLG;

	@Column
	public String MANUAL_SI_ID;

}
