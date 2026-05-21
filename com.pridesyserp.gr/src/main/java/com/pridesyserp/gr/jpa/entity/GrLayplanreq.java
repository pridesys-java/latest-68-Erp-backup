package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_LOCAL_AGENT")
public class GrLayplanreq extends Model {

    @Id
    @Column(updatable = false)
    public Long LOCAL_AGENT_NO;

    @Column
    public String LOCAL_AGENT_ID;

    @Column
    public String LOCAL_AGENT_NAME;

    @Column
    public String LOCAL_AGENT_ALIAS;

    @Column
    public String ADDRESS;

    @Column
    public String PHONE;

    @Column
    public String FAX;

    @Column
    public String EMAIL;

    @Column
    public String CP;

    @Column
    public String WEB;

    //#IMPORT_SECTION#
}
