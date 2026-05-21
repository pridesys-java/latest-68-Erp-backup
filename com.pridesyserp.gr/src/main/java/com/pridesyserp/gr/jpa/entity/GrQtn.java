package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_QTN")
public class GrQtn extends Model {

	@Id
	@Column(updatable = false)
	public Long QTN_NO;

    @Column
    public Long PAYMENTTERM_NO;

    @Column
    public Double EPM;

    @Column
    public Double PROPOSED_CM;

	@Column
	public String QTN_ID;

	@Column
	public Date QTN_DATE;

	@Column
	public Date DELIVERY_DATE;

	@Column
	public Date CONFIRM_DATE;

	@Column
	public Long END_BUYER_NO;

	@Column
	public String END_BUYER_CONTACT_PERSON;

	@Column
	public String CONTACT_PERSON;

	@Column
	public Long BUYER_NO;

	@Column
	public String COMM_TYPE;

	@Column
	public Double L_COMM_PC;

	@Column
	public Double L_COMM_VAL;

	@Column
	public Double F_COMM_PC;

	@Column
	public Double F_COMM_VAL;

	@Column
	public Long END_BUYERDEPT_NO;

	@Column
	public Long GMT_ITEM_NO;

	@Column
	public String GARMENTS_DESC;

	@Column
	public Double QTN_RATE;

	@Column
	public Long YEAR;

	@Column
	public Long BUYERSEASON_NO;

	@Column
	public String PROGRAM_NAME;

	@Column
	public BigDecimal MERCHAN_USER_NO;

	@Column
	public Long ASST_MERCHANDISER_ID;

	@Column
	public Long PPH_PM;

	@Column
	public Long PPH_IE;

	@Column
	public Long PPH_QUOTED;

	@Column
	public String QUOTATION_TYPE;

	@Column
	public String REF_QTN_NO;

	@Column
	public Double COMMERCIAL_COST_PCT;

	@Column
	public Double LINE_COST;

	@Column
	public Long DAILY_HOUR;

	@Column
	public Double FAB_COST;

	@Column
	public Double ACC_COST;

	@Column
	public Double OTHERS_SUPPORT_COST;

	@Column
	public Double PACKING_COST;

	@Column
	public String MEASUREMENT_SIZE;

	@Column
	public String COST_TYPE;

	@Column
	public Long STATUS;

	@Column
	public Double PROFIT_PCT;

	@Column
	public Date SUBMIT_DEADLINE;

	@Column
	public Long DELMODE_NO;

	@Column
	public Long PAYMODE_NO;

	@Column
	public Long PACKTYPE_NO;

	@Column
	public String PPH_IE_BY;

	@Column
	public String PPH_PM_BY;

	@Column
	public String PPH_IE_QUOTED;

	@Column
	public Long ACCEPT_STATUS;

	@Column
	public Date ACCEPT_DATE;

	@Column
	public Double ACCEPT_RATE;

	@Column
	public Long ACCEPT_UNIT;

	@Column
	public Long APPROVED_STATUS;

	@Column
	public Long APPROVE_BY;

	@Column
	public Date APPROVED_DATE;

	@Column
	public Double SMS_COST;

	@Column
	public Double TARGET_FOB;

	@Column
	public Double REQUIRED_GROSS_CM;

	@Column
	public Double CLAIM_COST;

	@Column
	public Double AIRFREIGHT_COST;

	@Column
	public Double OTHERS_COST;

	@Column
	public String COST_NOTES;

	@Column
	public String GMT_TYPE;

	@Column
	public Long RECOMMEND_BY_NO;

	@Column
	public Date RECOMMEND_DATE;

	@Column
	public String TOP_BOTTOM;

	@Column
	public Date SEND_TO_AUDIT_DATE;

	@Column
	public Date AUDIT_RCV_DATE;

	@Column
	public Long AUDIT_BY;

	@Column
	public Double SMV;

	@Column
	public Double ADDITIONAL_COMM_COST_PCT;

	@Column
	public String PROJECTION_TYPE;

	@Column
	public String RM_TYPE;

	@Column
	public String DESCR;

	@Column
	public Long BUYER_STYLE_NO;

	@Column
	public Long ORDER_QTY;

	@Column
	public Date EXPECT_CONFIRM_DATE;

	@Column
	public String PO_NO;

	@Column
	public Long PROBABILITY_LEVEL;

	@Column
	public Long CHECK_BY;

	@Column
	public Date CHECK_DATE;

	@Column
	public String COSTING_MODE;

	@Column
	public Double SMV_RATE;

	@Column
	public Long MACHINE_QTY;

	@Column
	public Long MACHINE_RATE;

	@Column
	public Long BUYERSTYLE_NO;

	@Column
	public Long ACC_HOLDER_NO;

	@Column
	public Long PLANNED_EFF;

	@Column
	public Double CORPORATE_COST_PCT;

	@Column
	public Double CORPORATE_COST_VAL;

	@Column
	public Double NET_FOB;

	@Column
	public Long STATUS_NO;

	@Column
	public Long SEND_BACK_STATUS_NO;

	@Column
	public Long AMENDMENT_NO;

	@Column
	public Long APPROVED_FLAG;

	@Column
	public Double AIT_COST;

	@Column
	public String PROCESS_TYPE;

	@Transient
	public List<GrQtnfab> GR_QTNFAB;

	@Transient
	public List<GrQtnoffer> GR_QTNOFFER;

	@Transient
	public List<GrQtnDtl> GR_QTNQTYDTL;

	@Transient
	public List<GrQtnSize> GR_QTNSIZE;
	
	@Column
	public Double DEFERRED_COST_PCT;
	
	@Column
	public Double DEFERRED_COST_VAL;

	// #IMPORT_SECTION#
}
