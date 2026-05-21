package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_NOMINATEDSUPPLIER")
public class GrNominatedsupplier extends Model {

    @Id
    @Column
    public Long NOMINATEDSUPPLIER_NO;

    @Column
    public Long CUSTOMER_NO;

    @Column
    public Long SUPPLIER_NO;

    //#IMPORT_SECTION#
}
