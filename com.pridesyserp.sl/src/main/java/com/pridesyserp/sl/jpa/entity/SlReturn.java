package com.pridesyserp.sl.jpa.entity;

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
@Table(name = "SL_RETURN")
public class SlReturn extends Model {

    @Id
    @Column(updatable = false)
    public Long SR_NO;

    @TableId
    @Column(updatable = false)
    public String SR_ID;

    @Column
    public Long SI_NO;

    @Column
    public Date RETURN_DATE;

    @Column
    public Double ADJ_VAT;

    @Column
    public Double ADJ_DISCOUNT;

    @Column
    public Double ADJ_GRAND_TOTAL;

    @Column
    public Double ADJ_SALES_TOTAL;

    @Column
    public Long EMP_NO;

    @Column
    public String DESCRIPTION;

    @Column
    public Long AC_VOUCHER_NO;

    @Column
    public String VOID_FLG;

    @Column
    public Double ADJ_COM_AMT;

    @Column
    public Double ADJ_VAT_AMT;

    @Column
    public Double ADJ_OTHERS_AMT;

    @Column
    public Double ADJ_AIT_AMT;

    @Column
    public Long AC_POST_FLAG;

    @Column
    public Date GL_POSTING_DATE;

    @Column
    public Long DISCOUNT_ITEM;

    @Column
    public Long DISCOUNT_INVOICE;

    @Column
    public Long ROUND_DIFF;

    @Column
    public Long REF_TRN_NO;

    @Column
    public Long SO_NO;

    @Column
    public Long LO_NO;

    @Column
    public Long ACC_NO;

    @Column
    public Long AIT_FLAG;

    @Column
    public Long INC_FLAG;

    @Column
    public Long SC_FLAG;

    @Column
    public Long AIT_VALUE;

    @Column
    public Long INC_VALUE;

    @Column
    public Long SC_VALUE;

    @Column
    public Long REF_NO;

    @Transient
    public String CUSTOMER_NAME;

    @Transient
    public String EMP_NAME;

    @Transient
    public String EMP_ID;

    @Transient
    public List<SlReturndtl> DTL_LIST;

    @Transient
    public Date GL_POSTDATE;

    @Transient
    public Long V_NO;

    @Transient
    public Double COM_SUM;

    @Transient
    public Double VAT_SUM;

    @Transient
    public Double OTHER_SUM;

    @Transient
    public Double AIT_SUM;

    @Transient
    public Double TRADE_DISCOUNT;

    @Transient
    public Double NET_TOTAL;

    @Transient
    public Double GRAND_TOTAL;

    @Transient
    public Long INVOICE_COST_NO;

    @Transient
    public String COST_NAME;

    @Transient
    public String CONTRACT_NO;

    @Transient
    public String ORDER_DATE;

    @Transient
    public String SO_ID;

    @Transient
    public String CUSTOMER_ID;

    @Transient
    public String SALES_TYPE;

    @Transient
    public String DISCOUNT_PCT;

    @Transient
    public String TRN_ID;

    @Transient
    public String V_ID;

    @Transient
    public String REF_TRN_DATE;

    @Transient
    public Date TRN_DATE;

    @Transient
    public String REF_TRN_ID;

    @Transient
    public String INVOICE_DATE;

    @Transient
    public String SI_ID;

    @Transient
    public String SR_LIST;

    @Transient
    public Long SL_NO;
    @Transient
    public Long OUT_STAT;

    @Transient
    public Long TRN_NO;

    @Transient
    public Long GEN_DOC_NO;

    @Transient
    public Long CUSTOMER_NO;

    @Transient
    public Double BASE_VAL_SUM;

    @Transient
    public String DESCR;

    @Transient
    public Long COST_NO;

    @Transient
    public Long CUR_NO;

    @Transient
    public Double EXCHANGE_RATE;

    @Transient
    public Long CURR_BU;

    @Transient
    public Long GL_POSTDT;

}
