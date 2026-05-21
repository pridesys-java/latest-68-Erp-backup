
package com.pridesyserp.kn.jpa.entity;


import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Md. Muhaiminul Islam
 */
@Entity
@Table(name ="GR_ACC_COLORSIZE_CODE") 
public class GrAccColorsizeCode extends Model{
    
    	@Id
	@Column(updatable = false)
	public Long ACC_COLORSIZE_CODE_NO;

	@Column
	public Long ORDERACC_NO;

	@Column
	public Long ORDERCOLOR_NO;

	@Column
	public String GMT_SIZE;

	@Column
	public String CODE_SPEC;
	
    //#IMPORT_SECTION#

} 

