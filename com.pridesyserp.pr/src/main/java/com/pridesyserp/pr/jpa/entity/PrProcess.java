package com.pridesyserp.pr.jpa.entity;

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
@Table(name = "PR_PROCESS")
public class PrProcess extends Model {

    @Id
    @Column(updatable = false)
    public Long PROCESS_NO;

    @Column
    public String PROCESS_NAME;

    @Column
    public Long BU_NO;

    @Column
    public Long BOM_ONLY_FLAG;

    @Column
    public Long ROUTE_PURPOSE_ONLY;

    @Column
    public Long RATE;

    @Column
    public Long EXCHANGE_RATE;

    @Column
    public Long CUR_NO;

    @Column
    public Long GROUP_PROCESS_NO;

    @Column
    public Long PROCESS_TYPE;

    @Column
    public Long ORDER_NO;

    @Column
    public String FINISH_PROD_ONLY;

    @Column
    public Long USED_PLACE;

    @Transient
    public List<PrWiseMachine> PR_WISE_MACHINE;
}
