package com.pridesyserp.hr.jpa.entity;




import com.pridesyserp.core.model.Model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;

@Entity
@Table(name = "HR_FS_BILL_PAYMENT")
public class HrFsBillPayment extends Model {

    @Id
    @Column(updatable = false)
    public Long FS_BILL_PAYMENT_NO;

    @Column
    public Long FSTRAN_NO;

    @Column
    public Date PAID_DATE;

    @Column
    public Long PAID_CASH_AMT;

    @Column
    public Long PAID_CHECK_AMT;

    @Column
    public String REMARKS;
}

