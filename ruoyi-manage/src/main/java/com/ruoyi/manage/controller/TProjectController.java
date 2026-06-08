package com.ruoyi.manage.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysDictType;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.ExceptionMessage;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.manage.domain.TProject;
import com.ruoyi.manage.service.ITProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 【请填写功能名称】Controller
 *
 * @author ruoyi
 * @date 2024-10-16
 */
@RestController
@RequestMapping("/manage/project")
public class TProjectController extends BaseController {
    @Autowired
    private ITProjectService tProjectService;

    /**
     * 查询【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('manage:project:list')")
    @GetMapping("/list")
    public TableDataInfo list(TProject tProject) {
        startPage();
        List<TProject> list = tProjectService.selectTProjectList(tProject);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('manage:project:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TProject tProject) {
        List<TProject> list = tProjectService.selectTProjectList(tProject);
        ExcelUtil<TProject> util = new ExcelUtil<TProject>(TProject.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:project:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(tProjectService.selectTProjectById(id));
    }

    /**
     * 新增【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('manage:project:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TProject tProject) {
        try {
            return toAjax(tProjectService.insertTProject(tProject));
        } catch (ExceptionMessage e) {
            // 只使用异常的消息部分
            String errorMessage = e.getMessage(); // 这将获取 "项目名称已存在: 项目测试1"
            // 记录日志（如果需要）
            // logger.error(errorMessage);
            // 返回包含错误信息的 AjaxResult 对象
            return AjaxResult.error(errorMessage);
        }
    }

    /**
     * 修改【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('manage:project:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TProject tProject) {
        try {
            return toAjax(tProjectService.updateTProject(tProject));
        } catch (ExceptionMessage e) {
            // 只使用异常的消息部分
            String errorMessage = e.getMessage();
            return AjaxResult.error(errorMessage);
        }
    }

    /**
     * 删除【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('manage:project:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(tProjectService.deleteTProjectByIds(ids));
    }

    /**
     * projectName列表查询
     */
    @GetMapping("/projectList")
    public AjaxResult projectList() {
        List<TProject> list = tProjectService.selectProjectAll();
        return success(list);
    }
}