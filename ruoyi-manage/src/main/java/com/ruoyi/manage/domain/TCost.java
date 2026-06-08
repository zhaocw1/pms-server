package com.ruoyi.manage.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 【请填写功能名称】对象 t_cost
 *
 * @author ruoyi
 * @date 2024-10-16
 */
public class TCost extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 成本id
     */
    private String id;

    /**
     * 项目id
     */
    private String projectId;

    /**
     * 里程碑id
     */
    private String milestoneId;


    /**
     * 成本类型（1：人力成本，2：物料成本，3：差旅费用，4：其他费用）
     */
//    @Excel(name = "成本类型", readConverterExp = "1=：人力成本，2：物料成本，3：差旅费用，4：其他费用")
    private Long costType;

    /**
     * 成本类型
     */
    @Excel(name = "成本类型")
    private String costTypeExcel;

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
     * 金额
     */
    @Excel(name = "金额")
    private BigDecimal amount;

    /**
     * 最小金额
     */
    private BigDecimal min;

    /**
     * 最大金额
     */
    private BigDecimal max;

    /**
     * 人天
     */
    @Excel(name = "人/天")
    private Long manDay;

    /**
     *  实际日期（yyyy-MM-dd）
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "实际日期", dateFormat = "yyyy-MM-dd")
    private Date actualDate;

    /** 日期开始 */
    private Date startTime;

    /** 日期结束 */

    private Date endTime;

    /**
     * 花费描述
     */
    @Excel(name = "花费描述")
    private String description;

    /**
     * 是否删除
     */
    private int isDelete;

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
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

    public void setCostType(Long costType) {
        this.costType = costType;
    }

    public Long getCostType() {
        return costType;
    }

    public void setCostTypeExcel(String costTypeExcel) {
        this.costTypeExcel = costTypeExcel;
    }

    public String getCostTypeExcel() {
        return costTypeExcel;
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

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setMin(BigDecimal min) {
        this.min = min;
    }

    public BigDecimal getMin() {
        return min;
    }

    public void setMax(BigDecimal max) {
        this.max = max;
    }

    public BigDecimal getMax() {
        return max;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setManDay(Long manDay) {
        this.manDay = manDay;
    }

    public Long getManDay() {
        return manDay;
    }
    public void setActualDate(Date actualDate)
    {
        this.actualDate = actualDate;
    }

    public Date getActualDate()
    {
        return actualDate;
    }

    public String getDescription() {
        return description;
    }

    public Date getStartTime()
    {
        return startTime;
    }
    public void setStartTime(Date startTimeEnd)
    {
        this.startTime = startTimeEnd;
    }
    public Date getEndTime()
    {
        return endTime;
    }
    public void setEndTime(Date endTime)
    {
        this.endTime = endTime;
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
                .append("projectId", getProjectId())
                .append("milestoneId", getMilestoneId())
                .append("costType", getCostType())
                .append("projectName", getProjectName())
                .append("milestoneName", getMilestoneName())
                .append("amount", getAmount())
                .append("manDay", getManDay())
                .append("description", getDescription())
                .append("actualDate", getActualDate())
                .append("startTime", getStartTime())
                .append("endTime", getEndTime())
                .append("isDelete", getIsDelete())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
