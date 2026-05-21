package com.pridesyserp.gr.jpa.entity;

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
@Table(name ="GR_ORDERBUDGETTRANSFER") 
public class GrOrderbudgettransfer extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ORDERBUDGETTRANSFER_NO;

	@Column
	public String ORDERBUDGETTRANSFER_ID;

	@Column
	public Date TRANSFER_DATE;

	@Column
	public Long CHECK_BY;

	@Column
	public Date CHECK_DATE;

	@Column
	public Long APPROVE_BY;

	@Column
	public Date APPROVE_DATE;

	@Column
	public Long AUDIT_BY;

	@Column
	public Date AUDIT_DATE;

	@Column
	public Long BUDGET_FROM;

	@Column
	public Long BUDGET_TO;

	    @Transient
    public List<GrOrderbudgettransfertrn> GR_ORDERBUDGETTRANSFERTRN;

    @Transient
    public List<GrOrderbudgettransferdtl> GR_ORDERBUDGETTRANSFERDTL;

    //#IMPORT_SECTION#

} 
