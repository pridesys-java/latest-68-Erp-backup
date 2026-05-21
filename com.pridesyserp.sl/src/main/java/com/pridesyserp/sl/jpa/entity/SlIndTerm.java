package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_IND_TERM")
public class SlIndTerm extends Model {

	@Id
	@Column(updatable = false)
	public Long TERM_NO;

	@Column
	public Long IND_NO;

	@Column
	public String TERM_NAME;

	@Column
	public String DESCR;
}
