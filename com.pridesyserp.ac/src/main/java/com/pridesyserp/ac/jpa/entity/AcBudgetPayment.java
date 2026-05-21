package com.pridesyserp.ac.jpa.entity;

import com.pridesyserp.core.model.Model;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "AC_BUDGET_PAYMENT")
public class AcBudgetPayment extends Model {

	@Id
	@Column(updatable = false)
    public Long BUDGET_PAYMENT_NO;

    @Column
    public String BUDGET_PAYMENT_ID;

    @Column
    public Date BUDGET_FROM;

    @Column
    public Date BUDGET_TO;

    @Column
    public Long REQ_BY;

    @Column
    public Long BUDGET_TYPE_NO;

    @Column
    public Long STATUS_NO;

    @Column
    public Long NEXT_STATUS_NO;

    @Column
    public Long APPROVE_FLAG;

    @Column
    public Long APPSET_NO;

    @Column
    public String APPROVE_STAT;

    @Column
    public Long APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

	@Transient
	public List<AcBudgetPaymentDtl> BUDGET_PAYMENTDTL;
}
