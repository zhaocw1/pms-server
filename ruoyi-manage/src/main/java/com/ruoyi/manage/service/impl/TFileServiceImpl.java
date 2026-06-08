package com.ruoyi.manage.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.common.utils.DateUtils;
import com.ruoyi.common.utils.uuid.IdUtils;
import com.ruoyi.manage.domain.TFile;
import com.ruoyi.manage.domain.TProject;
import com.ruoyi.manage.mapper.TFileMapper;
import com.ruoyi.manage.mapper.TProjectMapper;
import com.ruoyi.manage.service.ITFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static com.ruoyi.common.utils.SecurityUtils.getUsername;

/**
 * 【请填写功能名称】Service业务层处理
 *
 * @author ruoyi
 * @date 2024-10-16
 */
@Service
public class TFileServiceImpl extends ServiceImpl<TFileMapper, TFile> implements ITFileService {
    @Autowired
    private TFileMapper tFileMapper;

    @Value("${ruoyi.upload.path}")
    private String uploadPath;

    @Autowired
    private TProjectMapper tProjectMapper;

    /**
     * 查询【请填写功能名称】
     *
     * @param id 【请填写功能名称】主键
     * @return 【请填写功能名称】
     */
    @Override
    public TFile selectTFileById(String id) {
        return tFileMapper.selectTFileById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     *
     * @param tFile 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<TFile> selectTFileList(TFile tFile) {
        return tFileMapper.selectTFileList(tFile);
    }

    /**
     * 新增【请填写功能名称】
     *
     * @param tFile 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertTFile(TFile tFile) {
        if (tFile.getProjectId() != null) {
            TProject tProject = tProjectMapper.selectTProjectById(tFile.getProjectId());
            tFile.setProjectName(tProject.getName());
        }
        String id = IdUtils.simpleUUID();
        tFile.setId(id);
        tFile.setIsDelete(0);
        String operName = getUsername();
        tFile.setCreateBy(operName);
        tFile.setUpdateBy(operName);
        tFile.setUpdateTime(DateUtils.getNowDate());
        tFile.setCreateTime(DateUtils.getNowDate());
        tFile.setCreateTime(DateUtils.getNowDate());
        return tFileMapper.insertTFile(tFile);
    }

    /**
     * 修改【请填写功能名称】
     *
     * @param tFile 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateTFile(TFile tFile) {
        if (tFile.getProjectId() != null) {
            TProject tProject = tProjectMapper.selectTProjectById(tFile.getProjectId());
            tFile.setProjectName(tProject.getName());
        }
        tFile.setUpdateTime(DateUtils.getNowDate());
        return tFileMapper.updateTFile(tFile);
    }

    /**
     * 批量删除【请填写功能名称】
     *
     * @param ids 需要删除的【请填写功能名称】主键
     * @return 结果
     */
    @Override
    @Transactional(timeout = 30, isolation = Isolation.READ_UNCOMMITTED, propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
    public int deleteTFileByIds(String[] ids) {
        List<TFile> tFileList = tFileMapper.selectTFilesByIds(ids);
        for (TFile tFile : tFileList) {
            String fileDeletePath = uploadPath + File.separator + tFile.getName();
            File fileDelete = new File(fileDeletePath);
            if (fileDelete.exists()) {
                fileDelete.delete();
            }
        }
        return tFileMapper.deleteTFileByIds(ids);
    }

    /**
     * 删除【请填写功能名称】信息
     *
     * @param id 【请填写功能名称】主键
     * @return 结果
     */
    @Override
    public int deleteTFileById(String id) {
        return tFileMapper.deleteTFileById(id);
    }

    @Override
    public List<TFile> selectTFileListByProjectId(String projectId) {
        if (projectId == null) {
            return null;
        }
        return tFileMapper.selectTFileListByProjectId(projectId);
    }

    @Override
    @Transactional(timeout = 30, isolation = Isolation.READ_UNCOMMITTED, propagation = Propagation.REQUIRED, rollbackFor = {Exception.class})
    public Map<String, Object> uploadFile(MultipartFile file, Map<String, String> formData) {
        Map<String, Object> result = new HashMap<>();
        if (file.isEmpty()) {
            result.put("code", 1);
            result.put("message", "文件为空");
            return result;
        }
        String fileId = formData.get("id");
        TFile old = new TFile();
        if (fileId.equals("null") || formData.isEmpty()) {
            fileId = null;
        } else {
            old = tFileMapper.selectTFileById(fileId);
        }
        if (old.getId() != null) {
            String fileDeletePath = uploadPath + File.separator + old.getName();
            File fileDelete = new File(fileDeletePath);
            if (fileDelete.exists()) {
                fileDelete.delete();
            }
        }
        // 获取文件名并处理可能的重名问题
        String fileName = file.getOriginalFilename();
        String filePath = uploadPath + File.separator + fileName;
        String username = getUsername();
        File dest = new File(filePath);
        int count = 1;
        String tempFileName;
        while (dest.exists()) {
            tempFileName = fileName.substring(0, fileName.lastIndexOf(".")) + "(" + count + ")" + fileName.substring(fileName.lastIndexOf("."));
            filePath = uploadPath + File.separator + tempFileName;
            dest = new File(filePath);
            count++;
        }
        String fileType = formData.get("fileType");
        if (fileType.equals("null")) {
            fileType = " ";
        }
        String projectId = formData.get("projectId");
        if (projectId.equals("null")) {
            projectId = " ";
        }
        String milestoneId = formData.getOrDefault("milestoneId", ""); // 如果没有提供，则默认为0或null
        if (milestoneId.equals("null")) {
            milestoneId = " ";
        }
        String projectName = formData.get("projectName");
        if (projectName.equals("null")) {
            projectName = " ";
        }
        String milestoneName = formData.getOrDefault("milestoneName", "");
        if (milestoneName.equals("null")) {
            milestoneName = " ";
        }
        String des = formData.getOrDefault("des", "");
        if (des.equals("null")) {
            des = " ";
        }
        TFile tFile = new TFile();
        if (old.getId() != null) {
            old.setName(fileName);
            old.setFilePath(filePath);
            old.setFileType(Long.valueOf(fileType));
            old.setProjectId(projectId);
            old.setProjectName(projectName);
            old.setMilestoneId(milestoneId);
            old.setMilestoneName(milestoneName);
            old.setDes(des);
            old.setUpdateBy(username);
            old.setUpdateTime(DateUtils.getNowDate());
        } else {
            String id = IdUtils.simpleUUID();
            tFile.setId(id);
            tFile.setName(fileName);
            tFile.setFilePath(filePath);
            tFile.setFileType(Long.valueOf(fileType));
            tFile.setProjectId(projectId);
            if (tFile.getProjectId() != null) {
                TProject tProject = tProjectMapper.selectTProjectById(tFile.getProjectId());
                tFile.setProjectName(tProject.getName());
            }
            tFile.setMilestoneId(milestoneId);
            tFile.setMilestoneName(milestoneName);
            tFile.setDes(des);
            tFile.setIsDelete(0);
            tFile.setCreateBy(username);
            tFile.setUpdateBy(username);
            tFile.setUpdateTime(DateUtils.getNowDate());
            tFile.setCreateTime(DateUtils.getNowDate());
        }
        try {
            file.transferTo(dest);
            result.put("code", 0);
            result.put("message", "文件上传成功");
            result.put("filePath", filePath);
            if (fileId == null) {
                tFileMapper.insertTFile(tFile);
            } else {
                tFileMapper.updateTFile(old);
            }
        } catch (IOException e) {
            result.put("code", 1);
            result.put("message", "文件上传失败");
        }
        return result;
    }

    @Override
    public void downloadFile(@PathVariable String fileId, HttpServletResponse response) {
        if(fileId == null){
            return;
        }
        TFile tFile = tFileMapper.selectTFileById(fileId);
        String filePath = tFile.getFilePath();
        File file = new File(filePath);
        if (!file.exists()) {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        try {
            response.setContentType("application/octet-stream");
            response.setHeader("Content-Disposition", "attachment; filename=\"" + tFile.getName() + "\"");
            Files.copy(Paths.get(filePath), response.getOutputStream());
            response.flushBuffer();
        } catch (IOException e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
