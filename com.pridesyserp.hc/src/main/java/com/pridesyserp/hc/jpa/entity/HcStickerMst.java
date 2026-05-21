package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.time.LocalDateTime;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HC_STICKER_MST")
public class HcStickerMst extends Model {

	@Id
	@Column(updatable = false)
	public Long STICKER_MST_NO;

	@Column
	public String STICKER_MST_ID;

	@Column
	public String BARCODE_ID;

	@Column
	public Double BARCODE_QTY;

	@Column
	public String DESCRIPTION;

	@Column
	public LocalDateTime BARCODE_CREATE_DATE;

	@Transient
	public List<HcStickerDtl> HC_STICKER_DTL;

}
