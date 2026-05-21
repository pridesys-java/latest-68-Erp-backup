package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_INVOICEADDICOLHEAD")
public class GrInvoiceaddicolhead extends Model {

    @Id
    @Column(updatable = false)
    public Long INVOICEADDICOLHEAD_NO;

    @TableId
    @Column(updatable = false)
    public String INVOICEADDICOLHEAD_ID;

    @Column
    public String COLHEAD_NAME;
    @Transient
    public List<GrInvoicesizedtl> DTL_LIST;
    @Transient
    public String ACC_NAME;

}
