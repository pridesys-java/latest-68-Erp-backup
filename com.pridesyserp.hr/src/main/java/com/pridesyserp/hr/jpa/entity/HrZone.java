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
@Table(name = "HR_ZONE")
public class HrZone extends Model {

    @Id
    @Column(updatable = false)
    public Long ZONE_NO;

   // @TableId
    @Column
    public String ZONE_ID;

    @Column
    public String ZONE_NAME;

    @Column
    public Long DEFAULT_PRODUCT_TYPE;

    @Column
    public Long DEFAULT_OPERATION_NO;

    @Transient
    public String PRODUCT_TYPE;

    @Transient
    public String PROCESS;

    @Transient
    public Long ACTIVE_STAT;

}
