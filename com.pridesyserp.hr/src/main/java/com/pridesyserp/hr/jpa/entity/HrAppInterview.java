
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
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
@Table(name="HR_APPINTERVIEW")
public class HrAppInterview extends Model{

    @Id
    @Column(updatable = false)
    public Long APPINTERVIEW_NO;

    @Column
    public Long INTERVIEW_NO;

    @Column
    public Long APP_NO;

    @Column
    public Double GET_MARK;

    @Column
    public String COMMENTS;

    @Column
    public Long INTERVIEW_LETTER_NO;

    @Column
    public Long NEXT_LEVEL;

    @Column
    public String ROLL_NO;

    @Column
    public Long EXAMCENTER_ALLOT_NO;

    @Transient
    public String APP_NAME;
    
    @Transient
    public String APP_NAME_ID;
    
    @Transient
    public String PHONE_MOBILE;
    
    @Transient
    public String FATHER_NAME;
    
    @Transient
    public String MOTHER_NAME;
    
    @Column
    public Long PASS_FLAG;
    
    @Column
    public Long FAIL_FLAG;
    
    @Column
    public Long COMMITTEE_APPROVED;
}
