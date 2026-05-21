package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;

import lombok.Data;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Data
@Entity
@Table(name = "GR_HM_ORDER_DETAILS")
public class GrHmOrderDetails extends Model {

	@Id
	@Column(updatable = false, name = "ORDER_DETAILS_NO")
	private Long orderDetailsNo;

	@Column(name = "ORDER_NUMBER")
	private String orderNumber;

	@Column(name = "ORDER_PLACED_DATE")
	private Date orderPlacedDate;

	@Column(name = "ORDER_CATEGORY")
	private String orderCategory;

	@Column(name = "SUPPLIER_NAME")
	private String supplierName;

	@Column(name = "OPTION_NUMBER")
	private String optionNumber;

	@Column(name = "PRODUCT_DEVELOPMENT_NUMBER")
	private String productDevelopmentNumber;

	@Column(name = "PRODUCT_DESCRIPTION")
	private String productDescription;

	@Column(name = "PRODUCT_NUMBER")
	private String productNumber;

	@Column(name = "PRODUCT_NAME")
	private String productName;

	@Column(name = "SEASON")
	private String season;

	@Column(name = "CUSTOMS_CUSTOMER_GROUP")
	private String customsCustomerGroup;

	@Column(name = "TYPE_OF_CONSTRUCTION")
	private String typeOfConstruction;

	@Column(name = "COUNTRY_OF_PRODUCTION")
	private String countryOfProduction;

	@Column(name = "COUNTRY_OF_ORIGIN")
	private String countryOfOrigin;

	@Column(name = "TERMS_OF_PAYMENT")
	private String termsOfPayment;

	@Column(name = "PACKAGING_MODE")
	private String packagingMode;

	@Column(name = "NUMBER_OF_PIECES")
	private Long numberOfPieces;

	@Column(name = "SALES_MODE")
	private String salesMode;

	@Column(name = "SUPPLIER_CODE")
	private String supplierCode;

	@Column(name = "AMOUNT")
	private Double amount;

	@Column(name = "CURRENCY_ISO_CODE")
	private String currencyIsoCode;

	@Column(name = "PT_PRODUCT_NUMBER")
	private String ptProductNumber;

	@Column(name = "COUNTRY_OF_DELIVERY")
	private String countryOfDelivery;

	@Column(name = "SIZE_SCALE_CODE")
	private String sizeScaleCode;

	@Column(name = "MODIFIED_DATE")
	private Date modifiedDate;
	
	@Column(name = "HM_ORDER_NO")
	private Long hmOrderNo;
	
	@Column(name = "HM_SEASON_NO")
	private Long hmSeasonNo;

	@Transient
	List<GrHmArticles> articles;

	@Transient
	List<GrHmDeliveries> deliveries;

}
