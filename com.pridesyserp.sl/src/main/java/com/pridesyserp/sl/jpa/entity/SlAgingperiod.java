package com.pridesyserp.sl.jpa.entity;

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
@Table(name = "SL_AGINGPERIOD")
public class SlAgingperiod extends Model {

    @Id
    @Column(updatable = false)
    public Long AGINGPERIOD_NO;

    @Column
    public Long CUSTTYPE_NO;

    @Column
    public String AGING_NAME;

    @Column
    public Long DAY_TO;
    @Transient
    public String ITEM_NAME;

}
