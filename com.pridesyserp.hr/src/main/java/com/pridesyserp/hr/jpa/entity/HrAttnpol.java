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
@Table(name = "HR_ATTNPOL")
public class HrAttnpol extends Model {

    @Id
    @Column(updatable = false)
    public Long ATTNPOL_NO;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Date RULE_DATE;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Double PROVISION_MONTH;

    @Transient
    public List<HrAttnpoldtl> ATTN_POL_DTL;
    @Transient
    public String COMPANY_NAME;

    @Transient
    public String ELEMENT_NAME;

}
