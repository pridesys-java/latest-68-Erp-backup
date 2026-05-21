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
@Table(name = "HR_MANPOWER_ALLOCATION_MST")
public class HrManpowerAllocationMst extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long ALLOCATION_MST_NO;

    @Column
    public Long LINE_NO;

    @Column
    public Long BU_NO;

    @Column
    public String DESCR;

    @Transient
    public List<HrManpowerAllocation> DTL_LIST;
  

}
