package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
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
@Table(name = "IN_PURAPP_TEMPLATEDTL")
public class InPurAppTemplateDtl extends Model {

    @Id
    @Column(updatable = false)
    public Long APPSET_TEMPLATEDTL_NO;

    @Column
    public Long APPSET_TEMPLATE_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long STATUS_NO;

    @Column
    public Long SIGNATURE_SERIAL;

    @Column
    public Long SIGNATURE_HEAD;

    @Column
    public Long COMPANY_NO;

    @Column
    public String TASK_NAME;

    @Column
    public Long MEMBER_TYPE;

    @Column
    public Long MENDATORY_FLAG;
    
}
