package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_PURCONTRACT")
public class InPurcontract extends Model {

    @Id
    @Column(updatable = false)
    public Long PURCONTRACT_NO;
        
    @Column
    public Long STATUS_NO;
        
    @Column
    public Long NEXT_STATUS_NO;
        
    @Column
    public Long APPSET_NO;
        
    @Column
    public String APPROVE_STAT;
       
    @Column
    public Date APPROVE_DATE;
        
    @Column
    public Double ADDITIONAL_CHARGE;
        
    @Column
    public Long DELIVERY_MODE;
        
    @Column
    public Long INCOTERMS;
        
    @Column
    public Long METHOD_OF_PAYMENT;
        
    @Column
    public Long TERMS_OF_PAYMENT;
        
    @Column
    public Long NEGOTIATION_ON;
        
    @Column
    public String IP_NO;
       
    @Column
    public Date IP_DATE;
        
    @Column
    public Long LOCAL_AGENT_NO;
        
    @Column
    public String SWIFT_CODE;
       
    @Column
    public String ACC_NO;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public Date OPENING_DATE;

    @Column
    public Long PARENTPURCONTRACT_NO;

    @Column
    public String PURDOCUMENT_ID;

    @Column
    public Date EXPIRY_DATE;

    @Column
    public Long DOCTYPE_NO;

    @Column
    public Long AMENDMENT_NO;

    @Column
    public Date AMENDMENT_DATE;

    @Column
    public Long TENURE_NO;

    @Column
    public String SALES_TERM;

    @Column
    public Long OWN_BANKDTL_NO;

    @Column
    public String SEND_THROUGH;

    @Column
    public Long CURRENCY_NO;

    @Column
    public String SUPPLIER_BANK;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Long COST_NO;

    @Column
    public Long V_NO;

    @Column
    public Date GL_POSTDATE;

    @Column
    public Long INACTIVE_STAT;

    @Column
    public Long LBL_OFFSET_ACC_NO;

    @Column
    public Long LBL_ACC_NO;

    @Column
    public Long SALES_CONTRACT_NO;

    @Column
    public Long PARENT_COST_NO;

    @Column
    public Long ACCPT_ACC_NO;

    @Column
    public Long ACCPT_OFFSET_ACC_NO;

    @Column
    public Double ACCPT_EX_RATE;

    @Column
    public Double ACCPT_PERCENT_RATE;

    @Column
    public Double OPEN_OTHERS_CHARGE;

    @Column
    public Double ACCPT_OTHERS_CHARGE;

    @Column
    public Long FILE_NO;

    @Column
    public Long FILE_SIZE;

    @Column
    public String FILE_NAME;

    @Column
    public String FILE_EXT;

    @Column
    public Double PURCONT_AMOUNT;

    @Column
    public Long APPROVE_BY;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public Double ADJUSTMENT_AMOUNT;

    @Column
    public String LC_FILE_NO;

    @Column
    public Double LC_VALUE;

    @Column
    public String TENURE_ON;

    @Column
    public Long RECEIVE_STORE_NO;

    @Column
    public Long SUPPLIER_BANKDTL_NO;

    @Column
    public Double ACCPT_MIN_AMT;

    @Column
    public String GL_DESCR;

    @Column
    public String CONTRACT_DESCRIPTION;

    @Column
    public Double TOLERANCE_PER;

    @Column
    public Long BU_NO;

    @Column
    public Date DOCUMENT_RELEASE_DATE;

    @Column
    public Date DUTY_SCHEDULE_DATE;

    @Column
    public String LC_PAYMENT_TYPE;

    @Column
    public String COVER_ORG;

    @Column
    public String COVER_ORG_ADDR;

    @Column
    public String LCAF_NO;

    @Column
    public String IRC_NO;

    @Column
    public String TIN_NO;

    @Column
    public String VAT_NO;

    @Column
    public String PARTIAL_SHIPMENT;

    @Column
    public String TRANS_SHIPMENT;

    @Column
    public Long INSURANCE_SUPPLIER_NO;

    @Column
    public Long PSI_FLAG;

    @Column
    public String DOCUMENTARY_TYPE;

    @Column
    public String COVER_NOTE;

    @Column
    public Long IMPORT_COMPANY_NO;

    @Column
    public Double FREIGHT_CHARGE;

    @Column
    public Long SETTLEMENT_FLAG;

    @Column
    public String SETTLE_NOTE;

    @Column
    public String SETTLEMENT_BY;

    @Column
    public Long FOB_VALUE;

    @Column
    public Long EXPORTER_NO;

    @Column
    public Long IS_FUND;
    

    @Transient
    public List<InPurcontractdtl> DTL_LIST;

    @Transient
    public List<InOthercondition> DTL_LIST_OTHER_CONDITION;

    @Transient
    public List<InPurcondocument> DTL_LIST_PURCONDOCUMENT;

    @Transient
    public List<InContractattach> DTL_LIST_CONTRACTATTACH;

    @Transient
    public List<InItemcost> DTL_LIST_ITEMCOST;

    @Transient
    public List<InLcCostdist> DTL_LIST_COSTDIST;

    @Transient
    public List<InPurconacc> DTL_LIST_PURCONACC;

    @Transient
    public Long SUPPOFFER_NO;

    @Transient
    public Date POST_DATE;

    @Transient
    public Long GL_CHECk;
    @Transient
    public Long VOUCHER_OPTION;

    @Transient
    public String SUPPOFFER_LIST;

    @Transient
    public String COMPANY_NAME;

    @Transient
    public String SUPPLIER;
    @Transient
    public String BU_NAME;
    @Transient
    public String COSTCATEGORY_NAME;

    @Transient
    public String LOC_NAME;

    @Transient
    public String SUPPLIER_NAME;
    @Transient
    public String ACC_NAME;

    @Transient
    public String COST_NAME;

    @Transient
    public String C_NAME;

    @Transient
    public Double DR_E;

    @Transient
    public Double CR_E;

    @Transient
    public String DOCTYPE_NAME;

    @Transient
    public Long V_SUPP_COST_NO;

    @Transient
    public String REPLICA_VALUE1;

    @Transient
    public Long V_SUPP_ACC_NO;
    @Transient
    public Date GL_POSTING_DATE;

    @Transient
    public Double VALUE_RANGE_TWO;
    @Transient
    public Double VALUE_RANGE;

    @Transient
    public String SUPPLIER_ID;
    @Transient
    public String SOURCE_TYPE;

    @Transient
    public String OWN_BANKDTL;
    @Transient
    public Long DURATION_OP_EX_DAY;

    @Transient
    public Double LC_VALUE_MIN;

    @Transient
    public Double LC_VALUE_MAX;
    @Transient
    public String IMPORT_COMPANY_NAME;
    @Transient
    public String DOC_AMENDMENT;

    @Transient
    public String APPROVE_NAME_ID;

    @Transient
    public String DOC;

    @Transient
    public Long VALUE;

}
