package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_ACC_COUNTRYWISE_CODE")
public class GrAccCountrywiseCode extends Model {

	@Id
	@Column(updatable = false)
	public Long ACC_COUNTRYWISE_CODE_NO;

	@Column
	public Long ORDERACC_NO;

	@Column
	public Long ORDERCOLOR_NO;

	@Column
	public Long DEST_COUNTRY_NO;

	@Column
	public String COUNTRY_CODE;

	@Column
	public String GMT_SIZE;

	@Column
	public String CODE_SPEC;

	@Column
	public Long WASTAGE_PCT;

}
