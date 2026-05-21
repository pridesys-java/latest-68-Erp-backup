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
@Table(name = "GR_SUPINQUIRY")
public class GrSupinquiry extends Model {

    @Id
    @Column(updatable = false)
    public Long SUPINQUIRY_NO;

    @Column
    public String SUPINQUIRY_ID;

    @Column
    public Date SUPINQUIRY_DATE;

    @Column
    public Date EXPIRE_DATE;

    @Column
    public Date REQUIRED_DATE;

    @Column
    public Long SAMPLE_REQUIRE_FLAG;

    @Column
    public Date SAMPLE_REQUIRE_DATE;

    @Column
    public String ITEM_TYPE;

    @Column
    public Date DEL_DATE;

    @Column
    public Long DEL_COMPANY_NO;

    @Column
    public Long PAYMODE_NO;

    @Column
    public Long MERCHAN_USER_NO;

    @Column
    public Long PAYMENTTERM_NO;

    @Column
    public Long INQUIRY_TYPE;

    @Column
    public Long CURRENCY_NO;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public String REQUIRED_DOC;

    @Column
    public String NOTE;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public Long DELMODE_NO;

    @Column
    public Double STATUS_NO;

    @Column
    public Double NEXT_STATUS_NO;

    @Column
    public Long APPSET_NO;

    @Column
    public String APPROVE_STAT;

    @Column
    public Long APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

    @Column
    public Long BU_NO;

    @Column
    public Long EXCHANGE_RATE_USD;

    @Column
    public Long ORDERPI_NO;

    @Column
    public Long SUBMIT_FLAG;

    @Column
    public Long SUBMIT_BY;

    @Column
    public Date SUBMIT_DATE;

    @Transient
    public List<GrSupinquirysupp> GR_SUPINQUIRYSUPP;

    @Transient
    public List<GrSupinquiryitem> GR_SUPINQUIRYITEM;

    

    
    

    //#IMPORT_SECTION#



}
