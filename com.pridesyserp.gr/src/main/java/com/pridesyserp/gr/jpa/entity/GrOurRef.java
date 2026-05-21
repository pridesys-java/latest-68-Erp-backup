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
@Table(name ="GR_OUR_REF") 
public class GrOurRef extends Model{ 

	@Id
	@Column(updatable = false)
	public Long OUR_REF_NO;

	@Column
	public Long BUYER_NO;

	@Column
	public Long BUYERSEASON_NO;

	@Column
	public Long MERCHAN_USER_NO;

	@Column
	public Long YEAR;

	@Column
	public String OUR_REF;

	@Column
	public Long STATUS;

	@Column
	public Date ENT_DATE;

	@Column
	public String TOP_BOTTOM;

	@Column
	public String OUR_REF_TITLE;

	@Column
	public String LAST_COMMENT;

	@Column
	public Long ATTACHMENT_COUNT;

	@Column
	public Long COMMENT_STATUS;

	@Column
	public Long ORDER_NO;

	@Column
	public Long BUYERSTYLE_NO;

	@Column
	public Long GMT_ITEM_NO;

	
    //#IMPORT_SECTION#

} 
