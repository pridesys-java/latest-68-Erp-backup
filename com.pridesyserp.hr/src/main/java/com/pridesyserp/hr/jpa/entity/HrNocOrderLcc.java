package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_NOC_ORDER_LCC")
public class HrNocOrderLcc extends Model {

    @Id
    @Column(updatable = false)
    public Long CC_NO;

    @Column
    public Long NOC_ORDER_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long BU_NO;

    @Column
    public Long EMP_NO;

}
