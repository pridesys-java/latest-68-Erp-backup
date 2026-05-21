package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_STOREUSER")
public class InStoreuser extends Model {

    @Id
    @Column(updatable = false)
    public Long STOREUSER_NO;

    @Column
    public Long LOC_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long BU_NO;

    @Column
    public Long EMP_NO;

    @Transient
    public String EMP_NAME;

    @Transient
    public String BU_NAME;

    @Transient
    public String EMP_NAME_ID;

    @Transient
    public String JOB_TITLE;

}
