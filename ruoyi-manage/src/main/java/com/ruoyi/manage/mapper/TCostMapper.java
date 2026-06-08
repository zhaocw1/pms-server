package com.ruoyi.manage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.manage.domain.TCost;
import org.apache.ibatis.annotations.Param;
import org.apache.poi.ss.formula.functions.T;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
public interface TCostMapper extends BaseMapper<TCost>
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public TCost selectTCostById(String id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param tCost 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<TCost> selectTCostList(TCost tCost);

    /**
     * 新增【请填写功能名称】
     * 
     * @param tCost 【请填写功能名称】
     * @return 结果
     */
    public int insertTCost(TCost tCost);

    /**
     * 修改【请填写功能名称】
     * 
     * @param tCost 【请填写功能名称】
     * @return 结果
     */
    public int updateTCost(TCost tCost);

    /**
     * 删除【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteTCostById(String id);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTCostByIds(String[] ids);

    /**
     * 查询【请填写功能名称】列表
     *
     * @param milestoneId 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<TCost> getCostByMilestoneId(String milestoneId);

    /**
     * 通过projectId删除
     *
     * @param projectIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTCostByProjectIds(String[] projectIds);

    /**
     * 通过id列表查询TCost
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public List<TCost> selectTCostByIds(String[] ids);

    /**
     * 通过projectId查询所有项目成本
     *
     * @param projectId 需要删除的数据主键集合
     * @return 结果
     */
    public List<TCost> selectProjectCostByProjectId(String projectId);

    /**
     * 删除所有milestoneId的成本
     *
     * @param milestoneIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTCostByMilestoneIds(String[] milestoneIds);

    /**
     * 查询成本柱状图数据
     *
     * @return 结果
     */
    public List<TCost> getBarDataListByMilestoneIds(List<String> milestoneIds);

    /**
     * 查询成本柱状图数据
     *
     * @return 结果
     */
    public List<TCost> getBarDataListByCost(List<TCost> costs);

    /**
     * 删除所有milestoneId的成本
     *
     * @return 结果
     */
    public int deleteTCostByMilestoneId(String milestoneId);


    /**
     * 删除所有milestoneId的成本
     *
     * @return 结果
     */
    public int  deleteTCostIds(List<String> ids);

    /**
     * 查询成本柱状图数据
     *
     * @return 结果
     */
    public List<TCost> getMonthLineData(@Param(value = "milestoneId") String milestoneId,
                                        @Param(value = "startTime") Date startTime,
                                                 @Param(value = "endTime") Date endTime);

}
