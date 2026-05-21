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
 * @author Md. Meher Dewan on 24th Feb 2025
 */

@Entity
@Table(name = "FA_ASSET")
public class InFaAsset extends Model {

	@Id
	@Column(updatable = false)
	public Long ASSET_NO;

	@Column
	public String ASSET_ID;

	@Column
	public Long ITEM_NO;

	@Column
	public Long TRND_NO;

	@Column
	public Long ITEMSRL_NO;

	@Column
	public Long UNIT_RATE;

	@Column
	public Long ASSET_SL;

	@Column
	public Long ASSET_LIFE;

	@Column
	public Long SALVAGE_VALUE;

	@Column
	public Long BOOK_VALUE;

	@Column
	public Date SERVICE_BEGIN_DATE;

	@Column
	public String ASSET_STATUS;

	@Column
	public String DESCR;

	@Column
	public String SERIAL_NO;

	@Column
	public Long CURRENT_BU_NO;

	@Column
	public Long CURRENT_EMP_NO;

	@Column
	public Long CURRENT_COMPANY_NO;

	@Column
	public Date FROM_DATE;

	@Column
	public Date TRN_DATE;

	@Column
	public Long TRN_NO;

	@Column
	public Long CURRENT_ITEMSRL_NO;

	@Column
	public Long CURRENT_TRN_NO;

	@Column
	public String SPECIAL_NOTE;

	@Column
	public Long OPENING_VALUE;

	@Column
	public Long OPENING_DEPRICIATED_VALUE;

	@Column
	public Long OPENING_REVALUATION_GAIN;

	@Column
	public Long OPENING_REVALUATION_LOSS;

	@Column
	public Long INIT_UNIT_PRICE;

	@Column
	public Long INIT_BOOK_VALUE;
	
	@Transient
    public List<InFaAssetdtl> FA_ASSETDTL;

}
