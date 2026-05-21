package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LEAVE_ADV_PRIORITYDTL")
public class HrLeaveAdvPrioritydtl extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long LEAVE_ADV_DTL_NO;

    @Column
    public Long LEAVE_ADV_NO;

    @Column
    public Long LEAVE_NO;

    @Column
    public String REMARKS;

    @Column
    public Long BY_SERIAL;


    @Transient
    public String LEAVE_NAME;

}
