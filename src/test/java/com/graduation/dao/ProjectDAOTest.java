package com.graduation.dao;

import com.graduation.model.Project;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * ProjectDAO 单元测试
 * 注意：这些测试需要真实的数据库连接
 * 运行测试前请确保数据库配置正确且已初始化
 */
public class ProjectDAOTest {

    private ProjectDAO projectDAO;

    @Before
    public void setUp() {
        projectDAO = new ProjectDAO();
    }

    @Test
    public void testFindById() throws Exception {
        // 测试根据ID查找课题
        Project project = projectDAO.findById(1);
        assertNotNull(project);
        assertNotNull(project.getTitle());
        assertNotNull(project.getTeacherName());
    }

    @Test
    public void testFindAll() throws Exception {
        // 测试查找所有课题
        java.util.List<Project> projects = projectDAO.findAll();
        assertNotNull(projects);
        assertTrue(projects.size() >= 8); // 至少8个示例课题
    }

    @Test
    public void testFindByTeacherId() throws Exception {
        // 测试根据教师ID查找课题
        java.util.List<Project> projects = projectDAO.findByTeacherId(2); // teacher2
        assertNotNull(projects);
        assertTrue(projects.size() >= 2);

        for (Project project : projects) {
            assertEquals(2, project.getTeacherId().intValue());
        }
    }

    @Test
    public void testFindByStatus() throws Exception {
        // 测试根据状态查找课题
        java.util.List<Project> publishedProjects = projectDAO.findByStatus("published");
        assertNotNull(publishedProjects);

        for (Project project : publishedProjects) {
            assertEquals("published", project.getStatus());
        }
    }

    @Test
    public void testFindAvailable() throws Exception {
        // 测试查找可选题
        java.util.List<Project> availableProjects = projectDAO.findAvailable();
        assertNotNull(availableProjects);

        for (Project project : availableProjects) {
            assertTrue(project.isAvailable());
        }
    }

    @Test
    public void testCount() throws Exception {
        // 测试统计课题总数
        int count = projectDAO.count();
        assertTrue(count >= 8);
    }

    @Test
    public void testCountByTeacherId() throws Exception {
        // 测试统计教师课题数
        int count = projectDAO.countByTeacherId(2);
        assertTrue(count >= 2);
    }

    @Test
    public void testInsert() throws Exception {
        // 测试插入课题
        Project project = new Project();
        project.setTitle("测试课题_" + System.currentTimeMillis());
        project.setDescription("这是一个测试课题");
        project.setTeacherId(2);
        project.setCategory("测试分类");
        project.setDifficulty("medium");
        project.setMaxStudents(2);
        project.setStatus("draft");

        int projectId = projectDAO.insert(project);
        assertTrue(projectId > 0);

        // 验证插入成功
        Project insertedProject = projectDAO.findById(projectId);
        assertNotNull(insertedProject);
        assertEquals(project.getTitle(), insertedProject.getTitle());
    }

    @Test
    public void testUpdate() throws Exception {
        // 测试更新课题
        Project project = projectDAO.findById(1);
        if (project != null) {
            String originalTitle = project.getTitle();
            project.setTitle("更新后的标题");

            int result = projectDAO.update(project);
            assertTrue(result > 0);

            // 验证更新成功
            Project updatedProject = projectDAO.findById(1);
            assertEquals("更新后的标题", updatedProject.getTitle());

            // 恢复原值
            project.setTitle(originalTitle);
            projectDAO.update(project);
        }
    }

    @Test
    public void testUpdateStatus() throws Exception {
        // 测试更新课题状态
        int result = projectDAO.updateStatus(1, "published");
        assertTrue(result > 0);

        Project project = projectDAO.findById(1);
        if (project != null) {
            assertEquals("published", project.getStatus());
        }
    }

    @Test
    public void testUpdateCurrentStudents() throws Exception {
        // 测试更新当前学生数
        int result = projectDAO.updateCurrentStudents(1, 1);
        assertTrue(result > 0);

        Project project = projectDAO.findById(1);
        if (project != null) {
            Integer currentStudents = project.getCurrentStudents();
            assertNotNull(currentStudents);
            assertTrue(currentStudents >= 0);
        }
    }

    @Test
    public void testDelete() throws Exception {
        // 先插入一个测试课题
        Project project = new Project();
        project.setTitle("待删除课题");
        project.setDescription("这个课题将被删除");
        project.setTeacherId(2);
        project.setCategory("测试");
        project.setDifficulty("easy");
        project.setMaxStudents(1);
        project.setStatus("draft");

        int projectId = projectDAO.insert(project);
        assertTrue(projectId > 0);

        // 删除课题
        int result = projectDAO.delete(projectId);
        assertTrue(result > 0);

        // 验证删除成功
        Project deletedProject = projectDAO.findById(projectId);
        assertNull(deletedProject);
    }

    @Test
    public void testFindByCategory() throws Exception {
        // 测试根据分类查找课题
        java.util.List<Project> projects = projectDAO.findByCategory("Web开发");
        assertNotNull(projects);

        for (Project project : projects) {
            assertEquals("Web开发", project.getCategory());
        }
    }

    @Test
    public void testFindByDifficulty() throws Exception {
        // 测试根据难度查找课题
        java.util.List<Project> hardProjects = projectDAO.findByDifficulty("hard");
        assertNotNull(hardProjects);

        for (Project project : hardProjects) {
            assertEquals("hard", project.getDifficulty());
        }
    }

    @Test
    public void testFindPage() throws Exception {
        // 测试分页查询
        java.util.List<Project> projects = projectDAO.findByPage(1, 5);
        assertNotNull(projects);
        assertTrue(projects.size() <= 5);
    }

    @Test
    public void testProjectIsAvailable() throws Exception {
        // 测试课题可用性判断
        Project project = new Project();
        project.setStatus("published");
        project.setMaxStudents(2);
        project.setCurrentStudents(1);
        assertTrue(project.isAvailable());

        project.setCurrentStudents(2);
        assertFalse(project.isAvailable());

        project.setStatus("draft");
        assertFalse(project.isAvailable());
    }
}
