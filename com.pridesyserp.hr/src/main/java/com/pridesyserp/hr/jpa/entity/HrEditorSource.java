
package com.pridesyserp.hr.jpa.entity;

import com.pridesyserp.core.model.Model;

import java.sql.Clob;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Entity
@Table(name = "HR_EDITOR_SOURCE")
public class HrEditorSource extends Model {

	@Id
	@Column(updatable = false)
    public Long SOURCE_NO;
        
    @Column
    public String SOURCE_ID;
       
    @Column
    public String SOURCE_NAME;
       
    @Column
    public String SOURCE_TYPE;
       
    @Column
    public Clob SQL_TXT;
        
    @Column
    public String SHARE_TYPE;
        
    @Column
    public String SELECTED_USERS;
       


}
