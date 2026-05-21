package com.pridesyserp.bm.service;

import com.pridesyserp.bm.dao.BM1002Dao;
import com.pridesyserp.bm.jpa.entity.BmEmail;
import com.pridesyserp.core.config.AppConfig;
import com.pridesyserp.core.controller.JpaGeneratorController;
import com.pridesyserp.core.dao.SpRepo;
import com.pridesyserp.core.service.CoreFileService;
import com.pridesyserp.core.service.ModelService;
import com.pridesyserp.core.utils.ParserUtils;
import java.io.File;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
//#IMPORT_SECTION#

/**
 *
 * @author Asif Ahmed on 18-Dec-2022
 */
@Service
public class BM1002Service {

    @Autowired
    ModelService modelService;

    @Autowired
    SpRepo spRepo;

    @Autowired
    JpaGeneratorController apiGenerator;

    @Autowired
    BM1002Dao dao;

    @Autowired
    CoreFileService coreFileService;

    @Transactional
    public Long procSaveEmail(BmEmail bmEmail) {

        Long result = dao.procSaveEmail(bmEmail);

//        return ParserUtils.getString(result, "P_OUT_MSG");
        return result;
    }

    @Transactional
    public String procUpdateEmail(BmEmail bmEmail) {

        String result = dao.procUpdateEmail(bmEmail);

//        return ParserUtils.getString(result, "P_OUT_MSG");
        return result;
    }

    @Transactional
    public String getAttachmentUrl(String fileName, HttpServletRequest request) {
        String fileUrl = request.getScheme()
                + "://"
                + request.getServerName() + ":"
                + "8080" + "/USER_FILES/" + fileName;
        return fileUrl;
    }

    @Transactional
    public String deleteAttachment(String fileName) {
        String str = AppConfig.getFILE_DIR() + fileName;
        String resultStr = coreFileService.removeUploadedFile(str);
        dao.removeAttachmentInfo(fileName);
        return resultStr;
    }

    @Transactional
    public String saveEmailAttachment(String FILE_EXT, String FILE_NAME, String FILE_DESC, String MIME_TYPE, Long FILE_SIZE, Long MSG_NO, MultipartFile file) {

        Map result = dao.saveEmailAttachment(FILE_EXT, FILE_NAME, FILE_DESC, MIME_TYPE, FILE_SIZE, MSG_NO, file);

        return ParserUtils.getString(result, "P_OUT_MSG");
    }

    //#API_SECTION#
}
