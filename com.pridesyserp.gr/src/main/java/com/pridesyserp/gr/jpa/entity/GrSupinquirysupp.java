package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import java.util.Date; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_SUPINQUIRYSUPP") 
public class GrSupinquirysupp extends Model{ 

	@Id
	@Column(updatable = false)
	public Long SUPINQUIRYSUPP_NO;

	@Column
	public Long SUPINQUIRY_NO;

	@Column
	public Long SUPPLIER_NO;

	@Column
	public Date AGREED_DEL_DATE;

	@Column
	public String COMMENTS;

	@Column
	public Date ETA_PORT;

	@Column
	public Long SUBMIT_FLAG;

	@Column
	public Date SUBMIT_DATE;

	@Column
	public Long LOAD_PORT_NO;

	@Column
	public Long DEST_PORT_NO;

	@Column
	public Date INHOUSE_DATE;

	//#IMPORT_SECTION#
} 
