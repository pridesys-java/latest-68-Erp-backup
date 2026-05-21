
package com.pridesyserp.in.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author rajuan
 */
@Entity
@Table(name = "IN_ITEM_ATTRIBUTE")
public class InItemAttribute extends Model {

	@Id
	@Column(updatable = false)
	public Long ITEM_ATTRIBUTE_NO;

	@Column
	public String ATTR_NAME;

	@Column
	public String ATTR_VALUE;

	@Column
	public Long ATTR_DT;

	@Column
	public Long ATTRIBUTE_NO;

	@Column
	public Long ITEM_NO;

	@Column
	public Long VALUE_NO;

	@Column
	public String AT1;

	@Column
	public String AT2;

	@Column
	public String AT3;

	@Column
	public String AT4;

	@Column
	public String AT5;

	@Column
	public String AT6;

	@Column
	public String AT7;

	@Column
	public String AT8;

	@Column
	public String AT9;

	@Column
	public String AT10;

	@Column
	public Long AT_DT1;

	@Column
	public Long AT_DT2;

	@Column
	public Long AT_DT3;

	@Column
	public Long AT_DT4;

	@Column
	public Long AT_DT5;

	@Column
	public Long AT_DT6;

	@Column
	public Long AT_DT7;

	@Column
	public Long AT_DT8;

	@Column
	public Long AT_DT9;

	@Column
	public Long AT_DT10;

}
