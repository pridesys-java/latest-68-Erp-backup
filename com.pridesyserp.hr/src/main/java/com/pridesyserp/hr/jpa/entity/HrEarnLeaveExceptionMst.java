package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 * @author Md. Meher Dewan
 * created on 08th July 2025
 */

@Entity
@Table(name = "HR_EARN_LEAVE_EXCEPTION_MST")
public class HrEarnLeaveExceptionMst extends Model {

    @Id
    @Column(updatable = false)
    public Long EARN_LEAVE_EXCEP_MST_NO;
        
    @Column
    public Long TRAN_NO;
        
    @Column
    public String TRAN_ID;
       
    @Column
    public Date TRAN_DATE;
        
    @Column
    public Date EFFECTIVE_DATE;
        
    @Transient
	public List<HrEarnLeaveException> HR_EARN_LEAVE_EXCEPTION;
}
