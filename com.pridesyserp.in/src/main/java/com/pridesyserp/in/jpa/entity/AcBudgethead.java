package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "AC_BUDGETHEAD")
public class AcBudgethead extends Model {

    @Id
    @Column(updatable = false)
    public Long BUDGETHEAD_NO;

    @Column
    public Long ACC_NO;

    @Column
    public String BUDGETHEAD_NAME;

    @Column
    public String DESCR;
}
