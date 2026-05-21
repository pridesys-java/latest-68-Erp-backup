package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_PEN_PAYROLL_CATEGORY")
public class HrPenPayrollCategory extends Model {

    @Id
    @Column(updatable = false)
    public Long PEN_PAYROLL_CATEGORY_NO;

    @Column
    public String CATEGORY_ID;

    @Column
    public String CATEGORY_NAME;

    @Column
    public Date EFFECTIVE_DATE;

    @Column
    public Long PROCESS_WITH_SAL;

    @Transient
    public List<HrPenPayrollCategoryEle> HrPenPayrollCategoryEle;

    //#IMPORT_SECTION#
}
