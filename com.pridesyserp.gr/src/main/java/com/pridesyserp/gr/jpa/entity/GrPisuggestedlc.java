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
@Table(name = "GR_PISUGGESTEDLC")
public class GrPisuggestedlc extends Model {

    @Id
    @Column(updatable = false)
    public Long PISUGGESTEDLC_NO;

    @Column
    public Long PI_NO;

    @Column
    public Long CONTRACT_NO;

    //#IMPORT_SECTION#
}
