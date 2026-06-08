package com.ruoyi.manage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.manage.domain.TMilestone;

import java.util.List;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
public interface TMilestoneMapper extends BaseMapper<TMilestone>
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public TMilestone selectTMilestoneById(String id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param tMilestone 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<TMilestone> selectTMilestoneList(TMilestone tMilestone);

    /**
     * 新增【请填写功能名称】
     * 
     * @param tMilestone 【请填写功能名称】
     * @return 结果
     */
    public int insertTMilestone(TMilestone tMilestone);

    /**
     * 修改【请填写功能名称】
     * 
     * @param tMilestone 【请填写功能名称】
     * @return 结果
     */
    public int updateTMilestone(TMilestone tMilestone);

    /**
     * 删除【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteTMilestoneById(String id);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTMilestoneByIds(String[] ids);

    /**
     * 批量删除【请填写功能名称】
     *
     * @param projectId 需要删除的数据主键集合
     * @return 结果
     */
    public List<TMilestone> selectByProjectId(String projectId);

    /**
     * 通过projectId查询
     *
      * @param tMilestone
     * @return 【请填写功能名称】
     */
    public List<String> selectTMilestoneNameList(TMilestone tMilestone);

    /**
     * 通过projectId删除
     *
     * @param projectIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTMilestoneByProjectIds(String[] projectIds);

    /**
     * 通过ids查询列表
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public List<TMilestone> selectTMilestonesByIds(String[] ids);

    /**
     * 通过ids查询列表
     *
     * @return 结果
     */
    public List<TMilestone> selectTMilestonesAll();

}
