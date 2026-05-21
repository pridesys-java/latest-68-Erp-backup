package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_DOCTYPE")
public class InSlDoctype extends Model {

	@Id
	@Column(updatable = false)
	public Long DOCTYPE_NO;

	@Column
	public String DOCTYPE_NAME;

	@Column
	public Long IS_LC;

	@Column
	public Long DEFAULT_FLAG;

	@Column
	public String SORT_NAME;

	@Column
	public String SOURCE_TYPE;

}
