package com.pridesyserp.sa.jpa.entity;

import com.pridesyserp.core.model.Model;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "AP_CONFIG")
public class SaApConfig extends Model {
    SaApConfig(){
        
    }
    
    @Id
    @Column(updatable = false, name = "CONFIG_NO")
    public Long AP_CONFIG_NO;

    @Column(name = "LOCAL_IP")
    public String AP_LOCAL_IP;

    @Column(name = "LOCAL_PORT")
    public String AP_LOCAL_PORT;

    @Column(name = "LOCALREALIP_FLAG")
    public String AP_LOCALREALIP_FLAG;

    @Column(name = "PATH")
    public String AP_PATH;

    @Column(name = "PROTOCOL")
    public String AP_PROTOCOL;

    @Column(name = "REAL_IP")
    public String AP_REAL_IP;

    @Column(name = "REAL_PORT")
    public String AP_REAL_PORT;

    public SaApConfig(Long AP_CONFIG_NO, String AP_LOCAL_IP, String AP_LOCAL_PORT, String AP_LOCALREALIP_FLAG, String AP_PATH, String AP_PROTOCOL,
             String AP_REAL_IP, String AP_REAL_PORT) {
        this.AP_CONFIG_NO = AP_CONFIG_NO;

        this.AP_LOCAL_IP = AP_LOCAL_IP;

        this.AP_LOCAL_PORT = AP_LOCAL_PORT;

        this.AP_LOCALREALIP_FLAG = AP_LOCALREALIP_FLAG;

        this.AP_PATH = AP_PATH;

        this.AP_PROTOCOL = AP_PROTOCOL;

        this.AP_REAL_IP = AP_REAL_IP;

        this.AP_REAL_PORT = AP_REAL_PORT;
    }

}
