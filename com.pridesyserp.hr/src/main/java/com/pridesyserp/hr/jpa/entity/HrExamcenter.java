package com.pridesyserp.hr.jpa.entity;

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
@Table(name = "HR_EXAMCENTER")
public class HrExamcenter extends Model {

    @Id
    @Column(updatable = false)
    public Long EXAMCENTER_NO;

    @Column
    public String EXAMCENTER_ID;

    @Column
    public String EXAMCENTER_NAME;

    @Column
    public Long MAX_SEAT_CAPACITY;

    @Column
    public String ADDRESS;

    @Column
    public String DESCRIPTION;

    @Column
    public Long ACTIVE_FLAG;

    @Column
    public String NLS_EXAMCENTER_NAME;

    @Column
    public String NLS_ADDRESS;

    //#IMPORT_SECTION#
}
