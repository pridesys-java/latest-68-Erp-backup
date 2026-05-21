package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_TNA_MAILSETUP")
public class GrTnaMailsetup extends Model {

    @Id
    @Column(updatable = false)
    public Long MAILSETUP_NO;

    @Column
    public Long TARGET_COMPANY_NO;

    @Column
    public Long ACTIVE_STAT;

    @Column
    public Long MAILSETUP_TIMEHOUR;

    @Column
    public Long MAILSETUP_TIMEMINUTE;


    //#IMPORT_SECTION#

}
