package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_PRL_ORDERDTL")
public class HrPrlOrderdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long PRL_ORDERDTL_NO;

    @Column
    public Long PRL_ORDER_NO;

    @Column
    public Long PRL_APP_NO;

}
