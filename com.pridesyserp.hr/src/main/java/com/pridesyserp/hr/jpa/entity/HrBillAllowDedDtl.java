package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Asif Ahmed on April 21, 2022
 */
@Entity
@Table(name = "HR_BILL_ALLOW_DED_DTL")
public class HrBillAllowDedDtl extends Model {

    @Id
    @Column(updatable = false)
    public Long BILL_ALLOW_DED_DTL_NO;

    @Column
    public Long BILL_ALLOW_DED_MST_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long BASIC;

    @Column
    public Long RATE;

    @Column
    public Long DAY;

    @Column
    public Long HOUR;

    @Column
    public Long AMOUNT;

    @Column
    public Long STAMP_AMT;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long BU_NO;

}
