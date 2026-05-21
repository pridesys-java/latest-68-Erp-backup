
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "HR_DISCIPLINARY_RESULT")
public class HrDisciplinaryResult extends Model{

    @Id
    @NotNull
    @Column(updatable = false)
    public Long DISCIPLINARY_RESULT_NO;

    @Column
    public Long DISCIPLINARY_CASE_NO;

    @Column
    public String RESULT_REF_NO;

    @Column
    public Date RESULT_REF_DATE;

    @Column
    public String RESULT;
}
