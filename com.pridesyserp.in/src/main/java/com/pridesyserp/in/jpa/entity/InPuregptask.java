package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "IN_PUREGPTASK")
public class InPuregptask extends Model {

    @Id
    @Column(updatable = false)
    public Long PEGPTASK_NO;

    @Column
    public String PEGPTASK_NAME;

    @Column
    public String DESCR;

}
