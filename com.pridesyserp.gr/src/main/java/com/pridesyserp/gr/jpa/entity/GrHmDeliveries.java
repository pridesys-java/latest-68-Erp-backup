package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;

import lombok.Data;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Data
@Entity
@Table(name = "GR_HM_DELIVERIES")
public class GrHmDeliveries extends Model {

	@Id
	@Column(name = "DELIVERIES_NO", updatable = false)
	private Long deliveriesNo;

	@Column(name = "ORDER_DETAILS_NO", nullable = false)
	private Long orderDetailsNo;

	@Column(name = "PLANNING_MARKET_CODE")
	private String planningMarketCode;

	@Column(name = "PLANNING_MARKET_SHORT_NAME")
	private String planningMarketShortName;

	@Column(name = "PRINT_TEXT_SHORT")
	private String printTextShort;

	@Column(name = "PRINT_TEXT_LONG")
	private String printTextLong;

	@Column(name = "TIME_OF_DELIVERY_DATE")
	private Date timeOfDeliveryDate;

	@Column(name = "TIME_OF_DELIVERY_WEEK")
	private Long timeOfDeliveryWeek;

	@Column(name = "PACK_TYPE")
	private String packType;

	@Column(name = "AVE_BP_AMOUNT")
	private BigDecimal aveBpAmount;

	@Column(name = "AVE_BP_CURRENCY_IS_OCODE")
	private String aveBpCurrencyIsoCode;

	@Column(name = "AVE_BPIC_AMOUNT")
	private BigDecimal aveBpicAmount;

	@Column(name = "AVE_BPIC_CURRENCY_IS_OCODE")
	private String aveBpicCurrencyIsoCode;
	
	@Column(name = "HM_ORDER_NO")
	private Long hmOrderNo;
	
	@Column(name = "HM_SEASON_NO")
	private Long hmSeasonNo;

	@Transient
	List<GrHmArticlesDeliveries> articleDeliveries;

}
