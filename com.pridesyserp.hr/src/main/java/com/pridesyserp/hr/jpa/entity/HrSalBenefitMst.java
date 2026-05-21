package com.pridesyserp.hr.jpa.entity;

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
 * @author Asif Ahmed on April 10, 2022
 */
@Entity
@Table(name = "HR_SAL_BENEFIT_MST")
public class HrSalBenefitMst extends Model {

    @Id
    @Column(updatable = false)
    public Long SAL_BENEFIT_MST_NO;

    @Column
    public String SAL_BENEFIT_MST_ID;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Date EFFECTIVE_DATE;

    @Column
    public Long PROCESS_WITH_SALARY;

    @Column
    public Long SL_NO;

    @Transient
    public List<HrSalBenefitDtl> DTL_LIST;
   
//    @Column
//    public String TIN_NO;

}
