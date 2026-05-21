package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import lombok.Data;
import java.math.BigDecimal;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Data
@Entity
@Table(name = "GR_HM_ARTICLES")
public class GrHmArticles extends Model {

	@Id
	@Column(name = "ARTICLES_NO", updatable = false)
	private Long articlesNo;

	@Column(name = "ORDER_DETAILS_NO", nullable = false)
	private Long orderDetailsNo;

	@Column(name = "ARTICLE_NUMBER")
	private String articleNumber;

	@Column(name = "ARTICLE_DESCRIPTION")
	private String articleDescription;

	@Column(name = "APPEARANCE")
	private String appearance;

	@Column(name = "PRICE_TAG_ARTICLE_NUMBER")
	private String priceTagArticleNumber;

	@Column(name = "COLOUR_CODE")
	private String colourCode;

	@Column(name = "COLOUR")
	private String colour;

	@Column(name = "AMOUNT")
	private BigDecimal amount;

	@Column(name = "CURRENCY_ISO_CODE")
	private String currencyIsoCode;
	
	@Column(name = "HM_ORDER_NO")
	private Long hmOrderNo;
	
	@Column(name = "HM_SEASON_NO")
	private Long hmSeasonNo;

}
