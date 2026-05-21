package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_SUPPLIER_TERMS")
public class InSupplierTerms extends Model {

    @Id
    @Column
    public Long SUPPLIER_TERMS_NO;

    @Column
    public Long SUPPLIER_NO;

    @Column
    public String SUPPLIER_TERMS_VALUE;

    @Column
    public Long SL_NO;

}
