package com.zbkj.common.utils;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;
import com.github.pagehelper.PageInfo;
import com.zbkj.common.constants.DateConstants;
import com.zbkj.common.constants.UploadConstants;
import com.zbkj.common.exception.CrmebException;
import io.swagger.models.auth.In;
import org.apache.commons.io.FilenameUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.List;

/**
 * 导出工具类
 * +----------------------------------------------------------------------
 * | CRMEB [ CRMEB赋能开发者，助力企业发展 ]
 * +----------------------------------------------------------------------
 * | Copyright (c) 2016~2025 https://www.crmeb.com All rights reserved.
 * +----------------------------------------------------------------------
 * | Licensed CRMEB并不是自由软件，未经许可不能去掉CRMEB相关版权
 * +----------------------------------------------------------------------
 * | Author: CRMEB Team <admin@crmeb.com>
 * +----------------------------------------------------------------------
 */
public class ExportUtil {

    /**
     * 导出Excel文件
     *
     * @param fileName 文件名
     * @param title    文件标题
     * @param voList   数据列表
     * @param aliasMap 别名Map（别名需要与数据列表的数据对应）
     * @return 返回给前端的文件名（路径+文件名）
     */
    public static String exportExcel(String fileName, String title, List<?> voList, LinkedHashMap<String, String> aliasMap, String serverPath) {
        if (StrUtil.isBlank(fileName)) {
            throw new CrmebException("文件名不能为空");
        }
        if (StrUtil.isBlank(title)) {
            throw new CrmebException("标题不能为空");
        }
        if (CollUtil.isEmpty(voList)) {
            throw new CrmebException("数据列表不能为空");
        }
        if (CollUtil.isEmpty(aliasMap)) {
            throw new CrmebException("别名map不能为空");
        }
        // 文件名部分
        String modelPath = UploadConstants.UPLOAD_FILE_KEYWORD + "/" + UploadConstants.DOWNLOAD_FILE_KEYWORD + "/" + UploadConstants.UPLOAD_MODEL_PATH_EXCEL;
        String filePath = modelPath + "/" + CrmebDateUtil.nowDate(DateConstants.DATE_FORMAT_DATE).replace("-", "/") + "/";
        String path = FilenameUtils.separatorsToSystem(serverPath + filePath);
        String newFileName = filePath + fileName;

        // 判断是否存在当前目录，不存在则创建
        File file = new File(path);
        if (!file.exists()) {
            file.mkdirs();
        }
        fileName = path.concat(fileName);

        // 通过工具类创建writer
        ExcelWriter writer = ExcelUtil.getWriter(fileName);
//        ExcelWriter writer = ExcelUtil.getWriter("d:/writeMapTest.xlsx");
        CellStyle headCellStyle = writer.getHeadCellStyle();
        Font font = writer.createFont();
        font.setBold(true);
        headCellStyle.setFont(font);
        // 解决操作excel时换行符（\n）只有鼠标双击才会生效
        CellStyle styleSet = writer.getCellStyle();
        styleSet.setWrapText(true);

        //自定义标题别名
        aliasMap.forEach((key, value) -> writer.addHeaderAlias(key, value));
        // 合并单元格后的标题行，使用默认标题样式
        writer.merge(aliasMap.size() - 1, title);
        writer.merge(aliasMap.size() - 1, StrUtil.format("生成时间:{}", DateUtil.now()));
        //设置宽度自适应
        writer.setColumnWidth(-1, 22);
        // 一次性写出内容，使用默认样式，强制输出标题
        writer.write(voList, true);
        // 关闭writer，释放内存
        writer.close();

        return newFileName;
    }

    /**
     * 数据分批提供者接口
     * 用于分批从数据库读取数据，支持Lambda表达式动态传递
     */
    @FunctionalInterface
    public interface DataBatchProvider {
        /**
         * 根据偏移量和限制数量获取数据
         *
         * @param page 页码
         * @param limit  限制数量（获取多少条）
         * @return 数据列表
         */
        PageInfo<?> getBatchData(int page, int limit);
    }

    /**
     * 使用XSSF流式写入导出Excel文件（分批读取数据库，避免内存溢出）
     * 使用SXSSFWorkbook实现流式写入，内存中只保留100行数据
     *
     * @param fileName        文件名
     * @param title           文件标题
     * @param dataProvider    数据分批提供者（用于分批从数据库读取数据，支持Lambda表达式动态传递）
     * @param aliasMap        别名Map（别名需要与数据列表的数据对应）
     * @param serverPath      服务器路径
     * @param batchSize       每批读取的数据量，默认100
     * @return 返回给前端的文件名（路径+文件名）
     */
    public static String exportExcelXssf(String fileName, String title, DataBatchProvider dataProvider,
                                         LinkedHashMap<String, String> aliasMap, String serverPath, int batchSize,
                                         Integer[] rowWidthArr) {
        if (StrUtil.isBlank(fileName)) {
            throw new CrmebException("文件名不能为空");
        }
        if (StrUtil.isBlank(title)) {
            throw new CrmebException("标题不能为空");
        }
        if (dataProvider == null) {
            throw new CrmebException("数据提供者不能为空");
        }
        if (CollUtil.isEmpty(aliasMap)) {
            throw new CrmebException("别名map不能为空");
        }
        if (batchSize <= 0) {
            batchSize = 100; // 默认100条
        }

        // 文件名部分
        String modelPath = UploadConstants.UPLOAD_FILE_KEYWORD + "/" + UploadConstants.DOWNLOAD_FILE_KEYWORD + "/" + UploadConstants.UPLOAD_MODEL_PATH_EXCEL;
        String filePath = modelPath + "/" + CrmebDateUtil.nowDate(DateConstants.DATE_FORMAT_DATE).replace("-", "/") + "/";
        String path = FilenameUtils.separatorsToSystem(serverPath + filePath);
        String newFileName = filePath + fileName;

        // 判断是否存在当前目录，不存在则创建
        File file = new File(path);
        if (!file.exists()) {
            file.mkdirs();
        }
        String fullFileName = path.concat(fileName);

        SXSSFWorkbook workbook = null;
        FileOutputStream out = null;
        try {
            // 创建SXSSFWorkbook，内存中只保留100行数据
            workbook = new SXSSFWorkbook(100);
            Sheet sheet = workbook.createSheet("Sheet1");

            // 创建标题样式
            CellStyle headCellStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headCellStyle.setFont(font);
            headCellStyle.setAlignment(HorizontalAlignment.CENTER);   // 水平居中
            headCellStyle.setVerticalAlignment(VerticalAlignment.CENTER); // 垂直居中

            // 创建数据样式（支持换行）
            CellStyle dataCellStyle = workbook.createCellStyle();
            dataCellStyle.setWrapText(true);
            dataCellStyle.setVerticalAlignment(VerticalAlignment.CENTER); // 垂直居中

            int currentRow = 0;

            // 写入标题行
            Row titleRow = sheet.createRow(currentRow++);
            titleRow.createCell(0).setCellValue(title);
            titleRow.getCell(0).setCellStyle(headCellStyle);
            // 合并标题单元格
            if (aliasMap.size() > 1) {
                sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(
                        titleRow.getRowNum(), titleRow.getRowNum(), 0, aliasMap.size() - 1));
            }

            // 写入生成时间行
            Row timeRow = sheet.createRow(currentRow++);
            timeRow.createCell(0).setCellValue(StrUtil.format("生成时间:{}", DateUtil.now()));
            timeRow.getCell(0).setCellStyle(headCellStyle);
            if (aliasMap.size() > 1) {
                sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(
                        timeRow.getRowNum(), timeRow.getRowNum(), 0, aliasMap.size() - 1));
            }


            // 写入表头
            Row headerRow = sheet.createRow(currentRow++);
            int colIndex = 0;
            String[] fieldNames = new String[aliasMap.size()];
            for (String key : aliasMap.keySet()) {
                headerRow.createCell(colIndex).setCellValue(aliasMap.get(key));
                headerRow.getCell(colIndex).setCellStyle(headCellStyle);
                fieldNames[colIndex] = key;
                colIndex++;
            }

            // 分批读取数据并写入
            int page = 1;
            boolean hasMoreData = true;
            while (hasMoreData) {
                // 从数据库分批读取数据
                PageInfo<?> pageInfo = dataProvider.getBatchData(page, batchSize);
                if(pageInfo ==  null ) break;
                List<?> batchData = pageInfo.getList();
                if (CollUtil.isEmpty(batchData)) {
                    hasMoreData = false;
                    break;
                }

                // 写入当前批次的数据
                for (Object dataObj : batchData) {
                    Row dataRow = sheet.createRow(currentRow++);
                    for (int i = 0; i < fieldNames.length; i++) {
                        Object cellValue = getFieldValue(dataObj, fieldNames[i]);
                        if (cellValue != null) {
                            dataRow.createCell(i).setCellValue(cellValue.toString());
                        } else {
                            dataRow.createCell(i).setCellValue("");
                        }
                        dataRow.getCell(i).setCellStyle(dataCellStyle);
                    }
                }

                // 如果返回的数据量小于batchSize，说明已经是最后一批
                if (batchData.size() < batchSize) {
                    hasMoreData = false;
                } else {
                    page ++;
                }
            }

            // 设置列宽
            for (int i = 0; i < aliasMap.size(); i++) {
                if(rowWidthArr.length > i && rowWidthArr[i] != null && rowWidthArr[i] > -1) {
                    sheet.setColumnWidth(i, rowWidthArr[i] * 256);
                }else {
                    sheet.setColumnWidth(i, 30 * 256); // 22个字符宽度
                }
            }

            // 写入文件
            out = new FileOutputStream(fullFileName);
            workbook.write(out);
            out.flush();
        } catch (Exception e) {
            e.printStackTrace();
            throw new CrmebException("导出Excel失败");
        } finally {
            // 关闭资源
            if (out != null) {
                try {
                    out.close();
                } catch (IOException e) {
                    // 忽略关闭异常
                }
            }
            if (workbook != null) {
                try {
                    workbook.close();
                    // 删除临时文件
                    workbook.dispose();
                } catch (IOException e) {
                    // 忽略关闭异常
                }
            }
        }

        return fullFileName;
    }

    /**
     * 通过反射获取对象的字段值
     *
     * @param obj       对象
     * @param fieldName 字段名（支持驼峰命名，如 orderNo）
     * @return 字段值
     */
    private static Object getFieldValue(Object obj, String fieldName) {
        if (obj == null || StrUtil.isBlank(fieldName)) {
            return null;
        }

        try {
            // 先尝试通过getter方法获取（标准Java Bean命名规范）
            String getterName = "get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1);
            Method getterMethod = obj.getClass().getMethod(getterName);
            return getterMethod.invoke(obj);
        } catch (NoSuchMethodException e) {
            // 如果没有getter方法，尝试直接获取字段
            try {
                Field field = obj.getClass().getDeclaredField(fieldName);
                field.setAccessible(true);
                return field.get(obj);
            } catch (NoSuchFieldException ex) {
                // 如果字段不存在，尝试查找所有字段（忽略大小写）
                Field[] fields = obj.getClass().getDeclaredFields();
                for (Field field : fields) {
                    if (field.getName().equalsIgnoreCase(fieldName)) {
                        field.setAccessible(true);
                        try {
                            return field.get(obj);
                        } catch (IllegalAccessException exc) {
                            throw new RuntimeException(exc);
                        }
                    }
                }
                return null;
            } catch (IllegalAccessException ex) {
                return null;
            }
        } catch (Exception e) {
            // 其他异常，返回null
            return null;
        }
    }

}
