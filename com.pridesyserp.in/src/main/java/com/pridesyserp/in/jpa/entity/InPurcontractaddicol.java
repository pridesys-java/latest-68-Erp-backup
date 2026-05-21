package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author Md. Meher Dewan on 10th April 2025
 */

@Entity
@Table(name = "IN_PURCONTRACTADDICOL")
public class InPurcontractaddicol extends Model {

	@Id
	@Column(updatable = false)
	public Long PURCONTRACTADDICOL_NO;

	@Column
	public Long PURCONTRACTADDICOLHEAD_NO;

	@Column
	public String COL_VALUE;

	@Column
	public Long PURCONTRACT_NO;

}
