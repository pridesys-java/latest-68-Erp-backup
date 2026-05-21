package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_HOURCOUNTDTL")
public class HrHourcountdtl extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long HR_HOURCOUNTDTL_NO;

    @Column
    public Double HOUR_COUNT_FROM;

    @Column
    public Double HOUR_COUNT_TO;

    @Column
    public Double CAL_MIN;

    @Column
    public Long AS_IT_IS_FLAG;
    
      @Transient
    public String HR_HOURCOUNTDTL_ID;
      


}
