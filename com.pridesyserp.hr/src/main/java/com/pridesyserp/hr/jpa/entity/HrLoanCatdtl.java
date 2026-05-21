package com.pridesyserp.hr.jpa.entity;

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
@Table(name = "HR_LOAN_CATDTL")
public class HrLoanCatdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long LOAN_CATDTL_NO;

    @Column
    public String CATEGORY_NAME;

    @Column
    public Long LOAN_CAT_NO;

    @Column
    public Long SL;

//#IMPORT_SECTION#
}
