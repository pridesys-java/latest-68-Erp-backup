package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.validation.constraints.*;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_EMP_TERMS_CONDITION")
public class HrEmpTermsCondition extends Model {
    
     @Id
    @Column(updatable = false)
    public Long TERMS_CONDATION_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String TERM_NAME;

    @Column
    public String TERM_AND_CONDITION;

    @Column
    public Long TERM_TYPE_FOR;

  

}
