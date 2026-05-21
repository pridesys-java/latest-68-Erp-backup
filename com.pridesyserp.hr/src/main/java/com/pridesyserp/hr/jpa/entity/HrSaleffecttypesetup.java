package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_SALEFFECTTYPESETUP")
public class HrSaleffecttypesetup extends Model {

    @Id
    @Column(updatable = false)
    public Long SALEFFECTTYPESETUP_NO;

    @Column
    public String EFFECT_TYPE_NAME;

    @Column
    public String TR_MULTI_FACT_NAME;

    @Column
    public String DR_MULTI_FACT_NAME;

    @Column
    public Long SL_NO;

    @Column
    public Long AUTO_ENTRY;

    @Column
    public String EFFECT_TYPE;

    @Column
    public Long IS_SPLIT;

    @Transient
    public List<HrSalfactorformula> DTL_LIST_TIME_DIVISION_FACTOR;
    @Transient
    public List<HrSalfactorformula> DTL_LIST_TIME_MULTIPLE_FACTOR;

    @Transient
    public List<HrSalfactorformula> DTL_LIST_DAY_DIVISION_FACTOR;
    @Transient
    public List<HrSalfactorformula> DTL_LIST_DAY_MULTIPLE_FACTOR;

}
