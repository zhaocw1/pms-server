package com.ruoyi.manage.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.bean.BeanValidators;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.manage.domain.TCost;
import com.ruoyi.manage.domain.TCostExcel;
import com.ruoyi.manage.domain.TMilestone;
import com.ruoyi.manage.domain.TProject;
import com.ruoyi.manage.mapper.TCostMapper;
import com.ruoyi.manage.mapper.TMilestoneMapper;
import com.ruoyi.manage.mapper.TProjectMapper;
import com.ruoyi.manage.service.ITCostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDate;
import java.util.Date;

import static com.ruoyi.common.utils.SecurityUtils.getUsername;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-16
 */
@Service
public class TCostServiceImpl extends ServiceImpl<TCostMapper, TCost> implements ITCostService {
    @Autowired
    private TCostMapper tCostMapper;

    @Autowired
    private TProjectMapper tProjectMapper;

    @Autowired
    private TMilestoneMapper tMilestoneMapper;

    @Autowired
    private TProjectServiceImpl tProjectService;

    @Autowired
    private TMilestoneServiceImpl tMilestoneService;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public TCost selectTCostById(String id) {
        return tCostMapper.selectTCostById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param tCost 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<TCost> selectTCostList(TCost tCost) {
        return tCostMapper.selectTCostList(tCost);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param tCost 【请填写功能名称】
     * @return 结果
     */
    @Override
    @Transactional(timeout = 30, isolation = Isolation.READ_UNCOMMITTED, propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
    public int insertTCost(TCost tCost) {
        if (tCost == null) {
            return 0;
        }
        if (tCost.getProjectId() == null) {
            return 0;
        }
        String id = IdUtils.simpleUUID();
        TProject tProject = tProjectMapper.selectTProjectById(tCost.getProjectId());
        tCost.setProjectName(tProject.getName());
        String username = getUsername();
        tCost.setId(id);
        tCost.setIsDelete(0);
        tCost.setCreateTime(DateUtils.getNowDate());
        tCost.setCreateBy(username);
        tCost.setUpdateTime(DateUtils.getNowDate());
        tCost.setUpdateBy(username);
        tCostMapper.insertTCost(tCost);
        tProjectService.countTProjectCost(tCost.getProjectId());
        return tMilestoneService.countTMilestoneCost(tCost.getMilestoneId());
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param tCost 【请填写功能名称】
     * @return 结果
     */
    @Override
    @Transactional(timeout = 30, isolation = Isolation.READ_UNCOMMITTED, propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
    public int updateTCost(TCost tCost) {
        if (tCost == null) {
            return 0;
        }
        String username = getUsername();
        tCost.setUpdateTime(DateUtils.getNowDate());
        tCost.setUpdateBy(username);
        tCostMapper.updateTCost(tCost);
        tProjectService.countTProjectCost(tCost.getProjectId());
        return tMilestoneService.countTMilestoneCost(tCost.getMilestoneId());
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    @Transactional(timeout = 30, isolation = Isolation.READ_UNCOMMITTED, propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
    public int deleteTCostByIds(String[] ids) {
        List<TCost> tCostList = tCostMapper.selectTCostByIds(ids);
        List<String> milestoneIds = tCostList.stream().map(TCost::getMilestoneId).distinct().collect(Collectors.toList());
        List<String> projectIds = tCostList.stream().map(TCost::getProjectId).distinct().collect(Collectors.toList());
        tCostMapper.deleteTCostByIds(ids);
        if (milestoneIds.size() == 1) {
            tMilestoneService.countTMilestoneCost(milestoneIds.get(0));
        } else {
            return 0;
        }
        if (projectIds.size() == 1) {
            return tProjectService.countTProjectCost(projectIds.get(0));
        } else {
            return 0;
        }
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteTCostById(String id) {
        return tCostMapper.deleteTCostById(id);
    }

    @Override
    public List<TCost> getCostByMilestoneId(String milestoneId) {
        if (milestoneId == null) {
            return null;
        }
        return tCostMapper.getCostByMilestoneId(milestoneId);
    }

    @Override
    public List<Long> costTypeList(String milestoneId) {
        List<TCost> costList = tCostMapper.getCostByMilestoneId(milestoneId);
        List<Long> costTypes = costList.stream().map(TCost::getCostType).distinct().collect(Collectors.toList());
        List<String> list = new ArrayList<>();
        for (Long type : costTypes) {
            if (type == 1) {
                list.add("人力成本");
            }
            if (type == 2) {
                list.add("物料成本");
            }
            if (type == 3) {
                list.add("差旅费用");
            }
            if (type == 4) {
                list.add("其他费用");
            }
        }
        return costTypes;
    }

    @Override
    public BigDecimal[] getLineDataList(TCost tCost) {
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//        Date jan2024 = sdf.parse("2024-01-01");
//        Date feb2024 = sdf.parse("2024-02-01");
//        Date mar2024 = sdf.parse("2024-03-01");
//        Date apr2024 = sdf.parse("2024-04-01");
//        Date may2024 = sdf.parse("2024-05-01");
//        Date jun2024 = sdf.parse("2024-06-01");
//        Date jul2024 = sdf.parse("2024-07-01");
//        Date aug2024 = sdf.parse("2024-08-01");
//        Date sep2024 = sdf.parse("2024-09-01");
//        Date oct2024 = sdf.parse("2024-10-01");
//        Date nov2024 = sdf.parse("2024-11-01");
//        Date dec2024 = sdf.parse("2024-12-01");
//        List<TCost> tCostList = tCostMapper.selectTCostList(tCost);
//        Date[] monthStarts = {
//                sdf.parse("2024-01-01"), sdf.parse("2024-02-01"), sdf.parse("2024-03-01"),
//                sdf.parse("2024-04-01"), sdf.parse("2024-05-01"), sdf.parse("2024-06-01"),
//                sdf.parse("2024-07-01"), sdf.parse("2024-08-01"), sdf.parse("2024-09-01"),
//                sdf.parse("2024-10-01"), sdf.parse("2024-11-01"), sdf.parse("2024-12-01")
//        };
//
//        for(TCost cost : tCostList) {
//
//            Date actualDate = tCost.getActualDate();
//            // 遍历月份起始日期数组
//            for (int i = 0; i < monthStarts.length; i++) {
//                Date start = monthStarts[i];
//                Date end = (i < monthStarts.length - 1) ? monthStarts[i + 1] : new Date(start.getTime() + (long) (31 * 24 * 60 * 60 * 1000)); // 假设每月31天（这里应该更精确，但为简化起见）
//                end.setTime(end.getTime() - 1); // 设置为月末的最后一天23:59:59（更精确的做法是使用Calendar设置到月末的最后一秒）
//
//                if (actualDate.compareTo(start) >= 0 && actualDate.compareTo(end) <= 0) {
//                    // 返回月份名称或索引，这里返回月份名称的示例
//                    String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
//
//                }
//            }
//        }
        // 使用 DateTimeFormatter 替代 SimpleDateFormat，因为 LocalDate 需要它
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate jan2024 = LocalDate.parse("2024-01-01", formatter);
        LocalDate[] monthStarts = {
                jan2024.withDayOfMonth(1).plusMonths(0),
                jan2024.withDayOfMonth(1).plusMonths(1),
                jan2024.withDayOfMonth(1).plusMonths(2),
                jan2024.withDayOfMonth(1).plusMonths(3),
                jan2024.withDayOfMonth(1).plusMonths(4),
                jan2024.withDayOfMonth(1).plusMonths(5),
                jan2024.withDayOfMonth(1).plusMonths(6),
                jan2024.withDayOfMonth(1).plusMonths(7),
                jan2024.withDayOfMonth(1).plusMonths(8),
                jan2024.withDayOfMonth(1).plusMonths(9),
                jan2024.withDayOfMonth(1).plusMonths(10),
                jan2024.withDayOfMonth(1).plusMonths(11)
        };

        List<TCost> tCostList = tCostMapper.selectTCostList(tCost);

        // 使用 Map 存储每个月的总成本
        Map<LocalDate, BigDecimal> monthlyCosts = new HashMap<>();
        for (LocalDate monthStart : monthStarts) {
            monthlyCosts.put(monthStart, BigDecimal.ZERO);
        }

        for (TCost cost : tCostList) {
            Date date = cost.getActualDate();
            ZoneId zoneId = ZoneId.systemDefault();
            ZonedDateTime zonedDateTime = date.toInstant().atZone(zoneId);
            LocalDate actualDate = zonedDateTime.toLocalDate();
            LocalDate monthStart = actualDate.withDayOfMonth(1);
            BigDecimal amount = cost.getAmount();
            BigDecimal currentMonthlyTotal = monthlyCosts.get(monthStart);
            if (currentMonthlyTotal == null) {
                currentMonthlyTotal = new BigDecimal("0");  // 假设有合适的BigDecimal构造函数
            }
            monthlyCosts.put(monthStart, currentMonthlyTotal.add(amount));
        }

        // 将 Map 中的值转换为 BigDecimal[] 数组
        BigDecimal[] result = new BigDecimal[monthlyCosts.size()];
        int index = 0;
        for (BigDecimal total : monthlyCosts.values()) {
            result[index++] = total;
        }

        return result;
    }

    @Override
    public List<TCost> getBarDataList(List<TCost> tCostList) {
        List<Long> costTypes = new ArrayList<>();
        List<String> milestoneIds = new ArrayList<>();
        for (TCost tCost : tCostList) {
            if (tCost.getCostType() != null) {
                costTypes.add(tCost.getCostType());
            }
            if (tCost.getMilestoneId() != null && !tCost.getMilestoneId().trim().isEmpty()) {
                milestoneIds.add(tCost.getMilestoneId());
            }
        }
        if (milestoneIds.isEmpty()) {
            return new ArrayList<>();
        }
        if (costTypes.isEmpty()) {
            return tCostMapper.getBarDataListByMilestoneIds(milestoneIds);
        } else {
            return tCostMapper.getBarDataListByCost(tCostList);
        }

    }

    @Override
    public void importTemplate(HttpServletResponse response) {
        File file = new File("D:\\ZCW\\Downloads\\成本录入_模板.xlsx");
        if (!file.exists()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        try {
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment; filename=\"" + "成本录入_模板.xlsx" + "\"");
            Files.copy(Paths.get("D:\\ZCW\\Downloads\\成本录入_模板.xlsx"), response.getOutputStream());
            response.flushBuffer();
        } catch (IOException e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 导入用户数据
     *
     * @param tCostExcels     用户数据列表
     * @param isUpdateSupport 是否更新支持，如果已存在，则进行更新数据
     * @param operName        操作用户
     * @return 结果
     */
    @Override
    public String importCost(List<TCostExcel> tCostExcels, Boolean isUpdateSupport, String operName, String milestoneId) {
        if (StringUtils.isNull(tCostExcels) || tCostExcels.isEmpty()) {
            throw new ServiceException("导入成本数据不能为空！");
        }
        int successNum = 0;
        int failureNum = 0;
        StringBuilder successMsg = new StringBuilder();
        StringBuilder failureMsg = new StringBuilder();
        if (milestoneId == null) {
            return null;
        }
        TMilestone tMilestone = tMilestoneMapper.selectTMilestoneById(milestoneId);
        List<TCost> tCostList = tCostMapper.getCostByMilestoneId(milestoneId);
        List<String> ids = tCostList.stream().map(TCost::getId).collect(Collectors.toList());
        for (TCostExcel tCostExcel : tCostExcels) {
            try {
                if (!isUpdateSupport) {
                    if (tCostExcel.getCostType() == null ||
                            ((!Objects.equals(tCostExcel.getCostType(), "人力成本")) &&
                                    (!Objects.equals(tCostExcel.getCostType(), "物料成本")) &&
                                    (!Objects.equals(tCostExcel.getCostType(), "差旅费用")) &&
                                    (!Objects.equals(tCostExcel.getCostType(), "其他费用")))) {
                        failureNum++;
                        failureMsg.append("<br/>第" + failureNum + "条数据导入失败,成本类型无效");
                        continue;
                    } else if ((Objects.equals(tCostExcel.getCostType(), "人力成本"))) {
                        if (tCostExcel.getManDay() == null) {
                            failureNum++;
                            failureMsg.append("<br/>第" + failureNum + "条数据导入失败,人/天无效");
                            continue;
                        } else if (tCostExcel.getAmount() != null) {
                            BigDecimal manPrice = tMilestone.getHumanPrice();
                            BigDecimal manDay = BigDecimal.valueOf(tCostExcel.getManDay());
                            if (!tCostExcel.getAmount().equals(manPrice.multiply(manDay))) {
                                failureNum++;
                                failureMsg.append("<br/>第" + failureNum + "条数据导入失败,人天与金额不匹配");
                                continue;
                            }
                        }
                    } else {
                        if (tCostExcel.getManDay() != null) {
                            failureNum++;
                            failureMsg.append("<br/>第" + failureNum + "条数据导入失败，成本类型不为人力成本不需要填人天");
                            continue;
                        }
                        if (tCostExcel.getAmount() == null) {
                            failureNum++;
                            failureMsg.append("<br/>第" + failureNum + "条数据导入失败,金额无效");
                            continue;
                        }
                    }
                    if (tCostExcel.getActualDate() == null) {
                        failureNum++;
                        failureMsg.append("<br/>第" + failureNum + "条数据导入失败,实际日期无效");
                        continue;
                    }
                    TCost tCost = new TCost();
                    if ((Objects.equals(tCostExcel.getCostType(), "人力成本"))) {
                        tCost.setCostType(1L);
                        BigDecimal manPrice = tMilestone.getHumanPrice();
                        BigDecimal manDay = BigDecimal.valueOf(tCostExcel.getManDay());
                        tCost.setAmount(manPrice.multiply(manDay));
                        tCost.setManDay(tCostExcel.getManDay());
                    }
                    if ((Objects.equals(tCostExcel.getCostType(), "物料成本"))) {
                        tCost.setCostType(2L);
                        tCost.setAmount(tCostExcel.getAmount());
                        tCost.setManDay(0L);
                    }
                    if ((Objects.equals(tCostExcel.getCostType(), "差旅费用"))) {
                        tCost.setCostType(3L);
                        tCost.setAmount(tCostExcel.getAmount());
                        tCost.setManDay(0L);
                    }
                    if ((Objects.equals(tCostExcel.getCostType(), "其他费用"))) {
                        tCost.setCostType(4L);
                        tCost.setAmount(tCostExcel.getAmount());
                        tCost.setManDay(0L);
                    }
                    tCost.setMilestoneId(tMilestone.getId());
                    tCost.setMilestoneName(tMilestone.getName());
                    tCost.setDescription(tCostExcel.getDescription());
                    tCost.setActualDate(tCostExcel.getActualDate());
                    tCost.setProjectId(tMilestone.getProjectId());
                    tCost.setProjectName(tMilestone.getProjectName());
                    if (1 > insertTCost(tCost)) {
                        failureNum++;
                        failureMsg.append("<br/>第" + failureNum + "条数据导入失败");
                        continue;
                    }
                    successNum++;
                    successMsg.append("<br/>第" + successNum + "条数据导入成功");
                } else {
                    if (tCostExcel.getCostType() == null ||
                            ((!Objects.equals(tCostExcel.getCostType(), "人力成本")) &&
                                    (!Objects.equals(tCostExcel.getCostType(), "物料成本")) &&
                                    (!Objects.equals(tCostExcel.getCostType(), "差旅费用")) &&
                                    (!Objects.equals(tCostExcel.getCostType(), "其他费用")))) {
                        failureNum++;
                        failureMsg.append("<br/>第" + failureNum + "条数据导入失败,成本类型无效");
                        continue;
                    } else if ((Objects.equals(tCostExcel.getCostType(), "人力成本"))) {
                        if (tCostExcel.getManDay() == null) {
                            failureNum++;
                            failureMsg.append("<br/>第" + failureNum + "条数据导入失败,人/天无效");
                            continue;
                        } else if (tCostExcel.getAmount() != null) {
                            BigDecimal manPrice = tMilestone.getHumanPrice();
                            BigDecimal manDay = BigDecimal.valueOf(tCostExcel.getManDay());
                            if (!tCostExcel.getAmount().equals(manPrice.multiply(manDay))) {
                                failureNum++;
                                failureMsg.append("<br/>第" + failureNum + "条数据导入失败,人天与金额不匹配");
                                continue;
                            }
                        }
                    } else {
                        if (tCostExcel.getManDay() != null) {
                            failureNum++;
                            failureMsg.append("<br/>第" + failureNum + "条数据导入失败，成本类型不为人力成本不需要填人天");
                            continue;
                        }
                        if (tCostExcel.getAmount() == null) {
                            failureNum++;
                            failureMsg.append("<br/>第" + failureNum + "条数据导入失败,金额无效");
                            continue;
                        }
                    }
                    if (tCostExcel.getActualDate() == null) {
                        failureNum++;
                        failureMsg.append("<br/>第" + failureNum + "条数据导入失败,实际日期无效");
                        continue;
                    }
                    TCost tCost = new TCost();
                    if ((Objects.equals(tCostExcel.getCostType(), "人力成本"))) {
                        tCost.setCostType(1L);
                        BigDecimal manPrice = tMilestone.getHumanPrice();
                        BigDecimal manDay = BigDecimal.valueOf(tCostExcel.getManDay());
                        tCost.setAmount(manPrice.multiply(manDay));
                        tCost.setManDay(tCostExcel.getManDay());
                    }
                    if ((Objects.equals(tCostExcel.getCostType(), "物料成本"))) {
                        tCost.setCostType(2L);
                        tCost.setAmount(tCostExcel.getAmount());
                        tCost.setManDay(0L);
                    }
                    if ((Objects.equals(tCostExcel.getCostType(), "差旅费用"))) {
                        tCost.setCostType(3L);
                        tCost.setAmount(tCostExcel.getAmount());
                        tCost.setManDay(0L);
                    }
                    if ((Objects.equals(tCostExcel.getCostType(), "其他费用"))) {
                        tCost.setCostType(4L);
                        tCost.setAmount(tCostExcel.getAmount());
                        tCost.setManDay(0L);
                    }
                    tCost.setMilestoneId(tMilestone.getId());
                    tCost.setMilestoneName(tMilestone.getName());
                    tCost.setDescription(tCostExcel.getDescription());
                    tCost.setActualDate(tCostExcel.getActualDate());
                    tCost.setProjectId(tMilestone.getProjectId());
                    tCost.setProjectName(tMilestone.getProjectName());
                    tCostMapper.deleteTCostIds(ids);
                    if (1 > insertTCost(tCost)) {
                        failureNum++;
                        failureMsg.append("<br/>第" + failureNum + "条数据更新失败");
                        continue;
                    }
                    successNum++;
                    successMsg.append("<br/>第" + successNum + "条数据插入成功");
                }
            } catch (Exception e) {
                failureNum++;
                String msg = "<br/>第" + failureNum + "条数据导入失败";
                failureMsg.append(msg + e.getMessage());
                log.error(msg, e);
            }
        }
        tProjectService.countTProjectCost(tMilestone.getProjectId());
        tMilestoneService.countTMilestoneCost(tMilestone.getId());
        if (failureNum > 0) {
            failureMsg.insert(0, "很抱歉，导入失败！共 " + failureNum + " 条数据格式不正确，错误如下：");
            throw new ServiceException(failureMsg.toString());
        } else {
            successMsg.insert(0, "恭喜您，数据已全部导入成功！共 " + successNum + " 条，数据如下：");
        }
        return successMsg.toString();
    }
}
