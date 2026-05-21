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
@Table(name = "IN_ITEMBARCODE")
public class InItemBarcode extends Model {

	@Id
	@Column(updatable = false)
	public Long ITEMBARCODE_NO;

	@Column
	public String ITEMBARCODE_ID;

	@Column
	public Long ITEM_NO;

	@Column
	public Long ACTIVE_STATUS;

}
