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
@Table(name = "HR_EDULEVEL")
public class HrEdulevel extends Model {

    @Id
    @Column(updatable = false)
    public Long EDULEVEL_NO;

    @Column
    public String EDULEVEL_NAME;

    @Column
    public Long LOOKUPDTL_NO;

    @Column
    public Long SL_NO;


    //#IMPORT_SECTION#

}
