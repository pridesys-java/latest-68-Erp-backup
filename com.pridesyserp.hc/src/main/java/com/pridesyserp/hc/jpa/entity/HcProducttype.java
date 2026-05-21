package com.pridesyserp.hc.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HC_PRODUCT_TYPE")
public class HcProducttype extends Model {

	@Id
	@Column(updatable = false)
    public Long PRODUCT_TYPE_NO;

    @Column
    public String PRODUCT_TYPE_NAME;

    @Column
    public Long ACTIVE_FLAG;

    @Column
    public Double ORDER_SL;



}
