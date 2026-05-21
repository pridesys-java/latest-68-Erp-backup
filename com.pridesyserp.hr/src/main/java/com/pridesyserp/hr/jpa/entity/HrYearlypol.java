package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_YEARLYPOL")
public class HrYearlypol extends Model {

    @Id
    @Column(updatable = false)
    public Long YEARLYPOL_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long ELEMENT_NO;

    @Column
    public String DESCR;

    @Column
    public Date RULE_DATE;

    @Transient
    public String ELEMENT_NAME;
    @Transient
    public String COMPANY_NAME;

    @Transient
    public String JOBTITLE_NAME;

    @Transient
    public List<HrYearlypoldtl> DTL_LIST;

}
