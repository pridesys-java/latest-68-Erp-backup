package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.*;

@Entity
@Table(name = "IN_TRNDTL")
public class InTrndtl extends Model {

	@Id
	@Column(updatable = false)
	public Long TRND_NO;

	@Column
	public Long ASSET_ACC_NO;

	@Column
	public Long OFFSET_ACC_NO;

	@Column(updatable = true)
	public String ISSUE_AS;

}
