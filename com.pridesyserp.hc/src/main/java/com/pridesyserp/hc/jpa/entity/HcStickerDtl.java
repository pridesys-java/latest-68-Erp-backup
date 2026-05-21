package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_STICKER_DTL")
public class HcStickerDtl extends Model {

	@Id
	@Column(updatable = false)
	public Long STICKER_DTL_NO;

	@Column
	public Long STICKER_MST_NO;

	@Column
	public String BARCODE_ID;

	@Column
	public Date SCAN_TIME;

	@Column
	public Double BARCODE_QTY;

}
