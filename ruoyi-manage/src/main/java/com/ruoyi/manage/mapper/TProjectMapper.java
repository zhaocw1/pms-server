package com.ruoyi.manage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.manage.domain.TProject;

import java.util.List;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
public interface TProjectMapper extends BaseMapper<TProject>
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public TProject selectTProjectById(String id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param tProject 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<TProject> selectTProjectList(TProject tProject);

    /**
     * 新增【请填写功能名称】
     * 
     * @param tProject 【请填写功能名称】
     * @return 结果
     */
    public int insertTProject(TProject tProject);

    /**
     * 修改【请填写功能名称】
     * 
     * @param tProject 【请填写功能名称】
     * @return 结果
     */
    public int updateTProject(TProject tProject);

    /**
     * 删除【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteTProjectById(String id);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTProjectByIds(String[] ids);

    /**
     * 查询project列表
     *
     * @return 结果
     */
    public List<TProject> selectProjectAll();
    /**
     * 查询projectName列表
     *
     * @return 结果
     */
    public List<String> selectProjectNameAll();
    /**
     * 通过名字查询projectId
     *
     * @return 结果
     */
    public String selectProjectIdByName(String name);
    /**
     * 查询项目名字数量
     *
     * @return 结果
     */
    public int countProjectName(String name);

    /**
     * 查询除了自已以外所有的项目名字数量
     *
     * @return 结果
     */
    public int countProjectNameExceptSelf(TProject tProject);


    /**
     * 批量更新project
     *
     * @return 结果
     */
    public int updateProjects(List<TProject> list);

    /**
     * 批量更新project
     *
     * @return 结果
     */
    public List<TProject> selectProjectsByIds(List<String> ids);
}
