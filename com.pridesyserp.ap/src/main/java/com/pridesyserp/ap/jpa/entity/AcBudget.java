package com.pridesyserp.ap.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "AC_BUDGET")
public class AcBudget extends Model {

    @Id
    @Column(updatable = false)
    public Long BUDGET_NO;

    @Column
    public Long ACC_NO;

    @Column
    public Long AMT;

    @Column
    public Double REVISED_AMT;

    @Column
    public String DESCR;

    @Column
    public Long COST_NO;

    @Column
    public Long BUDGET_PERIOD_NO;

    @Column
    public Long BA_NO;

    @Column
    public String REMARKS;

    @Column
    public Long BUDGETINFO_NO;

    @Column
    public Long BU_NO;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public Long APPROVE_BY;

    @Column
    public Long STATUS;

    @Column
    public String COMMENTS_BU;

    @Column
    public String COMMENTS_FIN_CHK;

    @Column
    public String COMMENTS_VERIFY;

    @Column
    public String COMMENTS_APPROVE;

    @Transient
    public List<AcBudgetdtl> AC_BUDGETDTL;

    //#IMPORT_SECTION#
}
