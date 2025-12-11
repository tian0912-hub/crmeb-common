package com.zbkj.common.utils;

import com.zbkj.common.exception.CrmebException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Base64;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class FileUtils {
    public static String getSysFilePathQrCode() {
        return getSysFilePath("qrcodes");
    }
    public static String getSysFilePath(String dir) {
        // 使用系统属性获取用户目录，提高可移植性
        return System.getProperty("user.home") + "/uploads/" + dir;
    }
    public static String getQrFilePath(String userId) {
        String filePath = getSysFilePathQrCode();
        return getQrFilePath(filePath, userId);
    }
    public static String getQrFilePath(String filePath, String userId) {
        // 创建目标目录（如果不存在）
        File directory = new File(filePath);
        if (!directory.exists()) {
            directory.mkdirs();
        }
        // 生成带有时间戳和用户ID的文件名，避免文件名冲突
        String fileName = String.format("qrcode_%d_%d.png", Long.valueOf(userId), System.currentTimeMillis());
        String fullFilePath = filePath + File.separator + fileName;
        return fullFilePath;
    }

    public static void delFile(File file) {
        try { file.delete(); } catch (Exception ignore) {}
    }


    /**
     * 获取文件扩展名
     */
    public static String getFileExtension(String url) {
        if (StrUtils.isBlank(url)) {
            return "";
        }

        // 移除URL参数
        int queryIndex = url.indexOf("?");
        if (queryIndex > 0) {
            url = url.substring(0, queryIndex);
        }

        // 获取扩展名
        int lastDotIndex = url.lastIndexOf(".");
        if (lastDotIndex > 0 && lastDotIndex < url.length() - 1) {
            return url.substring(lastDotIndex);
        }

        return "";
    }

    /**
     * 压缩文件夹为ZIP文件
     */
    public static void zipDirectory(File sourceDir, File zipFile) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(zipFile);
             ZipOutputStream zos = new ZipOutputStream(fos)) {

            File[] files = sourceDir.listFiles();
            if (files != null) {
                for (File file : files) {
                    if (file.isFile()) {
                        addFileToZip(file, file.getName(), zos);
                    }
                }
            }
        }
    }

    /**
     * 添加文件到ZIP
     */
    public static void addFileToZip(File file, String fileName, ZipOutputStream zos) throws IOException {
        try (FileInputStream fis = new FileInputStream(file)) {
            ZipEntry zipEntry = new ZipEntry(fileName);
            zos.putNextEntry(zipEntry);

            byte[] buffer = new byte[8192];
            int length;
            while ((length = fis.read(buffer)) > 0) {
                zos.write(buffer, 0, length);
            }

            zos.closeEntry();
        }
    }

    public static MultipartFile convertFileToMultipartFile(File file) throws IOException {
        // 创建一个输入流来读取文件
        FileInputStream fileInputStream = new FileInputStream(file);

        // 创建MockMultipartFile对象
        MultipartFile multipartFile = new MockMultipartFile(
                "file",                   // 表单中该文件字段的name
                file.getName(),           // 文件名
                "application/xlsx", // 文件的MIME类型
                fileInputStream           // 输入流
        );

        // 关闭输入流
        fileInputStream.close();
        return multipartFile;
    }

    public static String fileUrlToBase64(String fileUrl) {
        InputStream inputStream = null;
        ByteArrayOutputStream outputStream = null;
        HttpURLConnection connection = null;
        try {
            URL url = new URL(fileUrl);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(10000); // 10秒连接超时
            connection.setReadTimeout(30000);    // 30秒读取超时
            connection.setRequestProperty("User-Agent", "Mozilla/5.0");

            int responseCode = connection.getResponseCode();
            if (responseCode != HttpURLConnection.HTTP_OK) {
                throw new CrmebException("下载文件失败，HTTP响应码: " + responseCode);
            }

            inputStream = connection.getInputStream();

            // 读取文件内容到字节数组
            outputStream = new ByteArrayOutputStream();
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            // 转换为Base64
            byte[] fileBytes = outputStream.toByteArray();

            return Base64.getEncoder().encodeToString(fileBytes);

        }catch (Exception e) {
            throw new CrmebException("下载文件失败");
        }finally {
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
                if (outputStream != null) {
                    outputStream.close();
                }
                if (connection != null) {
                    connection.disconnect();
                }
            } catch (IOException ignored) {
            }
        }
    }
}
