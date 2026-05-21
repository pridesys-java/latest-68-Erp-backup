package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.service.AuthService;
import java.sql.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.validation.constraints.*;
import org.springframework.beans.factory.annotation.Autowired;

@Entity
@Table(name = "HR_ATTNBONUSADJ")
public class HrAttnbonusadj extends Model {

    @Id
    @NotNull
    @Column(updatable = false)
    public Long HR_ATTNBONUSADJ_NO;

    @Column
    public Long SALARY_NO;

    @Column
    public Long EMP_NO;

    @Column
    public Double ADJ_AMOUNT;

    @Column
    public Date ADJ_DATE;

    @Column
    public Long APPROVE_BY;

    @Column
    public Date APPROVE_DATE;

    @Column
    public Long ELEMENT_NO;

    @Column
    public Long ADJSALARY_NO;

    @Transient
    public Date SALEND_DATE;
    @Transient
    public Date SALSTART_DATE;

    @Transient
    public String APPROVE_BY_NAME;
    @Transient
    public String BU_NAME;
    @Transient
    public String EMP_ID;
    @Transient
    public String EMP_NAME;
    @Transient
    public String JOBTITLE;

}
