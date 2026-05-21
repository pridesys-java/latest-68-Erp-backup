/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author LENOVO
 */
@Entity
@Table(name = "IN_PURREQ")
public class InPurreqStat extends Model {

    @Id
    @Column(updatable = false)
    public Long PREQ_NO;

//    @TableId
//    @Column(updatable = false)
//    public String PREQ_ID;
    @Column()
    public String PREQ_ID;

    @Column
    public Date PREQ_DATE;

    @Column
    public Long PREQ_FROM;

    @Column
    public Long REQ_BY;

    @Column
    public String DESCRIPTION;

    @Column
    public Long CUR_NO;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Date EXPECTED_DATE;

    @Column
    public Long PREQ_TO;

    @Column
    public Long IN_REQ_NO;

    @Column
    public Long INACTIVE_PURCHASE;

    @Column
    public Long FILE_NO;

    @Column
    public Long FILE_SIZE;

    @Column
    public String FILE_NAME;

    @Column
    public String FILE_EXT;

    @Column
    public Long COST_NO;

    @Column
    public Long METHOD_NO;

    @Column
    public Date START_DATE;

    @Column
    public Long PURPOSE_NO;

    @Column
    public Long DEADLINE_NO;

    @Column
    public Long AMOUNT_NO;

    @Column
    public Long FREQUENCY_NO;

    @Column
    public Long TYPE_OF_PROCUREMENT_NO;

    @Column
    public Long NATURE_OF_PROCUREMENT_NO;

    @Column
    public Long NO_OF_SUPPLIER;

    @Column
    public Long PREQ_TYPE_LOOKUPDTL_NO;

    @Column
    public Long IS_FUND_AVAILABLE;

    @Column
    public Long IS_BUDGET_AVAILABLE;

    @Column
    public Long APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

    @Column
    public Long WO_REQUIRED;

    @Column
    public Long LC_REQUIRED;

    @Column
    public Long SETTLEMENT_FLAG;

    @Column
    public Long RECEIVE_STORE_NO;

    @Column
    public Long ACC_NO;

    @Column
    public String HEADER;

    @Column
    public Double CONSUMED_AMT;

    @Column
    public String PRC_COMMENTS;

    @Column
    public String FIN_COMMENTS;

    @Column
    public Double SPECIAL_BUDGET;

    @Column
    public String REF_NO;

    @Column
    public Date REF_DATE;

    @Column
    public String UD_COMMENTS;

    @Column
    public Long IS_FUND_AVAILABLE_FIN;

    @Column
    public Long IS_BUDGET_AVAILABLE_FIN;

    @Column
    public Long IS_FUND_AVAILABLE_PROC;

    @Column
    public Long IS_BUDGET_AVAILABLE_PROC;

    @Column
    public Long COMPLETE_FLAG;

    @Column
    public Long EMR_FLAG;

    @Column
    public String PRIORITY_LEVEL;

    @Column
    public String PRIORITY_NOTE;

    @Column
    public Long PROC_RCV_FLAG;

    @Column
    public Long PROC_RCV_BY;

    @Column
    public Date PROC_RCV_DATE;

    @Column
    public Long STATUS_NO;

    @Column
    public Long REQ_TYPE;

    @Column
    public String BUYER_NAME;

    @Column
    public Long REQ_FOR;

    @Column
    public String NLS_HEADER;

    @Column
    public String NLS_DESCRIPTION;

    @Transient
    public String CATEGORY_NAME;

    @Transient
    public String ITEM_NAME;

    @Transient
    public String ITEM_ID;

    @Transient
    public String DESCR;

    @Transient
    public String BRAND;

    @Transient
    public String MODEL_INFO;

    @Transient
    public Long APPROVE_EMP_NO;

    @Transient
    public Long DA_CHECK;

    @Transient
    public String REMARKS;

    @Transient
    public Long BU_NO;

    @Transient
    public String SUBMENU_ID;

    @Transient
    public String APP_PROCESSTYPE_NO;

    @Transient
    public List<InPurreqdtl> DTL_LIST;

    @Transient
    public List<InPurreqsupplier> DTL_LIST_SUPPLIER;

    @Transient
    public List<InPurreqsupplier> DTL_LIST_PURREQSUPPLIER;

    @Transient
    public Date DATE;

    @Transient
    public Long APPROVAL_NO;

    @Transient
    public Long LEVEL_SEQ;
    @Transient
    public Long MAXLEVEL;

    @Transient
    public String STATUS;

    @Transient
    public Long APPROVE_FLAG;
    @Transient
    public Date NewDate;

    @Transient
    public String PREQ_TO_NAME;

    @Transient
    public String PREQ_FROM_NAME;

    @Transient
    public String REQ_BY_NAME;

    @Transient
    public String C_NAME;

    @Transient
    public String COST_NAME;

    @Transient
    public String RCV_STORE;

    @Transient
    public String APPROVED_BY;

    @Transient
    public String METHOD_NAME;

    @Transient
    public String PURPOSE_NAME;

    @Transient
    public String SUPPLIER_NAME;

    @Transient
    public Long APP_NO;

    @Transient
    public String PREQ_STAT;
    
     @Transient
    public String UOM;
  
    @Transient
    public Long CURRENT_LEVEL_SEQ;

    @Transient
    public Long AUTHORITY_MAXLEVEL_CHK;
    
      @Transient
    public Long CURRENT_APP_NO;
      
}
