package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "PR_SETUP_PROCESS")
public class InPrSetupProcess extends Model {

	@Id
	@Column(updatable = false)
	public Long USED_PLACE;

	@Column
	public String PROCESS_NAME;

	@Column
	public Long ACTIVE_STAT;

	@Column
	public String DESCR;

	@Column
	public Long RATE;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long CUR_NO;

	@Column
	public Date EFFECTIVE_DATE;

	@Column
	public Long WEIGHT_FROM;

	@Column
	public Long WEIGHT_TO;

	@Column
	public Long MINIMUM_COST;

}
