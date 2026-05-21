package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AC_MONEYPAY_DIST")
public class AcMoneypayDist extends Model {

    @Id
    @Column(updatable = false)
    public Long MONEYPAY_DIST_NO;

    @Column
    public Date TRAN_DATE;

    @Column
    public Long MONEYPAY_NO;

    @Column
    public String DR_CR_TYPE;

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

}
