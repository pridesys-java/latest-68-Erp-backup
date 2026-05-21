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
@Table(name = "HR_ATTNPOLDTLADDI")
public class HrAttnpoldtladdi extends Model {

    @Id
    @Column(updatable = false)
    public Long ATTNPOLDTLADDI;

    @Column
    public Long ATTNPOLDTL_NO;

    @Column
    public Long ATTNPOL_NO;

    @Column
    public String GENDER;

    @Column
    public Long SERVICE_MONTH_FROM;

    @Column
    public Long SERVICE_MONTH_TO;

    @Column
    public Double EARN_AMT;

    @Column
    public Double EARN_PER;

    @Column
    public String PERON;

    @Column
    public Long CASH_RATIO;

    @Column
    public Long CHEQUE_RATIO;

    @Column
    public Double MAX_AMT;

}
