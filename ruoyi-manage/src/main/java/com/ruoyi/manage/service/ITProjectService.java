package com.ruoyi.manage.service;

import com.ruoyi.common.utils.ExceptionMessage;
import com.ruoyi.manage.domain.TProject;

import java.util.List;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
public interface ITProjectService 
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
    public int insertTProject(TProject tProject) throws ExceptionMessage;

    /**
     * 修改【请填写功能名称】
     * 
     * @param tProject 【请填写功能名称】
     * @return 结果
     */
    public int updateTProject(TProject tProject) throws  ExceptionMessage;

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteTProjectByIds(String[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteTProjectById(String id);

    /**
     * 计算项目成本
     *
     * @param id
     * @return 结果
     */
    public int countTProjectCost(String id);

    /**
     * 计算项目金额
     *
     * @param id
     * @return 结果
     */
    public int countTProjectAmount(String id);


    /**
     * 通过projectId查询projectName列表
     *
     * @return 结果
     */
    public List<TProject> selectProjectAll();

}
