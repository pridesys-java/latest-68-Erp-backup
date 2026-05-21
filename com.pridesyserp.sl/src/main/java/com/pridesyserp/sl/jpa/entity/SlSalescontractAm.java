package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SL_SALESCONTRACT_AM")
public class SlSalescontractAm extends Model {

    @Id
    @Column(updatable = false)
    public Long CONTRACT_AM_NO;
    @Column
    public Long CONTRACT_NO;

    @Column
    public Long CUSTOMER_NO;

    @Column
    public Date OPENING_DATE;

    @Column
    public Long PARENTCONTRACT_NO;

    @Column
    public String DOCUMENT_ID;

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
    public String RECEIVE_THROUGH;

    @Column
    public Double PURCHASE_PERCENTAGE;

    @Column
    public Long CURRENCY_NO;

    @Column
    public String CUSTOMERS_BANK;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Long AGENCY_NO;

    @Column
    public Long INACTIVE_STAT;

    @Column
    public Long COST_NO;

    @Column
    public Long PARENT_COST_NO;

    @Column
    public Long SALES_ACC_NO;

    @Column
    public Long LACOMM_ACC_NO;

    @Column
    public Long LACOMM_OFFSET_ACC_NO;

    @Column
    public String BUYER_DOC_REF;

    @Column
    public String BUYER_DOC_QUANTITY;

    @Column
    public String BUYER_DOC_DESCRIPTION;

    @Column
    public String BUYER_DOC_DATE;

    @Column
    public String BUYER_DOC_REGNO;

    @Column
    public Long FACOMM_ACC_NO;

    @Column
    public Long FACOMM_OFFSET_ACC_NO;

    @Column
    public Long APPROVE_BY;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public Double LC_VALUE;

    @Column
    public Long LC_OPENER_NO;

    @Column
    public String COL4;

    @Column
    public Long UD_RCV;

}
