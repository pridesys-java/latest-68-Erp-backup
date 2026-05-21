package com.pridesyserp.gr.jpa.entity;

import com.pridesyserp.core.model.Model; 
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name ="GR_ARTWORKTYPEBU") 
public class GrArtworktypebu extends Model{ 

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
