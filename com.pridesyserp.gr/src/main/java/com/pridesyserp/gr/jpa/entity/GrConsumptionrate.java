package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "GR_CONSUMPTIONRATE")
public class GrConsumptionrate extends Model {

    @Id
    @Column(updatable = false)
    public Long CONSUMPTIONRATE_NO;

    @Column
    public Long KNIT_COSTHEAD_NO;

    @Column
    public Long USEDPLACE_NO;

    @Column
    public Double KNITTING_RATE;

    @Column
    public Date EFFECTIVE_DATE;

    @Column
    public Long AMENDMENT_NO;

    @Column
    public Date AMENDMENT_DATE;

    @Column
    public Long AMENDMENT_BY;

    @Column
    public String KNIT_RATE_UOM_TYPE;

    //#IMPORT_SECTION#
}
