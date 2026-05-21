package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_PURGROUPDTL")
public class InPurgroupDtl extends Model {

    @Id
    @Column(updatable = false)
    public Long PURGROUPDTL_NO;
    @Column
    public Long PURGROUP_NO;
    @Column
    public Long PREQDTL_NO;
    @Column
    public Long PURGROUPDTL_QTY;

}
