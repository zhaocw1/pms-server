package com.ruoyi.manage.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ruoyi.manage.domain.TFile;

import java.util.List;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
public interface TFileMapper extends BaseMapper<TFile>
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public TFile selectTFileById(String id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param tFile 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<TFile> selectTFileList(TFile tFile);

    /**
     * 新增【请填写功能名称】
     * 
     * @param tFile 【请填写功能名称】
     * @return 结果
     */
    public int insertTFile(TFile tFile);

    /**
     * 修改【请填写功能名称】
     * 
     * @param tFile 【请填写功能名称】
     * @return 结果
     */
    public int updateTFile(TFile tFile);

    /**
     * 删除【请填写功能名称】
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteTFileById(String id);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTFileByIds(String[] ids);

    /**
     * 通过projectId查询File列表
     *
     * @param projectId 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<TFile> selectTFileListByProjectId(String projectId);
    /**
     * 通过文件名称删除
     *
     * @param name
     * @return 结果
     */
    public int deleteTFileByName(String name);

    /**
     * 查询【请填写功能名称】
     *
     * @param ids 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    public List<TFile> selectTFilesByIds(String[] ids);

    /**
     * 通过projectIds删除
     *
     * @param projectIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTFileByProjectIds(String[] projectIds);


    /**
     * milestoneIds
     *
     * @param milestoneIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTFileByMilestoneIds(String[] milestoneIds);

}
