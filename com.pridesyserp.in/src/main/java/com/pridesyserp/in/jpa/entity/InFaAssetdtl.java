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
@Table(name = "FA_ASSETDTL")
public class InFaAssetdtl extends Model {

	@Id
	@Column(updatable = false)
	public Long ASSETDTL_NO;

	@Column
	public Long ASSET_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public String ELEMENT_VALUE;

}
