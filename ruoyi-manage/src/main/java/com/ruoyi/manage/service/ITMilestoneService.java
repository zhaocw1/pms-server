package com.ruoyi.manage.service;

import com.ruoyi.common.utils.ExceptionMessage;
import com.ruoyi.manage.domain.TCost;
import com.ruoyi.manage.domain.TMilestone;

import java.util.List;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
public interface ITMilestoneService 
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
    public int insertTMilestone(TMilestone tMilestone) throws ExceptionMessage;

    /**
     * 修改【请填写功能名称】
     * 
     * @param tMilestone 【请填写功能名称】
     * @return 结果
     */
    public int updateTMilestone(TMilestone tMilestone) throws ExceptionMessage;

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteTMilestoneByIds(String[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteTMilestoneById(String id);

    /**
     * 通过projectId查询
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public List<TMilestone> selectTMilestoneByProjectId(String id);

    /**
     * 计算里程碑的所有成本
     *
     * @return 【请填写功能名称】
     */
    public int countTMilestoneCost(String id);

    /**
     * 计算里程碑的所有成本
     *
     * @return 【请填写功能名称】
     */
    public List<String> selectMilestoneNameList();

    /**
     * 查询饼状图数据
     */
    public List<TMilestone> pieDataList(TCost tCost);

}
