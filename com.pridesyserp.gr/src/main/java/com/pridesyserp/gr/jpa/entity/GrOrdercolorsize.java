package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_ORDERCOLORSIZE")
public class GrOrdercolorsize extends Model {

	@Id
	@Column(updatable = false)
	public Long ORDERCOLORSIZE_NO;

	@Column
	public Long ORDER_NO;

	@Column
	public Long ORDERCOLOR_NO;

	@Column
	public String GMT_SIZE;

	@Column
	public String COLOR_CODE;

	@Column
	public Long ORDER_SL;

}
