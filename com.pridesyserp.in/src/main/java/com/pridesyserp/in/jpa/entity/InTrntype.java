package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_TRNTYPE")
public class InTrntype extends Model {

    @Id
    @Column(updatable = false)
    public Long TRNTYPE_NO;

    @Column
    public String TRN_TYPE;

    @Column
    public Long SUPP_FLAG;

    @Column
    public Long REQ_FLAG;

    @Column
    public Long PRICE_FLAG;

    @Column
    public Long AUTOGEN_FLAG;

    @Column
    public String PREFIX_FORMAT;

    @Column
    public String TRN_NAME;

    @Column
    public Long TRN_BU_FLAG;

    @Column
    public Long WO_FLAG;

    @Column
    public Long REF_TRN_NO_FLAG;

    @Column
    public Long SL_NO;

    @Column
    public Double POSTFIX_LENGTH;

    @Column
    public Long SO_FLAG;

    @Column
    public Long CUSTOMER_FLAG;

    @Column
    public Long GL_INV_VTYPE_NO;

    @Column
    public Long INACTIVE_FLAG;

    @Column
    public Long CONSUMPTION_BU;

    @Column
    public Long COMPANY_ALIAS_FLAG;

    @Column
    public Long REF_TRNTYPE_NO;

    @Column
    public Long FOC_TRN;

    @Column
    public String MC_FLAG;

    @Column
    public Long LO_FLAG;

    @Column
    public Long AUTO_RATE_FLAG;

    @Column
    public Long RATE_REQUIRED;

    @Column
    public Long STOCK_ADJ_TRN;

    @Column
    public Long REFERENCE_NO;

    @Transient
    public String ID_FORMAT;

    @Transient
    public String GL_POSTING_VOUCHER_NAME;

}
