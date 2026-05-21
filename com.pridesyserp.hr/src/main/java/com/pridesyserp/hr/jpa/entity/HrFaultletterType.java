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
@Table(name = "HR_FAULTLETTER_TYPE")
public class HrFaultletterType extends Model {

    @Id
    @Column(updatable = false)
    public Long LETTER_TYPE_NO;

    @Column
    public String LETTER_DESC;

    @Column
    public String REMARKS;

    @Column
    public String LETTER_TYPE_STATUS;

}
