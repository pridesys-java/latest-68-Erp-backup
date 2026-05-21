package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Asif Ahmed on April 10, 2022
 */
@Entity
@Table(name = "HR_SAL_BENEFIT_DTL")
public class HrSalBenefitDtl extends Model {

    @Id
    @Column(updatable = false)
    public Long SAL_BENEFIT_DTL_NO;

    @Column
    public String SAL_BENEFIT_DTL_ID;

    @Column
    public Long SAL_BENEFIT_MST_NO;

    @Column
    public String CAL_ON;

    @Column
    public Long FIXED_AMT;

    @Column
    public Long PCT;

    @Column
    public String PCT_ON;

    public Long MIN_AMT;

    @Column
    public Long MAX_AMT;

    @Column
    public Long SL_NO;

    @Column
    public Long PAYROLL_ELEMENT_NO;

//    @Column
//    public String TIN_NO;

}
