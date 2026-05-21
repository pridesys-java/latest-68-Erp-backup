package com.pridesyserp.hr.jpa.entity;

/**
 *
 * @author rajuan
 */
import com.pridesyserp.core.model.Model;
import java.sql.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "HR_DISCIPLINARY_CASE")
public class HrDisciplinaryCase extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long DISCIPLINARY_CASE_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String REF_NO;

    @Column
    public Date REF_DATE;

    @Column
    public String CASE_NO;

    @Column
    public String ALLEGATION;
    
    @Transient
    public List<HrDisciplinaryResult> DTL_LIST; 
    
}
