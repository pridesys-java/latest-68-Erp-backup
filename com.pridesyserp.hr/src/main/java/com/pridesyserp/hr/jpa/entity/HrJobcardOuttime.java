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
@Table(name = "HR_JOBCARD_OUTTIME")
public class HrJobcardOuttime extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long JOBCARD_OUTTIME_NO;

    @Column
    public Long SUBMENU_NO;

    @Column
    public String SUBMENU_ID;

    @Column
    public String OUTTIME;

    @Column
    public String REMARKS;

    @Transient
    public String SUBMENU_NAME_USER;
    @Transient
    public String DESCR;

}
