package com.pridesyserp.kn.jpa.entity;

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
@Table(name ="GR_TNAJOBORDER") 
public class GrTnajoborder extends Model{ 

    @Id
    @Column(updatable = false)
    public Long TNAJOBORDER_NO;

    @Column
    public Long TNAJOB_NO;

    @Column
    public Long ORDERDTL_NO;

	//#IMPORT_SECTION#
} 
