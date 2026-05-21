package com.pridesyserp.kn.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name ="KN_ARTWORKSUBTYPE") 
public class KnArtworksubtype extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ARTWORKSUBTYPE_NO;

	@Column
	public String ARTWORKSUBTYPE_ID;

	@Column
	public String ARTWORK_SUBTYPE_NAME;

	@Column
	public Long ARTWORKTYPE_NO;

	@Column
	public Long DEF_SUPPLIER_NO;

	//#IMPORT_SECTION#
} 
