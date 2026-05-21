package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

/**
 *
 * @author Md. Meher Dewan
 */

@Entity
@Table(name = "IN_ITEMELEMENT")
public class InItemelement extends Model {

	@Id
	@Column(updatable = false)
	public Long ITEMELEMENT_NO;

	@Column
	public Long ELEMENT_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long ELEMENT_ORDER;

	@Column
	public String ELEMENT_REQUIRED;

	@Column
	public Long ACTIVE_FLAG;

	@Transient
	public String ELEMENT_NAME;

}
