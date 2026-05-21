package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_JOBNOTICEDTLEDU")
public class HrJobnoticedtledu extends Model {

    @Id
    @Column(updatable = false)
    public Long JOBNOTICEDTLEDU_NO;

    @Column
    public Long JOBNOTICEDTL_NO;

    @Column
    public Long EDULEVEL_NO;

    @Column
    public Long EDUMAJOR_NO;

    @Column
    public String REMARKS;

    @Transient
    public String EDULEVEL_NAME;

    @Transient
    public String EDUMAJOR_NAME;

}
