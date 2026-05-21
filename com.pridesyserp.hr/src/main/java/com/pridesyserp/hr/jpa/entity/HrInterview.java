package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "HR_INTERVIEW")
public class HrInterview extends Model {

    @Id
    @Column(updatable = false)
    public Long INTERVIEW_NO;

    @Column
    public Date INTERVIEW_DATE;

    @Column
    public Long DURATION_MIN;

    @Column
    public Double TOT_MARK;

    @Column
    public Double PASS_MARK;

    @Column
    public Long INTERVIEW_TYPE_NO;

    @Column
    public String INTERVIEW_TITLE;

    @Column
    public String DESCRIPTION;

    @Column
    public Long NOTICEJOBLOC_NO;

    @Column
    public Long SL_NO;

    @Column
    public Long JOBNOTICEDTL_NO;

    @Column
    public String TERMS_CONDITIONS;

    @Column
    public Long SIGNATORY_PERSON;

    @Column
    public String HEADER;

    @Column
    public String BODY;

    @Column
    public String FOOTER;

    @Transient
    public String TYPE_NAME;

}
