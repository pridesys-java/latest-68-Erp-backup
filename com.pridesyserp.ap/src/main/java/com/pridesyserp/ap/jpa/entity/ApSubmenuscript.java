package com.pridesyserp.ap.jpa.entity;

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
@Table(name = "AP_SUBMENUSCRIPT")
public class ApSubmenuscript extends Model {

    @Id
    @Column(updatable = false)
    public Long SUBMENUSCRIPT_NO;

    @Column
    public Long SUBMENU_NO;

    @Column
    public String SCRIPT_PURPOSE;

    @Column
    public String SCRIPT;

    //#IMPORT_SECTION#
}
