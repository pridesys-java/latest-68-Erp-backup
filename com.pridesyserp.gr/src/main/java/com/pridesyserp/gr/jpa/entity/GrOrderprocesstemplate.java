package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_ORDERPROCESSTEMPLATE")
public class GrOrderprocesstemplate extends Model {

    @Id
    @Column(updatable = false)
    public Long ORDERPROCESSTEMPLATE_NO;

    @Column
    public String ORDERPROCESSTEMPLATE_ID;

    @Column
    public String TEMPLATE_NAME;

    @Transient
    public List<GrOrderprocesstemplatedtl> GR_ORDERPROCESSTEMPLATEDTL;

    //#IMPORT_SECTION#
}
