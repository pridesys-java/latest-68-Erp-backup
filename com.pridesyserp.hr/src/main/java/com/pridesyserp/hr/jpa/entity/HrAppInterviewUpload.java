
package com.pridesyserp.hr.jpa.entity;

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
@Table(name="HR_APPINTERVIEW_UPLOAD")
public class HrAppInterviewUpload extends Model{
    
    @Id
    @Column(updatable=false)
    public Long APPINTERVIEW_UPLOAD_NO;
    
    @Column
    public Long INTERVIEW_UPLOAD_NO;
    
    @Column
    public String APP_NAME_ID;
    
    @Column
    public Long INTERVIEW_NO;
    
    @Column
    public String ROLL_NO;
    
    @Column
    public Double TOT_MARK;
    
    @Column
    public Double PASS_MARK;
    
    @Column
    public Double GET_MARK;
    
    @Column
    public Long WAITING_LIST_SL_NO;

}
