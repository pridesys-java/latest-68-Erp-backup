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
@Table(name = "BM_MAILSERVER_EX")
public class BmMailServerEx extends Model{
    
    @Id
    @Column(updatable = false)
    public Long MAILSERVER_NO;

    @Column
    public Long OG_NO;
    
    @Column
    public String INCOMING_PROTOCOL;

    @Column
    public String INCOMING_SERVER;

    @Column
    public Long INCOMING_PORT;

    @Column
    public String OUTGOING_PROTOCOL;

    
    @Column
    public String OUTGOING_SERVER;
    
    @Column
    public Long OUTGOING_PORT;

    @Column
    public Long EX_MAIL_ALLOW;
    
}
