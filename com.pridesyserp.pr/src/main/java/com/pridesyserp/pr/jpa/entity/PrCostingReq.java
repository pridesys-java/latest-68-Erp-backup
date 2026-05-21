package com.pridesyserp.pr.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.sql.Date;

@Entity
@Table(name = "PR_COSTING_REQ")
public class PrCostingReq extends Model {

    @Id
    @Column(updatable = false)
    public Long COSTING_REQ_NO;

    @Column
    public String COSTING_REQ_ID;

    @Column
    public Long FAB_ANALYSIS_NO;

    @Column
    public Date REQ_DATE;

    @Column
    public Long ITEM_NO;

    @Column
    public Long ORDER_QTY;

    @Column
    public Date DELIVERY_DATE;

    @Column
    public Long NO_OF_COLOR;

    @Column
    public String COSTING_ON;

    @Column
    public Long REQ_TYPE;

    @Column
    public Long CUSTOMER_NO;

    @Column
    public String REF_BUYER;

    @Column
    public Long SALES_EMP_NO;

    @Column
    public Long MARKETING_EMP_NO;

    @Column
    public String PRINT_TYPE;

    @Column
    public Long CURRENCY_NO;

    @Column
    public Double STATUS_NO;

    @Column
    public Double NEXT_STATUS_NO;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public String APPROVE_STATUS;

    @Column
    public String CUTTABLE_WIDTH;

}

