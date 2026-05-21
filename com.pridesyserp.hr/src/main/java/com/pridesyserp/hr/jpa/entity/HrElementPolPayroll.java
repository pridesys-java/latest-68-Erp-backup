package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Asif Ahmed on April 12, 2022
 */
@Entity
@Table(name = "HR_PAYROLL_ELE_POL")
public class HrElementPolPayroll extends Model {

    @Id
    @Column(updatable = false)
    public Long PAYROLL_ELE_POL_NO;

    @TableId
    @Column(updatable = false)
    public String PAYROLL_ELE_POL_ID;

    @Column
    public Long ELEMENT_POL_DTL_NO;

    @Column
    public String CALC_ON;

    @Column
    public Long RANGE_FROM_1;

    @Column
    public Long RANGE_TO_1;

    @Column
    public Long FIXED_AMT;

    @Column
    public Long PCT;

    @Column
    public String PCTON;

    @Column
    public Long MAX_AMT;

    @Column
    public Long MIN_AMT;

}
