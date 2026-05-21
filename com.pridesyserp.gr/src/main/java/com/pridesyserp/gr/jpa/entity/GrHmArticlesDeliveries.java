package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import lombok.Data;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Data
@Entity
@Table(name = "GR_HM_ARTICLE_DELIVERIES")
public class GrHmArticlesDeliveries extends Model {

	@Id
	@Column(name = "ARTICLE_DELIVERIES_NO", updatable = false)
	private Long articleDeliveriesNo;

	@Column(name = "DELIVERIES_NO", nullable = false)
	private Long deliveriesNo;

	@Column(name = "ARTICLE_NUMBER")
	private String articleNumber;

	@Column(name = "DISTRIBUTION_PACK_MODE")
	private String distributionPackMode;

	@Column(name = "QUANTITY")
	private Long quantity;

	@Column(name = "NO_OF_ASSORTMENTS")
	private Long noOfAssortments;
	
	@Column(name = "HM_ORDER_NO")
	private Long hmOrderNo;
	
	@Column(name = "HM_SEASON_NO")
	private Long hmSeasonNo;

	@Transient
	private List<GrHmVariants> variants;

}
