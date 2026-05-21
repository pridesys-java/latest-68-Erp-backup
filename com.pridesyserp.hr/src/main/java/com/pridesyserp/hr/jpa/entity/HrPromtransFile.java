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
@Table(name = "HR_PROMTRANS_FILE")
public class HrPromtransFile extends Model {

    @Id
    @Column(updatable = false)
    public Long PROMTRANS_FILE_NO;

    @Column
    public String PROMTRANS_FILE_ID;

    @Column
    public String PROMTRANSREQ_TYPE;

    @Column
    public Date PROMTRANS_FILE_DATE;

    @Column
    public Long INITIATED_BY;

    @Column
    public Long STATUS_NO;

    @Column
    public String STATUS_NAME;

    @Column
    public String FILE_STAT;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;

    @Column
    public String HEADER;

    @Column
    public String BODY;

    @Column
    public String FOOTER;

    @Transient
    public List<HrPromtransreq> HR_PROMTRANSREQ;

    //#IMPORT_SECTION#
}
