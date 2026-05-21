/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.pridesyserp.bm.jpa.entity;

import java.util.List;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author Java
 */
public class BmEmail {

//  Fields for insert email
    public String MAIL_SUBJECT;
    public String MAIL_BODY;
    public Long URGENT;
    public String REFERENCE_NO;

    public Long PARENT_MSG_NO;
    public Long MSG_TYPE;
    public Long DRAFT;

//  Fields for update email
    public String MSG_BOX_STATUS;
    public Long MSGTO_NO;
    public Long MSG_NO;
    public String ctrl_action;
    public Long READ_FLG;
    public String MARK_AS;
    public Long MSGFOLDER_NO;
    public Long DEL_STAT;
    public String READ_ON;
    public String BODY;
    public String SUBJ;
    public Long DRAFT_FLAG;
    public String SEND_FLAG;

    public List<Long> TO_LIST;
    public List<Long> CC_LIST;
    public List<Long> BCC_LIST;
    public List<MultipartFile> ATTACHMENT_LIST;

}
