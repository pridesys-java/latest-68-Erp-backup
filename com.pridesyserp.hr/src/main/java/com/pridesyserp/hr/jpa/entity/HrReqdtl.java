package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.DynamicUpdate;

@Entity
@DynamicUpdate(value = true)
@Table(name = "HR_REQDTL")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class HrReqdtl extends Model {

    @Id
    @Column(updatable = false)
    public Long REQDETL_NO;

    @Column
    public Long REQ_NO;

    @Column
    public Long EMP_TYPE;

    @Column
    public Long JOBTITLE_NO;

    @Column
    public Long GRADE_NO;

    @Column
    public Long NO_OF_PERSON;

    @Column
    public String JOB_ID;

    @Column
    public String DESCR;

    @Column
    public Long OPERATION_NO;

    @Column
    public Long REQ_APP_MANPOWER;

    @Column
    public Long ALLOCATE_MANPOWER;

    @Column
    public Long CURR_MANPOWER;

    @Column
    public Long PRODUCT_TYPE_NO;

    @Column
    public Long LINE_NO;

    @Column
    public String SALARY_RANGE;

    @Column
    public Long MAX_AGE;

    @Column
    public Long MIN_AGE;

    @Transient
    public String JOB_GRADE;

    @Transient
    public String EMP_TYPE_NAME;

    @Transient
    public String JOBTITLE;

    @Transient
    public String LINE_NAME;

    @Transient
    public String OPERATION_NAME;

    @Transient
    public String PRODUCT_TYPE;

}
