package com.pridesyserp.mk.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "MK_CONTACT_PERSON")
public class MkContactPerson extends Model {

	@Id
	@Column(updatable = false)
    public Long CONTACT_PERSON_NO;
        
    @Column
    public String PERSON_NAME;
       
    @Column
    public Long CADER_STATUS;
        
    @Column
    public String BCS_BATCH;
       
    @Column
    public String BCS_SPECIALITY;
       
    @Column
    public String CLASS;
       
    @Column
    public String DESIGNATION;
       
    @Column
    public String DEPARTMENT;
       
    @Column
    public Long BUSINESS_TYPE;
        
    @Column
    public String PHONE_PERSONAL;
       
    @Column
    public String PHONE_OFFICIAL;
       
    @Column
    public String MOBILE_PERSONAL;
       
    @Column
    public String MOBILE_OFFICIAL;
       

}
