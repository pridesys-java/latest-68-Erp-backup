package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Java
 */
@Entity
@Table(name = "IN_PURAPP_TEMPLATE")
public class InPurAppTemplate extends Model {

    @Id
    @Column(updatable = false)
    public Long APPSET_TEMPLATE_NO;

    @Column
    public String APPSET_TEMPLATE_ID;

    @Column
    public String TEMPLATE_NAME;

    @Column
    public Long APP_PROCESSTYPE_NO;

    @Column
    public Long BU_NO;

    @Column
    public Long SOURCE_NO;

    @Transient
    public List<InPurAppTemplateDtl> DTL_LIST;

}
