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
import com.ruoyi.manage.service.ITProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

import static com.ruoyi.common.utils.SecurityUtils.getUsername;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-16
 */
@Service
public class TProjectServiceImpl extends ServiceImpl<TProjectMapper, TProject> implements ITProjectService {
    @Autowired
    private TProjectMapper tProjectMapper;

    @Autowired
    private TCostMapper tCostMapper;

    @Autowired
    private TMilestoneMapper tMilestoneMapper;

    @Autowired
    private TFileMapper tFileMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public TProject selectTProjectById(String id) {
        return tProjectMapper.selectTProjectById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param tProject 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<TProject> selectTProjectList(TProject tProject) {
        return tProjectMapper.selectTProjectList(tProject);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param tProject 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertTProject(TProject tProject) throws ExceptionMessage {
        if(tProject.getName() == null ){
            throw new ExceptionMessage("项目名称必填！");
        }
        int count = tProjectMapper.countProjectName(tProject.getName());
        if (count > 0) {
            throw new ExceptionMessage("项目名称已存在: " + tProject.getName());
        }
        String id = IdUtils.simpleUUID();
        tProject.setId(id);
        tProject.setAmount(BigDecimal.ZERO);
        tProject.setCost(BigDecimal.ZERO);
        String username = getUsername();
        tProject.setCreateBy(username);
        tProject.setUpdateBy(username);
        tProject.setUpdateTime(DateUtils.getNowDate());
        tProject.setIsDelete(0);
        tProject.setCreateTime(DateUtils.getNowDate());
        return tProjectMapper.insertTProject(tProject);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param tProject 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateTProject(TProject tProject) throws ExceptionMessage {
        if(tProject.getName() == null ){
            throw new ExceptionMessage("项目名称必填！");
        }
        int count = tProjectMapper.countProjectNameExceptSelf(tProject);
        if (count > 0) {
            throw new ExceptionMessage("项目名称已存在: " + tProject.getName());
        }
        String username = getUsername();
        tProject.setUpdateBy(username);
        tProject.setUpdateTime(DateUtils.getNowDate());
        return tProjectMapper.updateTProject(tProject);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    @Transactional(timeout = 30, isolation = Isolation.READ_UNCOMMITTED, propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
    public int deleteTProjectByIds(String[] ids) {
        tCostMapper.deleteTCostByProjectIds(ids);
        tFileMapper.deleteTFileByProjectIds(ids);
        tMilestoneMapper.deleteTMilestoneByProjectIds(ids);
        return tProjectMapper.deleteTProjectByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteTProjectById(String id) {
        if(id == null){
            return 0;
        }
        return tProjectMapper.deleteTProjectById(id);
    }

    /**
     * 计算项目成本
     *
     * @param id 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int countTProjectCost(String id) {
        if(id == null){
            return 0;
        }
        List<TCost> tCostList = tCostMapper.selectProjectCostByProjectId(id);
        BigDecimal count = BigDecimal.ZERO;
        for (TCost tCost : tCostList) {
            count = count.add(tCost.getAmount());
        }
        TProject tProject = tProjectMapper.selectTProjectById(id);
        tProject.setCost(count);
        return tProjectMapper.updateTProject(tProject);
    }

    /**
     * 计算项目金额
     *
     * @param id 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int countTProjectAmount(String id) {
        if(id == null){
            return 0;
        }
        List<TMilestone> tMilestoneList = tMilestoneMapper.selectByProjectId(id);
        BigDecimal count = BigDecimal.ZERO;
        for (TMilestone tMilestone : tMilestoneList) {
            count = count.add(tMilestone.getContractPrice());
        }
        TProject tProject = tProjectMapper.selectTProjectById(id);
        tProject.setAmount(count);
        return tProjectMapper.updateTProject(tProject);
    }

    @Override
    public List<TProject> selectProjectAll() {
        return tProjectMapper.selectProjectAll();
    }

}
