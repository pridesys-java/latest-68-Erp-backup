package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_ARTWORKUSER") 
public class GrArtworkuser extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ARTWORKUSER_NO;

	@Column
	public Long ARTWORK_NO;

	@Column
	public String TRN_FLAG;

	@Column
	public Long ARTWORKTYPE_NO;

	@Column
	public Long USER_NO;

	//#IMPORT_SECTION#
} 
