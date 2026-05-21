package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.sql.Date;
import java.util.List;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_LEAVE_ADV_PRIORITY")
public class HrLeaveAdvPriority extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long LEAVE_ADV_NO;

    @Column
    public String POLICY_NAME;

    @Column
    public Date EFFECTIVE_DATE;

    @Transient
    public List<HrLeaveAdvPrioritydtl> DTL_LIST;

    
}
