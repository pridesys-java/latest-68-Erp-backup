
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
/**
 *
 * @author rajuan
 */


@Entity
@Table(name = "HR_JOBNOTICEDTL")
public class HrJobNoticeDtl extends Model {
    @Id
    @Column(updatable = false)
    public Long JOBNOTICEDTL_NO;

    @Column
    public Long JOBNOTICE_NO;

    @Column
    public Long REQDTL_NO;

    @Column
    public Long NO_OF_POST;

    @Column
    public String EDUCATION_DESC;

    @Column
    public String EXPERIENCE_DESC;

    @Column
    public Long MIN_AGE;

    @Column
    public Long MAX_AGE;

    @Column
    public Long QUOTA_FLAG;

    @Column
    public String SALARY_RANGE;

    @Column
    public Double APP_PAY_AMT;

    @Transient
    public List<HrJobnoticedtlquotainfo> QUOTA_INFO_LIST;

    @Transient
    public List<HrJobnoticedtledu> EDU_INFO_LIST;
}