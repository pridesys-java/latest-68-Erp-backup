package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_ORDERACC")
public class GrOrderacc extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDERACC_NO;

    @Column
    public Long ORDER_NO;

    @Column
    public Long ITEM_NO;

    @Column
    public String ACC_UNIT;

    @Column
    public String ITEM_DESC;

    @Column
    public Double UNIT_CONSUM;

    @Column
    public Long CONSUM_UNIT;

    @Column
    public Double WASTAGE_PC;

    @Column
    public Double WASTAGE_VALUE;

    @Column
    public Double UNIT_CONVERSION;

    @Column
    public Double MARKET_RATE;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public String NOMINEE_STATUS;

    @Column
    public String ACC_STATUS;

    @Column
    public String COLOR_FACT;

    @Column
    public String COLOR_FACT_TYPE;

    @Column
    public String SIZE_FACT;

    @Column
    public String SIZE_FACT_TYPE;

    @Column
    public String DEFAULT_ACC_COLOR;

    @Column
    public Long ORDER_SL;

    @Column
    public Long PACK_UOM_NO;

    @Column
    public Long UOM_NO;

    @Column
    public String PO_FACT;

    @Column
    public String USED_PLACE;

    @Column
    public Long BUDGET_ITEM_NO;

    @Column
    public Long CURRENCY_NO;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public Long APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

    @Column
    public Long SUBMIT_BY;

    @Column
    public Date SUBMIT_DATE;

    @Column
    public Long ORDERBUDGETDTL_NO;

    @Column
    public Long STATUS_NO;

    @Column
    public Double SEND_BACK_STATUS_NO;

    @Column
    public String COUNTRY_FACT;

    @Column
    public Long ALLOCATION_NO;

    @Column
    public String CODE_FACT;

    @Column
    public Long AMENDMENT_NO;

    @Column
    public Date AMENDMENT_DATE;

    @Column
    public Long APPROVED_FLAG;

    @Column
    public Date EXPECTED_DATE;
    
    @Column
    public Long PAYMENTTERM_NO;
        
    @Column
    public Long AFFECTED_QTY;

    @Transient
    public List<GrAccCountrywiseCode> GR_ACC_COUNTRYWISE_CODE;

    @Transient
    public List<GrOrderacccolor> GR_ORDERACCCOLOR;

    @Transient
    public List<GrOrderaccpo> GR_ORDERACCPO;

    @Transient
    public List<GrAccColorsizeCode> GR_ACC_COLORSIZE_CODE;

    
    //#IMPORT_SECTION#

}
