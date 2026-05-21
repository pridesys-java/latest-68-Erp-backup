package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_EDUINSTITUTE")
public class HrEduinstitute extends Model {

    @Id
    @Column(updatable = false)
    public Long EDUINST_NO;

    @Column
    public String EDUINST_NAME;

}
