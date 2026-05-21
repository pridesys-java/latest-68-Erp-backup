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
@Table(name = "IN_LOANREQ")
public class InLoanreq extends Model {

    @Id
    @Column(updatable = false)
    public Long REQ_NO;

    @TableId
    @Column(updatable = false)
    public String REQ_ID;

    @Column
    public Date REQ_DATE;

    @Column
    public Long REQ_FROM;

    @Column
    public Long REQ_TO;

    @Column
    public String LOANREQ_TYPE;

    @Column
    public Date EXPECTED_DATE;

    @Column
    public Long CUSTOMER_NO;

    @Column
    public Long EMR_FLAG;

    @Column
    public Long ACK_FLAG;

    @Column
    public Long ACK_BY;

    @Column
    public String DESCR;

    @Column
    public String ISSUED_FLAG;

    @Column
    public Long REQ_BY;

    @Column
    public String RCV_FLAG;

    @Column
    public String REQ_STATUS;

    @Column
    public Long CUR_NO;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Long COST_NO;

    @Column
    public Long FILE_NO;

    @Column
    public Long FILE_SIZE;

    @Column
    public String FILE_NAME;

    @Column
    public String FILE_EXT;

    @Column
    public Long PARENT_REQ_NO;

    @Column
    public Long BOMGROUP_NO;

    @Column
    public String PRIORITY_LEVEL;

    @Column
    public String REQ_TYPE;

    @Column
    public String PRIORITY_NOTE;

    @Column
    public String ITEM_TYPE;

    @Column
    public Long REF_COMPANY_NO;

    @Column
    public Long SETTLEMENT_FLAG;

    @Column
    public String SETTLE_REASON;

    @Transient
    public Long APPROVE_FLAG;
    @Transient
    public List<InLoanreqdtl> DTL_LIST;

    @Transient
    public Long BU_NO;

    @Transient
    public String BU_NAME;

    @Transient
    public String STATUS;

    @Transient
    public String CUSTOMER_NAME;
    @Transient
    public String CUR_NAME;
    @Transient
    public String COST_NAME;
    @Transient
    public String PP_FLAG;
    @Transient
    public String SALESDOCUMENT_ID;

    @Transient
    public String EMP_NAME_ID;

}
