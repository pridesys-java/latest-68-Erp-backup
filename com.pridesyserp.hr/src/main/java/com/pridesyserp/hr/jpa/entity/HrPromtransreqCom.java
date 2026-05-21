package com.pridesyserp.hr.jpa.entity;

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
@Table(name = "HR_PROMTRANSREQ_COM")
public class HrPromtransreqCom extends Model {

    @Id
    @Column(updatable = false)
    public Long PROMTRANSREQ_COM_NO;

    @Column
    public String PROMTRANSREQ_COM_ID;

    @Column
    public Date PROMTRANSREQ_COM_DATE;

    @Column
    public Long STATUS_NO;

    @Column
    public Long NEXT_STATUS_NO;

    @Column
    public String PROMTRANSREQ_STAT;

    @Column
    public String STATUS_NAME;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Column
    public String PROMTRANSREQ_TYPE;

    @Column
    public String HEADER;

    @Column
    public String BODY;

    @Column
    public String FOOTER;

    @Transient
    public List<HrPromtransreqComMember> HR_PROMTRANSREQ_COM_MEMBER;

    //#IMPORT_SECTION#

}
