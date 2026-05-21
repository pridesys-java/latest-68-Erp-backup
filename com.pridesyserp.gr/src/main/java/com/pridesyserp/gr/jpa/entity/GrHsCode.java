package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "GR_HS_CODE")
public class GrHsCode extends Model {

    @Id
    @Column(updatable = false)
    public Long HS_CODE_NO;

    @Column
    public String HS_CODE;

    @Column
    public String ITEM_TYPE;

    //#IMPORT_SECTION#
}
