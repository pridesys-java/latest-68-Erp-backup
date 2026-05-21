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
@Table(name = "GR_BUYERCUTTOFF")
public class GrBuyercuttoff extends Model {

    @Id
    @Column
    public Long BUYERCUTTOFF_NO;

    @Column
    public String BUYERCUTTOFF_ID;

    @Column
    public String CUTTOFF_DAY;

    @Column
    public Long CUTTOFF_HR;

    //#IMPORT_SECTION#
}
