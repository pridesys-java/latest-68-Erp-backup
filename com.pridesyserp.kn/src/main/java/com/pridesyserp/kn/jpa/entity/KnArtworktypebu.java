package com.pridesyserp.kn.jpa.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.pridesyserp.core.model.Model;

@Entity
@Table(name ="KN_ARTWORKTYPEBU") 
public class KnArtworktypebu extends Model{ 

	@Id
	@Column(updatable = false)
	public Long ARTWORKTYPEBU_NO;

	@Column
	public Long ARTWORKTYPE_NO;

	@Column
	public Long BU_NO_FROM;

	@Column
	public Long BU_NO_TO;

	//#IMPORT_SECTION#
} 