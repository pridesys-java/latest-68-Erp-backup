package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_JOBNOTICEDTLQUOTAINFO")
public class HrJobnoticedtlquotainfo extends Model {

    @Id
    @Column(updatable = false)
    public Long JOBNOTICEDTLQUOTAINFO_NO;

    @Column
    public Long QUOTAINFO_NO;

    @Column
    public Long LOOKUPDTL_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long QUOTA_QTY;

    @Column
    public String REMARKS;

    @Column
    public Long JOBNOTICEDTL_NO;

    @Column
    public String GENDER;

    @Transient
    public String DTL_NAME;

    @Transient
    public String GENDER_NAME;
}
