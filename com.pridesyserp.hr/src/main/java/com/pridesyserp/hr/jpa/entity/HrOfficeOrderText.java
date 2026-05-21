package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import com.pridesyserp.core.anotation.*;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_OFFICE_ORDER_TEXT")
public class HrOfficeOrderText extends Model {

    @Id
    @Column(updatable = false)
    public Long OFFICE_ORDER_TEXT_NO;

    @Column
    public Long APP_PROCESSTYPE_NO;

    @Column
    public Long REF_ORDER_NO;

    @Column
    public String TEXT_BOX;

    @Column
    public String TEXT_BOX_2;
    
    @Column
    public Long CC_LIST_APPROVER; 
    
    @Column
    public Long AMENDMENT_NO;
    
    @Column
    public String MEMO_NO;
    
    @Column
    public Date MEMO_DATE;
    
    

    @Transient
    public List<HrOfficeorderReceiver> HR_OFFICEORDER_RECEIVER;

    //#IMPORT_SECTION#
}
