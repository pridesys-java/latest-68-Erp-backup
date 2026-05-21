package com.pridesyserp.hr.dao.orcl;

import com.pridesyserp.core.exception.AppEx;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import com.pridesyserp.hr.dao.ImageCropDao;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.sql.Blob;
import java.sql.PreparedStatement;
import java.util.Iterator;
import org.springframework.stereotype.Repository;

/**
 *
 * @author masum
 */
@Repository
public class ImageCropDaoOrcl implements ImageCropDao {

    private static final Logger logger = LoggerFactory.getLogger(ImageCropDaoOrcl.class);
    @Autowired
    private NamedParameterJdbcTemplate db;

    @Override
    public String imageExport() {
        Long startTime = Calendar.getInstance().getTimeInMillis();
        StringBuilder sql = new StringBuilder();

        try {
            sql.append(" select EMP_NO,EMP_PHOTO  from BMS_DS.HR_EMP_IMAGE");
            Map<String, Object> params = new HashMap<>();
            Iterator<Map<String, Object>> dataList = db.queryForList(sql.toString(), params).iterator();
            while (dataList.hasNext()) {
                Long empNo = Long.valueOf((dataList.next().get("EMP_NO")).toString());
                Blob b = (Blob) dataList.next().get("EMP_PHOTO");
                if (b != null) {
                    try {
                        byte barr[] = b.getBytes(1, (int) b.length());//1 means first image  
                        FileOutputStream fout = new FileOutputStream("d:\\img\\" + empNo + ".jpg");
                        fout.write(barr);
                        fout.close();
//                     compress(empNo);
                    } catch (Exception e) {
                    }
                }
                // decodeImage(barr, empNo);
            }
            return "Ok";
        } catch (Exception ex) {
            logger.debug("EXCEPTION " + ex.getMessage());
            return "";
        } finally {
            logger.debug("REQUEST TERMINATING AT : " + "TOTAL TIME REQUIRD :" + (Calendar.getInstance().getTimeInMillis() - startTime) + " ms");
        }
    }

    @Override
    public Long imageImport() {
        long count = 0;
        File folder = new File("D:\\img\\img");
        for (final File fileEntry : folder.listFiles()) {
            if (!fileEntry.isDirectory()) {
                String empNo = fileEntry.getName().replace(".jpg", "");
                try (FileInputStream fileInputStream = new FileInputStream(fileEntry)) {
                    String sql = " UPDATE  HR_EMP_IMAGE   set EMP_PHOTO=:img  where EMP_NO =" + empNo;
                    Map<String, Object> params = new HashMap<>();
                    params.put("img", fileInputStream);
                    count = count + db.update(sql, params);
                } catch (Exception e) {
                    logger.debug("EXCEPTION " + e.getMessage());
                    throw AppEx.get(AppEx.SQL_EXCEPTION, "Exception: " + e.getMessage());
                }
                
            }
        }
        return count;

    }

}
