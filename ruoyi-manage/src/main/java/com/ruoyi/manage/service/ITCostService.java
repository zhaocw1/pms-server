package com.ruoyi.manage.service;

import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.manage.domain.TCost;
import com.ruoyi.manage.domain.TCostExcel;
import com.ruoyi.manage.domain.TMilestone;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import javax.servlet.http.HttpServletResponse;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.List;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
public interface ITCostService 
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
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteTCostByIds(String[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteTCostById(String id);

    /**
     * 删除【请填写功能名称】信息
     *
     * @param milestoneId 【请填写功能名称】主键
     * @return 结果
     */
    public List<TCost> getCostByMilestoneId(String milestoneId);

    /**
     * 里程碑所有数据返回
     *
     * @return 【请填写功能名称】
     */
    public List<Long> costTypeList(String milestoneId);

    /**
     * 里程碑所有数据返回
     *
     * @return 【请填写功能名称】
     */
    public List<TCost> getBarDataList(List<TCost> tCostList);


    /**
     * 下载文件
     *
     * @param response 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public void importTemplate(HttpServletResponse response);

    /**
     * 上传成本
     *
     * @return 【请填写功能名称】集合
     */
    public String importCost(List<TCostExcel> tCosts, Boolean isUpdateSupport, String operName,String milestoneId);

    /**
     * 获取折线图数据
     *
     * @return 【请填写功能名称】集合
     */
    public BigDecimal[] getLineDataList(TCost tCost);

}
