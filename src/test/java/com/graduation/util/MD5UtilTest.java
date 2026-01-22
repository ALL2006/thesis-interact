package com.graduation.util;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * MD5Util 单元测试
 */
public class MD5UtilTest {

    @Test
    public void testEncrypt() {
        // 测试基本加密功能
        String result = MD5Util.encrypt("admin");
        assertNotNull(result);
        assertEquals(32, result.length());
        assertEquals("21232f297a57a5a743894a0e4a801fc3", result);
    }

    @Test
    public void testEncryptWithEmptyString() {
        // 测试空字符串
        String result = MD5Util.encrypt("");
        assertEquals("", result);
    }

    @Test
    public void testEncryptWithNull() {
        // 测试null输入
        String result = MD5Util.encrypt(null);
        assertEquals("", result);
    }

    @Test
    public void testEncryptConsistency() {
        // 测试加密一致性
        String input = "test123";
        String result1 = MD5Util.encrypt(input);
        String result2 = MD5Util.encrypt(input);
        assertEquals(result1, result2);
    }

    @Test
    public void testVerify() {
        // 测试密码验证
        String plainPassword = "mypassword";
        String encryptedPassword = MD5Util.encrypt(plainPassword);
        assertTrue(MD5Util.verify(plainPassword, encryptedPassword));
    }

    @Test
    public void testVerifyWithWrongPassword() {
        // 测试错误密码验证
        String correctPassword = "correct";
        String wrongPassword = "wrong";
        String encryptedPassword = MD5Util.encrypt(correctPassword);
        assertFalse(MD5Util.verify(wrongPassword, encryptedPassword));
    }

    @Test
    public void testGetDefaultPassword() {
        // 测试默认密码
        String defaultPassword = MD5Util.getDefaultPassword();
        assertEquals("21232f297a57a5a743894a0e4a801fc3", defaultPassword);
    }

    @Test
    public void testGenerateRandomPassword() {
        // 测试随机密码生成
        String password1 = MD5Util.generateRandomPassword(10);
        String password2 = MD5Util.generateRandomPassword(10);

        assertNotNull(password1);
        assertNotNull(password2);
        assertEquals(32, password1.length()); // MD5 hash长度固定为32
        assertEquals(32, password2.length());

        // 两次生成的密码应该不同
        assertNotEquals(password1, password2);
    }

    @Test
    public void testEncryptDifferentInputs() {
        // 测试不同输入产生不同输出
        String result1 = MD5Util.encrypt("password1");
        String result2 = MD5Util.encrypt("password2");
        assertNotEquals(result1, result2);
    }

    @Test
    public void testEncryptCaseSensitive() {
        // 测试大小写敏感
        String result1 = MD5Util.encrypt("Password");
        String result2 = MD5Util.encrypt("password");
        assertNotEquals(result1, result2);
    }
}
