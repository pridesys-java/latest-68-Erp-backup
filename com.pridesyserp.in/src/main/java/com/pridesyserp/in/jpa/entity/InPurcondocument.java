package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "IN_PURCONDOCUMENT")
public class InPurcondocument extends Model {

    @Id
    @Column(updatable = false)
    public Long PURCONDOC_NO;

    @Column
    public Long PURCONTRACT_NO;

    @Column
    public Long FILE_NO;

    @Column
    public Long FILE_SIZE;

    @Column
    public String FILE_NAME;

    @Column
    public String FILE_EXT;

    @Column
    public String FILE_DESCRIPTION;

    @Column
    public Long WO_NO;

    @Column
    public Long BILL_NO;

    @Column
    public Long DOCUMENT_NO;

    @Transient
    public String FILE_NAME_TXT;

}
