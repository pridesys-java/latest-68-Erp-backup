package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_REALIZATION_MLC")
public class SlRealizationMlc extends Model {

	@Id
	@Column(updatable = false)
	public Long REALIZATION_MLC_NO;

	@Column
	public Long NEGOTIATION_MLC_NO;

	@Column
	public Long ACC_NO;

	@Column
	public Long DR;

	@Column
	public Long CR;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long COST_NO;

	@Column
	public Long BA_NO;

}
