package com.ruoyi.manage.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.ExceptionMessage;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.manage.domain.TCost;
import com.ruoyi.manage.domain.TMilestone;
import com.ruoyi.manage.domain.TProject;
import com.ruoyi.manage.mapper.TCostMapper;
import com.ruoyi.manage.mapper.TFileMapper;
import com.ruoyi.manage.mapper.TMilestoneMapper;
import com.ruoyi.manage.mapper.TProjectMapper;
import com.ruoyi.manage.service.ITMilestoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static com.ruoyi.common.utils.SecurityUtils.getUsername;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-16
 */
@Service
public class TMilestoneServiceImpl extends ServiceImpl<TMilestoneMapper, TMilestone> implements ITMilestoneService {
    @Autowired
    private TMilestoneMapper tMilestoneMapper;

    @Autowired
    private TProjectMapper tProjectMapper;

    @Autowired
    private TCostMapper tCostMapper;

    @Autowired
    private TFileMapper tFileMapper;

    @Autowired
    private TProjectServiceImpl tProjectService;

    @Autowired
    private TCostServiceImpl tCostService;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public TMilestone selectTMilestoneById(String id) {
        if(id == null){
            return null;
        }
        return tMilestoneMapper.selectTMilestoneById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param tMilestone 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<TMilestone> selectTMilestoneList(TMilestone tMilestone) {
        return tMilestoneMapper.selectTMilestoneList(tMilestone);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param tMilestone 【请填写功能名称】
     * @return 结果
     */
    @Override
    @Transactional(timeout = 30, isolation = Isolation.READ_UNCOMMITTED, propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
    public int insertTMilestone(TMilestone tMilestone) throws ExceptionMessage {
        if(tMilestone == null){
            return 0;
        }
        String id = IdUtils.simpleUUID();
        tMilestone.setId(id);
        List<String> milestoneNameList = tMilestoneMapper.selectTMilestoneNameList(tMilestone);
        if (milestoneNameList.contains(tMilestone.getName())) {
            throw new ExceptionMessage("里程碑名称已存在: " + tMilestone.getName());
        }
        TProject tProject = tProjectMapper.selectTProjectById(tMilestone.getProjectId());
        BigDecimal amount = tProject.getAmount().add(tMilestone.getContractPrice());
        tProject.setAmount(amount);
        tProjectMapper.updateTProject(tProject);
        tMilestone.setProjectName(tProject.getName());
        String username = getUsername();
        tMilestone.setHeadName(username);
        tMilestone.setCost(BigDecimal.ZERO);
        tMilestone.setIsDelete(0);
        tMilestone.setCreateBy(username);
        tMilestone.setCreateTime(DateUtils.getNowDate());
        tMilestone.setUpdateBy(username);
        tMilestone.setUpdateTime(DateUtils.getNowDate());
        return tMilestoneMapper.insertTMilestone(tMilestone);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param tMilestone 【请填写功能名称】
     * @return 结果
     */
    @Override
    @Transactional(timeout = 30, isolation = Isolation.READ_UNCOMMITTED, propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
    public int updateTMilestone(TMilestone tMilestone) throws ExceptionMessage {
        if(tMilestone == null){
            return 0;
        }
        List<String> milestoneNameList = tMilestoneMapper.selectTMilestoneNameList(tMilestone);
        if (milestoneNameList.contains(tMilestone.getName())) {
            throw new ExceptionMessage("里程碑名称已存在: " + tMilestone.getName());
        }
        String username = getUsername();
        tMilestone.setUpdateBy(username);
        tMilestone.setUpdateTime(DateUtils.getNowDate());
        tMilestoneMapper.updateTMilestone(tMilestone);
        tProjectService.countTProjectCost(tMilestone.getProjectId());
        return tProjectService.countTProjectAmount(tMilestone.getProjectId());
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    @Transactional(timeout = 30, isolation = Isolation.READ_UNCOMMITTED, propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
    public int deleteTMilestoneByIds(String[] ids) {
        List<TMilestone> tMilestones = tMilestoneMapper.selectTMilestonesByIds(ids);
        List<String> projectIds = tMilestones.stream().map(TMilestone::getProjectId).collect(Collectors.toList());
        List<TProject> tProjects = tProjectMapper.selectProjectsByIds(projectIds);
        for (TProject tProject : tProjects) {
            for (TMilestone tMilestone : tMilestones) {
                if (tProject.getId().equals(tMilestone.getProjectId())) {
                    BigDecimal amount = tProject.getAmount().subtract(tMilestone.getContractPrice());
                    tProject.setAmount(amount);
                    BigDecimal cost = tProject.getCost().subtract(tMilestone.getCost());
                    tProject.setCost(cost);
                }
            }
        }
        tProjectMapper.updateProjects(tProjects);
        tCostMapper.deleteTCostByMilestoneIds(ids);
        tFileMapper.deleteTFileByMilestoneIds(ids);
        return tMilestoneMapper.deleteTMilestoneByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteTMilestoneById(String id) {
        return tMilestoneMapper.deleteTMilestoneById(id);
    }

    @Override
    public List<TMilestone> selectTMilestoneByProjectId(String projectId) {
        if (projectId == null) {
            return null;
        }
        return tMilestoneMapper.selectByProjectId(projectId);
    }

    @Override
    public int countTMilestoneCost(String id) {
        TMilestone tMilestone = tMilestoneMapper.selectTMilestoneById(id);
        List<TCost> tCostList = tCostMapper.getCostByMilestoneId(id);
        BigDecimal account = BigDecimal.ZERO;
        for(TCost tCost : tCostList){
            BigDecimal bigDecimal = tCost.getAmount();
            account  =  account.add(bigDecimal);
        }
        tMilestone.setCost(account);
        return tMilestoneMapper.updateTMilestone(tMilestone);
    }

    @Override
    public List<String> selectMilestoneNameList() {
       List<TMilestone> milestones = tMilestoneMapper.selectTMilestonesAll();
       List<String> nameList = milestones.stream().map(TMilestone::getName).collect(Collectors.toList());
       return nameList;
    }

    @Override
    public List<TMilestone> pieDataList(TCost tCost) {
        if(tCost == null){
            return new ArrayList<>();
        }
        List<TCost> tCostList = tCostMapper.selectTCostList(tCost);
        if(tCostList.isEmpty()){
            return new ArrayList<>();
        }
        String[] milestoneIds = tCostList.stream().map(TCost::getMilestoneId).toArray(String[]::new);
        return tMilestoneMapper.selectTMilestonesByIds(milestoneIds);
    }

}
