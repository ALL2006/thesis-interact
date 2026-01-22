package com.graduation.util;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * FileUtil 单元测试
 */
public class FileUtilTest {

    @Test
    public void testGetFileExtension() {
        // 测试获取文件扩展名
        assertEquals("pdf", FileUtil.getFileExtension("document.pdf"));
        assertEquals("docx", FileUtil.getFileExtension("report.docx"));
        assertEquals("txt", FileUtil.getFileExtension("notes.txt"));
        assertEquals("jpg", FileUtil.getFileExtension("photo.jpg"));
    }

    @Test
    public void testGetFileExtensionWithMultipleDots() {
        // 测试文件名有多个点的情况
        assertEquals("pdf", FileUtil.getFileExtension("my.document.pdf"));
        assertEquals("docx", FileUtil.getFileExtension("file.name.with.dots.docx"));
    }

    @Test
    public void testGetFileExtensionWithoutExtension() {
        // 测试没有扩展名的文件
        assertEquals("", FileUtil.getFileExtension("filename"));
        assertEquals("", FileUtil.getFileExtension("file."));
    }

    @Test
    public void testGetFileExtensionWithNull() {
        // 测试null输入
        assertEquals("", FileUtil.getFileExtension(null));
    }

    @Test
    public void testGetFileExtensionWithEmptyString() {
        // 测试空字符串
        assertEquals("", FileUtil.getFileExtension(""));
    }

    @Test
    public void testIsAllowedFileType() {
        // 测试允许的文件类型
        assertTrue(FileUtil.isAllowedFileType("document.pdf"));
        assertTrue(FileUtil.isAllowedFileType("report.doc"));
        assertTrue(FileUtil.isAllowedFileType("thesis.docx"));
        assertTrue(FileUtil.isAllowedFileType("data.xlsx"));
        assertTrue(FileUtil.isAllowedFileType("slides.pptx"));
        assertTrue(FileUtil.isAllowedFileType("archive.zip"));
        assertTrue(FileUtil.isAllowedFileType("files.rar"));
    }

    @Test
    public void testIsAllowedFileTypeUpperCase() {
        // 测试大写扩展名
        assertTrue(FileUtil.isAllowedFileType("document.PDF"));
        assertTrue(FileUtil.isAllowedFileType("report.DOCX"));
    }

    @Test
    public void testIsAllowedFileTypeNotAllowed() {
        // 测试不允许的文件类型
        assertFalse(FileUtil.isAllowedFileType("image.jpg"));
        assertFalse(FileUtil.isAllowedFileType("script.exe"));
        assertFalse(FileUtil.isAllowedFileType("video.mp4"));
        assertFalse(FileUtil.isAllowedFileType("audio.mp3"));
    }

    @Test
    public void testIsAllowedFileSize() {
        // 测试文件大小验证
        assertTrue(FileUtil.isAllowedFileSize(100));
        assertTrue(FileUtil.isAllowedFileSize(1024));
        assertTrue(FileUtil.isAllowedFileSize(1024 * 1024)); // 1MB
        assertTrue(FileUtil.isAllowedFileSize(5 * 1024 * 1024)); // 5MB
        assertTrue(FileUtil.isAllowedFileSize(10 * 1024 * 1024)); // 10MB
    }

    @Test
    public void testIsAllowedFileSizeTooLarge() {
        // 测试文件大小超出限制
        assertFalse(FileUtil.isAllowedFileSize(11 * 1024 * 1024)); // 11MB
        assertFalse(FileUtil.isAllowedFileSize(100 * 1024 * 1024)); // 100MB
    }

    @Test
    public void testIsAllowedFileSizeZero() {
        // 测试零字节文件
        assertFalse(FileUtil.isAllowedFileSize(0));
    }

    @Test
    public void testGetMaxFileSize() {
        // 测试获取最大文件大小
        long maxSize = FileUtil.getMaxFileSize();
        assertEquals(10 * 1024 * 1024, maxSize); // 10MB
    }

    @Test
    public void testFormatFileSize() {
        // 测试文件大小格式化
        assertEquals("512 B", FileUtil.formatFileSize(512));
        assertEquals("1.00 KB", FileUtil.formatFileSize(1024));
        assertEquals("1.50 KB", FileUtil.formatFileSize(1536));
        assertEquals("1.00 MB", FileUtil.formatFileSize(1024 * 1024));
        assertEquals("2.50 MB", FileUtil.formatFileSize(1024 * 1024 * 2 + 512 * 1024));
        assertEquals("1.00 GB", FileUtil.formatFileSize(1024 * 1024 * 1024));
    }

    @Test
    public void testGenerateUniqueFileName() {
        // 测试生成唯一文件名
        String fileName1 = FileUtil.generateUniqueFileName("test.pdf");
        String fileName2 = FileUtil.generateUniqueFileName("test.pdf");

        assertNotNull(fileName1);
        assertNotNull(fileName2);
        assertNotEquals(fileName1, fileName2);

        // 验证扩展名正确
        assertTrue(fileName1.endsWith(".pdf"));
        assertTrue(fileName2.endsWith(".pdf"));
    }

    @Test
    public void testGenerateUniqueFileNameWithDifferentExtensions() {
        // 测试不同扩展名的文件
        String pdfName = FileUtil.generateUniqueFileName("document.pdf");
        String docxName = FileUtil.generateUniqueFileName("report.docx");
        String zipName = FileUtil.generateUniqueFileName("archive.zip");

        assertTrue(pdfName.endsWith(".pdf"));
        assertTrue(docxName.endsWith(".docx"));
        assertTrue(zipName.endsWith(".zip"));
    }

    @Test
    public void testFileExists() {
        // 测试检查文件是否存在
        assertFalse(FileUtil.fileExists(null));
        assertFalse(FileUtil.fileExists(""));
        assertFalse(FileUtil.fileExists("nonexistent.file"));
    }

    @Test
    public void testDeleteFile() {
        // 测试删除文件
        assertFalse(FileUtil.deleteFile(null));
        assertFalse(FileUtil.deleteFile(""));
        assertFalse(FileUtil.deleteFile("nonexistent.file"));
    }
}
