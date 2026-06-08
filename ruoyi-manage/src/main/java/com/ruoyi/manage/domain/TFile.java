package com.ruoyi.manage.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 【请填写功能名称】对象 t_file
 *
 * @author ruoyi
 * @date 2024-10-16
 */
public class TFile extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 文件id
     */
    private String id;

    /**
     * 文件名字
     */
    @Excel(name = "文件名字")
    private String name;

    /**
     * 文件路径
     */
    @Excel(name = "文件路径")
    private String filePath;

    /**
     * 文件类型（1：需求文档，2：合同发票，3. 其他）
     */
    @Excel(name = "文件类型", readConverterExp = "文件类型（1：需求文档，2：合同发票，3. 其他")
    private Long fileType;

    /**
     * 项目id
     */
    @Excel(name = "项目id")
    private String projectId;

    /**
     * 里程碑id
     */
    @Excel(name = "里程碑id")
    private String milestoneId;

    /**
     * 项目名称
     */
    @Excel(name = "项目名称")
    private String projectName;

    /**
     * 里程碑名称
     */
    @Excel(name = "里程碑名称")
    private String milestoneName;

    /**
     * 文件备注
     */
    @Excel(name = "文件备注")
    private String des;

    /**
     * 是否删除
     */
    @Excel(name = "是否删除")
    private int isDelete;

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFileType(Long fileType) {
        this.fileType = fileType;
    }

    public Long getFileType() {
        return fileType;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setMilestoneId(String milestoneId) {
        this.milestoneId = milestoneId;
    }

    public String getMilestoneId() {
        return milestoneId;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setMilestoneName(String milestoneName) {
        this.milestoneName = milestoneName;
    }

    public String getMilestoneName() {
        return milestoneName;
    }

    public void setDes(String des) {
        this.des = des;
    }

    public String getDes() {
        return des;
    }

    public void setIsDelete(int isDelete) {
        this.isDelete = isDelete;
    }

    public int getIsDelete() {
        return isDelete;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("name", getName())
                .append("filePath", getFilePath())
                .append("fileType", getFileType())
                .append("projectId", getProjectId())
                .append("milestoneId", getMilestoneId())
                .append("projectName", getProjectName())
                .append("milestoneName", getMilestoneName())
                .append("des", getDes())
                .append("isDelete", getIsDelete())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
