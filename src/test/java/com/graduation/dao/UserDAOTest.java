package com.graduation.dao;

import com.graduation.model.User;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * UserDAO 单元测试
 * 注意：这些测试需要真实的数据库连接
 * 运行测试前请确保数据库配置正确且已初始化
 */
public class UserDAOTest {

    private UserDAO userDAO;

    @Before
    public void setUp() {
        userDAO = new UserDAO();
    }

    @Test
    public void testFindByUsernameAndPassword() throws Exception {
        // 测试根据用户名和密码查找用户
        User user = userDAO.findByUsernameAndPassword("admin", "21232f297a57a5a743894a0e4a801fc3");
        assertNotNull(user);
        assertEquals("admin", user.getUsername());
        assertEquals("系统管理员", user.getRealName());
        assertEquals("admin", user.getRole());
    }

    @Test
    public void testFindByUsernameAndPasswordWithWrongPassword() throws Exception {
        // 测试错误密码
        User user = userDAO.findByUsernameAndPassword("admin", "wrongpassword");
        assertNull(user);
    }

    @Test
    public void testFindByUsername() throws Exception {
        // 测试根据用户名查找用户
        User user = userDAO.findByUsername("teacher1");
        assertNotNull(user);
        assertEquals("teacher1", user.getUsername());
        assertEquals("张教授", user.getRealName());
        assertEquals("teacher", user.getRole());
    }

    @Test
    public void testFindById() throws Exception {
        // 测试根据ID查找用户
        User user = userDAO.findById(1);
        assertNotNull(user);
        assertEquals("admin", user.getUsername());
    }

    @Test
    public void testFindAll() throws Exception {
        // 测试查找所有用户
        java.util.List<User> users = userDAO.findAll();
        assertNotNull(users);
        assertTrue(users.size() >= 9); // 至少有9个用户（1个管理员 + 3个教师 + 5个学生）
    }

    @Test
    public void testFindByRole() throws Exception {
        // 测试根据角色查找用户
        java.util.List<User> students = userDAO.findByRole("student");
        assertNotNull(students);
        assertTrue(students.size() >= 5); // 至少5个学生

        for (User user : students) {
            assertEquals("student", user.getRole());
        }
    }

    @Test
    public void testFindByRoleTeachers() throws Exception {
        // 测试查找教师
        java.util.List<User> teachers = userDAO.findByRole("teacher");
        assertNotNull(teachers);
        assertTrue(teachers.size() >= 3); // 至少3个教师
    }

    @Test
    public void testCount() throws Exception {
        // 测试统计用户总数
        int count = userDAO.count();
        assertTrue(count >= 9);
    }

    @Test
    public void testCountByRole() throws Exception {
        // 测试按角色统计用户数
        int studentCount = userDAO.countByRole("student");
        assertTrue(studentCount >= 5);

        int teacherCount = userDAO.countByRole("teacher");
        assertTrue(teacherCount >= 3);

        int adminCount = userDAO.countByRole("admin");
        assertTrue(adminCount >= 1);
    }

    @Test
    public void testExistsByUsername() throws Exception {
        // 测试检查用户名是否存在
        assertTrue(userDAO.existsByUsername("admin"));
        assertTrue(userDAO.existsByUsername("student1"));
        assertFalse(userDAO.existsByUsername("nonexistent"));
    }

    @Test
    public void testInsert() throws Exception {
        // 测试插入用户
        User user = new User();
        user.setUsername("testuser" + System.currentTimeMillis());
        user.setPassword("21232f297a57a5a743894a0e4a801fc3"); // admin的MD5
        user.setRealName("测试用户");
        user.setRole("student");
        user.setMajor("计算机科学与技术");
        user.setClassName("计科2101");
        user.setPhone("13800138000");
        user.setEmail("test@test.com");

        int userId = userDAO.insert(user);
        assertTrue(userId > 0);

        // 验证插入成功
        User insertedUser = userDAO.findById(userId);
        assertNotNull(insertedUser);
        assertEquals(user.getRealName(), insertedUser.getRealName());
        assertEquals(user.getRole(), insertedUser.getRole());
    }

    @Test
    public void testUpdate() throws Exception {
        // 测试更新用户
        User user = userDAO.findById(6); // student1的ID通常是6
        if (user != null) {
            String originalPhone = user.getPhone();
            user.setPhone("13900139000");

            int result = userDAO.update(user);
            assertTrue(result > 0);

            // 验证更新成功
            User updatedUser = userDAO.findById(user.getUserId());
            assertEquals("13900139000", updatedUser.getPhone());

            // 恢复原值
            user.setPhone(originalPhone);
            userDAO.update(user);
        }
    }

    @Test
    public void testUpdatePassword() throws Exception {
        // 测试更新密码
        String newPassword = com.graduation.util.MD5Util.encrypt("newpassword123");
        int result = userDAO.updatePassword(6, newPassword);
        assertTrue(result > 0);

        // 验证密码更新成功
        User user = userDAO.findById(6);
        if (user != null) {
            assertEquals(newPassword, user.getPassword());

            // 恢复原密码
            userDAO.updatePassword(6, "21232f297a57a5a743894a0e4a801fc3");
        }
    }

    @Test
    public void testFindPage() throws Exception {
        // 测试分页查询
        java.util.List<User> users = userDAO.findByPage(1, 5);
        assertNotNull(users);
        assertTrue(users.size() <= 5);
    }

    @Test
    public void testFindPageSecondPage() throws Exception {
        // 测试第二页
        java.util.List<User> page1 = userDAO.findByPage(1, 3);
        java.util.List<User> page2 = userDAO.findByPage(2, 3);

        assertNotNull(page1);
        assertNotNull(page2);

        // 验证两页数据不重复
        if (page1.size() > 0 && page2.size() > 0) {
            assertNotEquals(page1.get(0).getUserId(), page2.get(0).getUserId());
        }
    }
}
