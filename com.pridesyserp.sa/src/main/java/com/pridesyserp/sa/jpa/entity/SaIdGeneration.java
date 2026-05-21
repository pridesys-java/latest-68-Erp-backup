/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "SA_CONFIGID")
public class SaIdGeneration extends Model {

	@Id
	@Column(updatable = false)
	public Long CONFIG_NO;

	@Column
	public String PREFIX_CHAR_KEYWORD;

	@Column
	public Long AFTER_PREFIX_CHAR_USE_FLAG;

	@Column
	public Long BEFORE_PREFIX_CHAR_USE_FLAG;

	@Column
	public String AFTER_PREFIX_CHAR_SEPARATOR;

	@Column
	public String BEFORE_PREFIX_CHAR_SEPARATOR;

	@Column
	public Long LOOKUPDTL_NO;

	@Column
	public String PREFIX_CHAR;

	@Column
	public String ID_FORMAT;

	@Column
	public Long FORMAT_LENGTH;

	@Column
	public Long START_WITH;

	@Column
	public String PREFIX_WITH_ZERO;

	@Column
	public String ID_RESTART;

	@Column
	public String ACTIVE_FLAG;

	@Column
	public String COLUMN_NAME;

	@Column
	public Long CONFIGID_NO;

	@Column
	public String TABLE_NAME;

	@Column
	public String FUNCTION_NAME;

	@Column
	public String ID_FORMAT_POST_PREFIX;

}
