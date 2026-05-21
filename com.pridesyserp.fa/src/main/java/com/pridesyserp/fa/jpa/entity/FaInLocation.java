package com.pridesyserp.fa.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_LOCATION")
public class FaInLocation extends Model {

    @Id
    @Column(updatable = false)
    public Long LOCLATIONDTL_NO;

    @Column
    public Long TRND_NO;

    @Column
    public Long LOCATION_NO;

    @Column
    public String RACK_NO;

    @Column
    public String SHELF_NO;

    @Column
    public Double LOC_QTY;

    @Column
    public String LOCATION_NAME;

    @Column
    public Long ITEM_NO;

    @Column
    public Long CURR_BU;

    @Column
    public String LOCATION_DESC;

    @Column
    public String TRNTYPE_FLAG;

    @Column
    public Long CHK_QTY;

    @Column
    public Long TO_LOCATION_NO;

    @Column
    public String TO_LOCATION_NAME;

    @Column
    public Long REF_LOCLATIONDTL_NO;

    @Transient
    public Long ORIG_SQL_STATE;

    @Transient
    public Long LOC_NO;

    @Transient
    public Long SOURCE_NO;

    @Transient
    public Double QTY;

    @Transient
    public Date TRN_DATE;

    @Transient
    public Long TRN_NO;

    @Transient
    public Long P_NO;

    @Transient
    public Long FLAG;
}
