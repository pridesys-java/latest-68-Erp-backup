package com.pridesyserp.kn.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name = "GR_QTNSIZE")
public class GrQtnSize extends Model {

	@Id
	@Column(updatable = false)
	public Long QTNSIZE_NO;

	@Column
	public Long QTN_NO;

	@Column
	public Long RATIO;

	@Column
	public String GMT_SIZE;
}
