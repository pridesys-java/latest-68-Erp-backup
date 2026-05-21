package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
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
@Table(name = "HR_EXAMCENTER_ALLOT")
public class HrExamCenterAllot extends Model {

    @Id
    @Column(updatable = false)
    public Long EXAMCENTER_ALLOT_NO;

    @Column
    public Long EXAMCENTER_NO;

    @Column
    public Long EDUMAJOR_NO;

    @Column
    public Long INTERVIEW_NO;

    @Column
    public Date EXAM_DATE;

    @Column
    public Long NO_OF_SEAT;

    @Column
    public Long APP_NO_FROM;

    @Column
    public Long APP_NO_TO;

    @Column
    public Date START_TIME;

    @Column
    public Date END_TIME;

    @Transient
    public String EXAMCENTER_NAME;

    @Transient
    public String EDUMAJOR_NAME;

//    @Transient
//    public String ST_TIME;
//
//    @Transient
//    public String ED_TIME;
}
