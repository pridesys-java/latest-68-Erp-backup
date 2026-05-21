package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 * @author Md. Meher Dewan on 10th April 2025
 */

@Entity
@Table(name = "IN_PURCONTRACTLCM")
public class InPurcontractlcm extends Model {

	@Id
	@Column(updatable = false)
	public Long PURCONTRACTLCM_NO;

	@Column
	public Long LCCOSTHEAD_NO;

	@Column
	public Long PURCONTRACT_NO;

	@Column
	public Long COST_VALUE;

}
