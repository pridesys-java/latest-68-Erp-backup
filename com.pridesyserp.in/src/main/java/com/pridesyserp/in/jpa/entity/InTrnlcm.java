package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * @author Md. Meher Dewan on 24th Feb 2025
 */

@Entity
@Table(name = "IN_TRNLCM")
public class InTrnlcm extends Model {

	@Id
	@Column(updatable = false)
	public Long TRNLCM_NO;

	@Column
	public Long LCCOSTHEAD_NO;

	@Column
	public Long TRN_NO;

	@Column
	public Long COST_VALUE;

	@Column
	public Long BILLLCM_NO;

	@Column
	public Long BILL_NO;

}
