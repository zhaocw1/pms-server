package com.ruoyi.manage.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ExceptionMessage;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.manage.domain.TCost;
import com.ruoyi.manage.domain.TMilestone;
import com.ruoyi.manage.service.ITMilestoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 【请填写功能名称】Controller
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
@RestController
@RequestMapping("/manage/milestone")
public class TMilestoneController extends BaseController
{
    @Autowired
    private ITMilestoneService tMilestoneService;

    /**
     * 查询【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('manage:milestone:list')")
    @GetMapping("/list")
    public TableDataInfo list(TMilestone tMilestone)
    {
        startPage();
        List<TMilestone> list = tMilestoneService.selectTMilestoneList(tMilestone);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('manage:milestone:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TMilestone tMilestone)
    {
        List<TMilestone> list = tMilestoneService.selectTMilestoneList(tMilestone);
        ExcelUtil<TMilestone> util = new ExcelUtil<TMilestone>(TMilestone.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:milestone:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id)
    {
        return success(tMilestoneService.selectTMilestoneById(id));
    }

    /**
     * 新增【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('manage:milestone:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TMilestone tMilestone)
    {
        try {
            return toAjax(tMilestoneService.insertTMilestone(tMilestone));
        } catch (ExceptionMessage e) {
            // 只使用异常的消息部分
            String errorMessage = e.getMessage();
            return AjaxResult.error(errorMessage);
        }
    }

    /**
     * 修改【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('manage:milestone:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TMilestone tMilestone)
    {
        try {
            return toAjax(tMilestoneService.updateTMilestone(tMilestone));
        } catch (ExceptionMessage e) {
            // 只使用异常的消息部分
            String errorMessage = e.getMessage();
            return AjaxResult.error(errorMessage);
        }
    }

    /**
     * 删除【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('manage:milestone:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids)
    {
        return toAjax(tMilestoneService.deleteTMilestoneByIds(ids));
    }

    /**
     * 查询【请填写功能名称】列表
     */
    @GetMapping("/listByProjectId/{id}")
    public TableDataInfo listByProjectId(@PathVariable("id") String id)
    {
        startPage();
        List<TMilestone> list = tMilestoneService.selectTMilestoneByProjectId(id);
        return getDataTable(list);
    }

    /**
     * 查询饼状图数据
     */
    @GetMapping("/pieDataList")
    public TableDataInfo pieDataList(TCost tCost)
    {
        List<TMilestone> list = tMilestoneService.pieDataList(tCost);
        return getDataTable(list);
    }

    /**
     * 查询饼状图数据
     */
    @GetMapping("/milestoneNameList")
    public TableDataInfo milestoneNameList()
    {
        List<String> list = tMilestoneService.selectMilestoneNameList();
        return getDataTable(list);
    }

}
