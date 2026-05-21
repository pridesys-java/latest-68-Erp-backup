package com.pridesyserp.sa.jpa.entity;

import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name ="SA_USER_LOGINPRIV") 
public class SaUserLoginpriv extends Model {
	
	@Id
    @Column
    public Long USER_LOGINPRIV_NO;
        
    @Column
    public String USER_LOGINPRIV_ID;
       
    @Column
    public Long USER_NO;
        
    @Column
    public Long ORG_ADDRESS_NO;
        
    @Column
    public Date EFFECTIVE_DATE;
        
    @Column
    public Long ACTIVE_FLAG;

}
