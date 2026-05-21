package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "HR_SEL_GRD_ORDER")
public class HrSelGrdOrder extends Model {

    @Id
    @Column(updatable = false)
    public Long SEL_GRD_ORDER_NO;

    @TableId
    @Column(updatable = false)
    public String SEL_GRD_ORDER_ID;

    @Column
    public Long SEL_GRD_NO;

    @Column
    public Date SEL_GRD_ORDER_DATE;

    @Column
    public String SEL_GRD_ORDER_FILE_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String SEL_GRD_ORDER_STAT;

    @Column
    public Long APPROVED_BY;

    @Column
    public Date APPROVED_DATE;


    //#IMPORT_SECTION#

}
