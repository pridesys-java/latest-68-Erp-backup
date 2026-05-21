package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_SERVICE")
public class SlService extends Model {

	@Id
	@Column(updatable = false)
	public Long SERVICE_NO;

	@Column
	public String SERVICE_ID;

	@Column
	public Date SERVICE_DATE;

	@Column
	public Long CUSTOMER_NO;

	@Column
	public String DESCR;

	@Column
	public Long SERVICE_TYPE;

	@Column
	public String CONTRACT_NO;

	@Column
	public Long CONTRACT_AMT;

	@Column
	public Date CONTRACT_ST_DATE;

	@Column
	public Date CONTRACT_END_DATE;

	@Column
	public Long CONTRACT_DURATION;

	@Column
	public Long SIGNING_AMT;

	@Column
	public Long BILL_FREQUENCY;

	@Column
	public Date INSTALLMENT_ST_DATE;

	@Column
	public Date INSTALLMENT_END_DATE;

	@Column
	public Long MONTHLY_AMT;

	@Column
	public Long BILL_INC_PCT;

	@Column
	public Long INCREMENT_FREQUENCY;

	@Column
	public Date FRIST_INCREMENT;

	@Column
	public Long MANAGEMENT_FEE;

	@Column
	public Long WITH_HOLDING_TAX;

	@Column
	public String PAYMENT_FREQUENCE;

	@Column
	public Long NO_OF_INSTALLMENT;

	@Column
	public Long APPROVED_BY;

	@Column
	public Long PAYMENT_INTERVAL;

	@Column
	public Long BILL_FLAG;

	@Column
	public Long CUR_NO;

	@Column
	public Long EXCHANGE_RATE;

	@Column
	public Long START_BILL_NO;

	@Column
	public String BODY_OF_LETTER;

	@Column
	public Long PROJECT_STATUS;

	@Column
	public Long SERVICE_AREA;

	@Column
	public Long COLLECTION_TYPE;

	@Column
	public Long PROJECT_NO;

	@Column
	public Long BANKDTL_NO;

	@Column
	public Date SIGNING_DATE;

	@Column
	public Long SERVICE_CHARGE_PCT;

	@Column
	public Long DISCOUNT_PCT;

	@Column
	public String SERVICE_TYPE_DISPLAY;

	@Transient
	public List<SlServicedtl> SL_SERVICEDTL;

}
