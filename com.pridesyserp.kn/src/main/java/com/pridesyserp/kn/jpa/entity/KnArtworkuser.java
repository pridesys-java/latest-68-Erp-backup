package com.pridesyserp.kn.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name ="KN_ARTWORKUSER") 
public class KnArtworkuser extends Model{ 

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
