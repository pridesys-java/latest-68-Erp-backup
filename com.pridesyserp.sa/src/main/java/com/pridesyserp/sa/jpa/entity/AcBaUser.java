package com.pridesyserp.sa.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import com.pridesyserp.core.model.Model;

@Entity
@Table(name = "AC_BAUSER")
public class AcBaUser extends Model {
	
	@Id
    @Column(updatable = false)
    public Long BAUSER_NO;
        
    @Column
    public Long BA_NO;
        
    @Column
    public Long EMP_NO;

    @Column
    public Long FUNDTRANSFERVOUCHER_MAIL_FLAG;

}
