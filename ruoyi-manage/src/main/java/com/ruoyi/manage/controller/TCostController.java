package com.ruoyi.manage.controller;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.manage.domain.TCost;
import com.ruoyi.manage.domain.TCostExcel;
import com.ruoyi.manage.service.ITCostService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

/**
 * 【请填写功能名称】Controller
 *
 * @author ruoyi
 * @date 2024-10-16
 */
@RestController
@RequestMapping("/manage/cost")
public class TCostController extends BaseController {
    @Autowired
    private ITCostService tCostService;

    /**
     * 查询【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('manage:cost:list')")
    @GetMapping("/list")
    public TableDataInfo list(TCost tCost) {
        startPage();
        List<TCost> list = tCostService.selectTCostList(tCost);
        return getDataTable(list);
    }

    /**
     * 导出【请填写功能名称】列表
     */
    @PreAuthorize("@ss.hasPermi('manage:cost:export')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, TCost tCost) {
        List<TCost> list = tCostService.selectTCostList(tCost);
        for (TCost t : list) {
            if (t.getCostType() == 1) {
                t.setCostTypeExcel("人力成本");
            }
            if (t.getCostType() == 2) {
                t.setCostTypeExcel("物料成本");
            }
            if (t.getCostType() == 3) {
                t.setCostTypeExcel("差旅费用");
            }
            if (t.getCostType() == 4) {
                t.setCostTypeExcel("人力成本");
            }
        }
        ExcelUtil<TCost> util = new ExcelUtil<TCost>(TCost.class);
        util.exportExcel(response, list, "【请填写功能名称】数据");
    }

    /**
     * 获取【请填写功能名称】详细信息
     */
    @PreAuthorize("@ss.hasPermi('manage:cost:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") String id) {
        return success(tCostService.selectTCostById(id));
    }

    /**
     * 新增【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('manage:cost:add')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody TCost tCost) {
        return toAjax(tCostService.insertTCost(tCost));
    }

    /**
     * 修改【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('manage:cost:edit')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody TCost tCost) {
        return toAjax(tCostService.updateTCost(tCost));
    }

    /**
     * 删除【请填写功能名称】
     */
    @PreAuthorize("@ss.hasPermi('manage:cost:remove')")
    @Log(title = "【请填写功能名称】", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable String[] ids) {
        return toAjax(tCostService.deleteTCostByIds(ids));
    }

    /**
     * 通过里程碑id查询
     */
    @GetMapping(value = "/getByMilestoneId/{milestoneId}")
    public AjaxResult getCostByMilestoneId(@PathVariable("milestoneId") String milestoneId) {
        return success(tCostService.getCostByMilestoneId(milestoneId));
    }

    /**
     * 通过里程碑id查询
     */
    @GetMapping(value = "/costTypeList/{milestoneId}")
    public AjaxResult costTypeList(@PathVariable("milestoneId") String milestoneId) {
        return success(tCostService.costTypeList(milestoneId));
    }

    /**
     * 查询柱状图数据列表
     */
    @PostMapping("/getBarDataList")
    public AjaxResult getBarDataList(@RequestBody List<TCost> tCostList) {
        return success(tCostService.getBarDataList(tCostList));
    }

    /**
     * 查询柱状图数据列表
     */
    @PostMapping("/getLineDataList")
    public AjaxResult getLineDataList(@RequestBody TCost tCost) {
        return success(tCostService.getLineDataList(tCost));
    }

    /**
     * 下载模板
     */
    @PostMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response) {
        tCostService.importTemplate(response);
    }

    /**
     * 上传
     */
    @Log(title = "成本管理", businessType = BusinessType.IMPORT)
    @PostMapping("/importData")
    public AjaxResult importData(@RequestParam MultipartFile file,@RequestParam boolean updateSupport,@RequestParam String milestoneId) throws Exception {
        // 检查文件扩展名是否为Excel
        String fileName = file.getOriginalFilename();
        if (!fileName.endsWith(".xls") && !fileName.endsWith(".xlsx")) {
            throw new ServiceException("只支持Excel文件格式的导入！");
        }

        // 预期的表头
        List<String> expectedHeaders = Arrays.asList("成本类型", "人/天（仅适用于“人力成本”）", "金额（不适用于“人力成本”）", "实际日期", "花费描述");

        try (InputStream inputStream = file.getInputStream();
             Workbook workbook = new XSSFWorkbook(inputStream)) {

            // 假设只处理第一个工作表
            Sheet sheet = workbook.getSheetAt(0);
            Row headerRow = sheet.getRow(0); // 获取第一行作为表头

            // 校验表头
            if (headerRow == null || headerRow.getPhysicalNumberOfCells() != expectedHeaders.size()) {
                throw new ServiceException("表头格式不正确或缺失！");
            }

            List<String> actualHeaders = new ArrayList<>();
            for (int i = 0; i < expectedHeaders.size(); i++) {
                Cell cell = headerRow.getCell(i);
                if (cell == null || cell.getCellType() != CellType.STRING) {
                    throw new ServiceException("表头格式不正确！");
                }
                actualHeaders.add(cell.getStringCellValue());
            }

            // 比较实际表头和预期表头
            if (!actualHeaders.equals(expectedHeaders)) {
                System.out.println(actualHeaders);
                StringBuilder errorMsg = new StringBuilder("表头格式不正确！请检查上传的文件。不匹配项：\n");
                for (int i = 0; i < expectedHeaders.size(); i++) {
                    if (!actualHeaders.get(i).equals(expectedHeaders.get(i))) {
                        errorMsg.append("列 ").append(i + 1).append(": 实际 ").append(actualHeaders.get(i)).append(", 预期 ").append(expectedHeaders.get(i)).append("\n");
                    }
                }
                throw new ServiceException(errorMsg.toString());
            }

        } catch (IOException e) {
            e.printStackTrace();
            throw new ServiceException("文件读取失败！");
        }

        ExcelUtil<TCostExcel> util = new ExcelUtil<TCostExcel>(TCostExcel.class);
        List<TCostExcel> tCostExcels = util.importExcel(file.getInputStream());
        System.out.println(tCostExcels);
        String operName = getUsername();
        String message = tCostService.importCost(tCostExcels, updateSupport, operName,milestoneId);
        return success(message);

    }
}
