package com.pridesyserp.sl.jpa.entity;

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
@Table(name = "SL_BILLCOLLECTION_DIST")
public class SlBillcollectionDist extends Model {

    @Id
    @Column(updatable = false)
    public Long COLLDISTNO;

    @Column
    public Date TRAN_DATE;

    @Column
    public Long COLL_NO;

    @Column
    public Long ACC_NO;

    @Column
    public Double DR;

    @Column
    public Double CR;

    @Column
    public String DESCR;

    @Column
    public Long CURRENCY_NO;

    @Column
    public Double EXCHANGE_RATE;

    @Column
    public Long COST_NO;

    @Column
    public Long BA_NO;

    @Column
    public String CHEQUE_NO;

    @Column
    public Date CHEQUE_DATE;

    @Column
    public String BANK_NAME;

    @Column
    public String BANK_ACCNO;

    @Column
    public String CHK_REC_NO;

    @Column
    public Date CHK_REC_DATE;

    @Column
    public Date CHK_DEP_DATE;

    @Column
    public Date CHK_VOID_DATE;

    @Column
    public String CHK_DESCRIPTION;

    @Column
    public String DR_CR_TYPE;

    @Transient
    public String ACC_NAME;

    @Transient
    public String COST_NAME;

    @Transient
    public String C_NAME;
    
       @Transient
    public String BA_NAME;
 

}
