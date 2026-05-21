package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_NOC_FAMILY")
public class HrNocFamily extends Model {

    @Id
    @Column(updatable = false)
    public Long NOC_FAMILY_NO;

    @Column
    public Long SL_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Long NOC_NO;

    @Column
    public String FNAME;

    @Column
    public String RELATION;

    @Column
    public Date DOB;

    @Column
    public Long RELATION_TYPE;

    @Column
    public String NID;

}
