package com.pridesyserp.sl.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "SL_CUSTOMER_CONTACT_PERSON_DTL")
public class SlCustomerContactPersonDtl extends Model {

    @Id
    @Column(updatable = false)
    public Long CUST_CONTACT_PERSON_DTL_NO;

    @Column
    public String CUST_CONTACT_PERSON_NAME;

    @Column
    public Long CUSTOMER_NO;

    @Column
    public String CP_JOBTITLE;

    @Column
    public String CP_PHONE;

    @Column
    public String CP_MAIL;

    @Column
    public Long REF_COMPANY_NO;

    @Column
    public Long DEFAULT_CUSTOMER;
    @Transient
    public String CUSTOMER_NAME;
    @Transient
    public String DEFAULT_CUSTOMER_NAME;

    @Transient
    public String REF_COMPANY_NAME;

}
