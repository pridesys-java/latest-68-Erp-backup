package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_BBLC")
public class GrBblc extends Model {

    @Id
    @Column(updatable = false)
    public Long BBLC_NO;

    @TableId
    @Column(updatable = false)
    public String BBLC_ID;

    @Column
    public String ENTRY_NO;

    @Column
    public Date BBLC_DATE;

    @Column
    public Double BBLC_VAL;

    @Column
    public String ITEM_TYPE;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public Long ISSUING_BANK_NO;

    @Column
    public Long ADVISING_BANK_NO;

    @Column
    public Long PAYMODE_NO;

    @Column
    public Long TENOR_NO;

    @Column
    public Date DOCUMENT_SUBMIT_DATE;

    @Column
    public Date BBLC_COMPLETE_ON_DATE;

    @Column
    public Date HANDOVER_TO_SUPPLIER_DATE;

    @Column
    public Long DELMODE_NO;

    @Column
    public String LC_TYPE;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public String LC_FILE_NO;

    @Column
    public Long CONTRACT_NO;

    @Column
    public String HS_CODE;

    @Column
    public String COVER_NOTE;

    @Column
    public String DESC_OF_GOODS;

    @Column
    public Long COUNTRY_NO;

    @Column
    public String COUNTRY_OF_ORIGIN;

    @Column
    public Double BTB_OPEN_CHARGE;

    @Column
    public Double BTB_ACCEPT_CHARGE;

    @Column
    public Double BTB_DISCOUNT;

    @Column
    public Double BTB_AIR_CHARGE;

    @Column
    public Double BTB_OTHER_CHARGE;

    @Column
    public Double BTB_BANK_CHARGE;

    @Column
    public Double BTB_FINANCIAL_CHARGE;

    @Column
    public Long IF_INTERNAL;

    @Column
    public Double TOLERANCE_PCT;

    @Column
    public String LOAD_PORT_NAME;

    @Column
    public String DEST_PORT_NAME;

    @Column
    public String LCAF_NO;

    @Column
    public Long COST_NO;

    @Column
    public Long AMENDMENT_NO;

    @Column
    public Date AMENDMENT_DATE;

    @Column
    public Date EXPIRY_DATE;

    @Column
    public Date LAST_SHIPMENT_DATE;

    @Column
    public Long AMENDMENT_BY;

    @Column
    public Long APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public String BBLC_FILE_NO;

    @Column
    public String MATURITY_TYPE;

    @Column
    public Long CURRENCY_NO;

    @Column
    public Long STATUS_NO;

    @Column
    public Long SEND_BACK_STATUS_NO;

    @Transient
    public List<GrBblcdependency> DTL_LIST_BBLCDEPENDENCY;

    @Transient
    public List<GrBblcterms> DTL_LIST_BBLCTERMS;

    @Transient
    public List<GrBblcaddicol> DTL_LIST_BBLCADDICOL;

    @Transient
    public List<GrBblcpi> DTL_LIST_BBLCPI;

    @Transient
    public Long ALERT_NO;

    @Transient
    public Long IF_BBLC_APPROVAL_LAYER_EXIST;

    @Transient
    public Long APP_PROCESSTYPE_NO;

    @Transient
    public String REMARKS;

    @Transient
    public Long ISSUING_BANK_N;
    @Transient
    public Double SUM_PI_VAL;

    @Transient
    public Long APP_FLAG;

    @Transient
    public Long PI_NO;

    @Transient
    public Long PI_CHK;

    @Transient
    public String MSG_PI_CHK;

}
