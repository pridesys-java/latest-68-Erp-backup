package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import lombok.Data;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Data
@Entity
@Table(name = "GR_HM_VARIANTS")
public class GrHmVariants extends Model {

	@Id
	@Column(name = "VARIANTS_NO", updatable = false)
	private Long variantsNo;

	@Column(name = "ARTICLE_DELIVERIES_NO", nullable = false)
	private Long articleDeliveriesNo;

	@Column(name = "SIZE_CODE")
	private String sizeCode;

	@Column(name = "PIECES_PER_ASSORTMENT")
	private Long piecesPerAssortment;

	@Column(name = "QUANTITY")
	private Long quantity;
	
	@Column(name = "HM_ORDER_NO")
	private Long hmOrderNo;
	
	@Column(name = "HM_SEASON_NO")
	private Long hmSeasonNo;

}
