package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_APPSET_LAST_LAYER")
public class HrAppsetLastLayer extends Model {

    @Id
    @Column(updatable = false)
    public Long APPSET_LAST_LAYER_NO;

    @Column
    public Long APP_PROCESSTYPE_NO;

    @Column
    public Long SUB_TYPE_NO;

    @Column
    public Long LL_JOBTITLE_NO;

    @Column
    public Long LL_EMP_NO;

    @Column
    public Long ACTIVE_STAT;

    @Column
    public Long JOBTITLE_CLASS_NO;

}
