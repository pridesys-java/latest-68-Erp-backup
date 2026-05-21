package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_GENGATERETURN")
public class InGengatereturn extends Model {

    @Id
    @Column(updatable = false)
    public Long GENGATERETURN_NO;

    @TableId
    @Column(updatable = false)
    public String GENGATERETURN_ID;

    @Column
    public Long GENGATEPASS_NO;

    @Column
    public Date RETURN_DATE;

    @Column
    public Long RECEIVE_BY;

    @Column
    public String DESCRIPTION;

    @Column
    public String REF_CHALAN_NO;

    @Column
    public Date REF_CHALAN_DATE;

    @Column
    public Long GATEPASS_ID_COUNT;

    @Column
    public Long GATEPASS_RCVRETURN_NO;

    @Transient
    public List<InGengatereturndtl> DTL_LIST;

    @Transient
    public String GENGATEPASS_ID;
    @Transient
    public Date GENGATEPASS_DATE;
    @Transient
    public String BU_NAME;

    @Transient
    public String GATEPASS_RCVRETURN_ID;

    @Transient
    public Long COMPANY_TYPE;

    @Transient
    public String TO_COMPANY_NAME;
    @Transient
    public String TO_COMPANY_ADD;
      @Transient
    public String CONTACT_PERSON;

}
