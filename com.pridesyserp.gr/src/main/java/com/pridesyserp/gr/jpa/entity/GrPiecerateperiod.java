package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_PIECERATEPERIOD")
public class GrPiecerateperiod extends Model {

    @Id
    @Column(updatable = false)
    public Long PIECERATEPERIOD_NO;

    @Column
    public String PERIOD_ID;

    @Column
    public Date ST_DATE;

    @Column
    public Date END_DATE;

    @Column
    public String DESCR;

    //#IMPORT_SECTION#
}
