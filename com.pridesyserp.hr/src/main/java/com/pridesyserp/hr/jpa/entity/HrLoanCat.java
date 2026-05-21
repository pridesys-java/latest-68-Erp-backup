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
@Table(name = "HR_LOAN_CAT")
public class HrLoanCat extends Model {

    @Id
    @Column(updatable = false)
    public Long LOAN_CAT_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long CAT_FLAG;

    @Column
    public String ALIAS;

    @Transient
    public List<HrLoanCatdtl> HR_LOAN_CATDTL;

    //#IMPORT_SECTION#
}
