package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_REALIZATION")
public class SlRealization extends Model {

	@Id
	@Column(updatable = false)
	public Long REALIZATION_NO;

	@Column
	public Long NEGOTIATION_MLC_NO;

	@Column
	public Long NEGOTIATION_NO;

	@Column
	public Long ACC_NO;

	@Column
	public Double DR;

	@Column
	public Double CR;

	@Column
	public Long CURRENCY_NO;

	@Column
	public Double EXCHANGE_RATE;

	@Column
	public Long COST_NO;

	@Column
	public Long BA_NO;
	
	@Column
	public String NARRATION;

	// #IMPORT_SECTION#
}
