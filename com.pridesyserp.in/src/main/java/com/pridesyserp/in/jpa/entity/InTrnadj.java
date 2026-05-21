package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model; 
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_TRNADJ")
public class InTrnadj extends Model {

    @Id
    @Column(updatable = false)
    public Long TRNADJ_NO;

    @Column
    public String TRNADJ_ID;

    @Column
    public Date TRNADJ_DATE;

    @Column
    public Long CURR_BU;

    @Column
    public String DESCR;

    @Column
    public Long ISSUED_FLAG;

    @Column
    public Long CURRENCY_NO;

    @Column
    public Long EXCHANGE_RATE;

    @Column
    public Date GL_POST_DATE;

    @Column
    public Long TRN_BY;

    @Column
    public Long MC_TRN_NO;

    @Column
    public String ITEM_TYPE;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public Long APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

    @Transient
    public List<InTrndtladj> DTL_LIST;

    //#IMPORT_SECTION#
}
