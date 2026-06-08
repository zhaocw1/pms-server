package com.ruoyi.manage.service;

import com.ruoyi.manage.domain.TFile;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * 【请填写功能名称】Service接口
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
public interface ITFileService 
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
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的【请填写功能名称】主键集合
     * @return 结果
     */
    public int deleteTFileByIds(String[] ids);

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    public int deleteTFileById(String id);

    /**
     * 通过projectId查询file列表
     *
     * @param projectId 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<TFile> selectTFileListByProjectId(String projectId);

    /**
     * 上传文件
     *
     * @param file 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public Map<String, Object> uploadFile(MultipartFile file,Map<String, String> formData);

    /**
     * 下载文件
     *
     * @param response 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public void downloadFile(@PathVariable String fileId, HttpServletResponse response);


}
