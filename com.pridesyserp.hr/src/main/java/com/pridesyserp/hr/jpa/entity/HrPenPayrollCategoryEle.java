package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_PEN_PAYROLL_CATEGORY_ELE")
public class HrPenPayrollCategoryEle extends Model {

    @Id
    @Column(updatable = false)
    public Long PEN_PAYROLL_CATEGORY_ELE_NO;

    @Column
    public Long PEN_PAYROLL_CATEGORY_NO;

    @Column
    public Long PENSION_ELEMENT_NO;

    @Column
    public Long AMT;

    @Column
    public Long PCT;

    @Column
    public String PCTON;

    @Column
    public Long MAX_AMT;

    @Column
    public Long MIN_AMT;

    @Column
    public Long PCT_FOR_SAL;

    @Column
    public Date EFFECTIVE_DATE;
    //#IMPORT_SECTION#
}
