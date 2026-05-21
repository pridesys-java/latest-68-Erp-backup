package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;
import java.util.Date;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "HR_PENSION_EMP")
public class HrPensionEmp extends Model {

    @Id
    @Column(updatable = false)
    public Long PENSION_EMP_NO;

    @Column
    public Long EMP_NO;

    @Column
    public String OFFICE_ORDER_NO;

    @Column
    public Date OFFICE_ORDER_DATE;

    @Column
    public Date PENSION_DATE;

    @Column
    public Long PENSION_BASIC;
    
    @Transient
    public String EMP_ID;
    
    @Transient
    public String EMP_NAME;
        
    @Transient
    public String JOBTITLE;
            


    @Transient
    public List<HrPensionPaymentOrder> HrPensionPaymentOrder;
    


    //#IMPORT_SECTION#
}
