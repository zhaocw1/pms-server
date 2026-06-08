package com.ruoyi.manage.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 【请填写功能名称】对象 t_milestone
 *
 * @author ruoyi
 * @date 2024-10-16
 */
public class TMilestone extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private String id;

    /** 里程碑名称 */
    @Excel(name = "里程碑名称")
    private String name;

    /** 项目id */
    @Excel(name = "项目id")
    private String projectId;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String projectName;

    /** 里程碑状态（1：初步洽谈,，2：预算申报,，3：合同签署中，4：已下单，5：已付款） */
    @Excel(name = "里程碑状态", readConverterExp = "1=：初步洽谈,，2：预算申报,，3：合同签署中，4：已下单，5：已付款")
    private Long status;

    /** 交付日期（预计的里程碑交付日期，YYYY-MM-DD） */
    @Excel(name = "交付日期", readConverterExp = "预=计的里程碑交付日期，YYYY-MM-DD")
    private Date dueDate;

    /** 交付日期开始 */
    @Excel(name = "交付日期", readConverterExp = "预=计的里程碑交付日期，YYYY-MM-DD")
    private Date dueDateStart;


    /** 交付日期结束 */
    @Excel(name = "交付日期", readConverterExp = "预=计的里程碑交付日期，YYYY-MM-DD")
    private Date dueDateEnd;

    /** 启动日期（预计的里程碑启动日期，YYYY-MM-DD） */
    @Excel(name = "启动日期", readConverterExp = "预=计的里程碑启动日期，YYYY-MM-DD")
    private Date startTime;

    /** 启动日期开始 */
    @Excel(name = "启动日期开始", readConverterExp = "预=计的里程碑启动日期，YYYY-MM-DD")
    private Date startTimeStart;

    /** 启动日期结束 */
    @Excel(name = "启动日期结束", readConverterExp = "预=计的里程碑启动日期，YYYY-MM-DD")
    private Date startTimeEnd;

    /** 我方负责人名字 */
    @Excel(name = "我方负责人名字（客户对接人）")
    private String directorName;

    /** 甲方负责人名字 */
    @Excel(name = "甲方负责人名字")
    private String headName;

    /** 合同金额金额 */
    @Excel(name = "合同金额金额")
    private BigDecimal contractPrice;

    /** 合同类型（1：新需求，2：维保） */
    @Excel(name = "合同类型", readConverterExp = "1=：新需求，2：维保")
    private Long contractType;

    /** 人天单价（元）（例如：600；用于计算人力成本） */
    @Excel(name = "人天单价", readConverterExp = "元=")
    private BigDecimal humanPrice;

    /** 里程碑成本 */
    @Excel(name = "里程碑成本")
    private BigDecimal cost;

    /** 里程碑描述 */
    @Excel(name = "里程碑描述")
    private String description;

    /** 是否盈利：0：持平  1：盈利   2：亏损  */
    @Excel(name = "是否盈利")
    private Long isProfit;

    /** 是否删除 */
    @Excel(name = "是否删除")
    private int isDelete;

    public void setId(String id)
    {
        this.id = id;
    }

    public String getId()
    {
        return id;
    }
    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }
    public void setProjectId(String projectId)
    {
        this.projectId = projectId;
    }

    public String getProjectId()
    {
        return projectId;
    }
    public void setStatus(Long status)
    {
        this.status = status;
    }
    public void setProjectName(String projectName)
    {
        this.projectName = projectName;
    }
    public String getProjectName()
    {
        return projectName;
    }

    public Long getStatus()
    {
        return status;
    }
    public void setDueDate(Date dueDate)
    {
        this.dueDate = dueDate;
    }

    public Date getDueDate()
    {
        return dueDate;
    }
    public void setDueDateStart(Date dueDateStart)
    {
        this.dueDateStart = dueDateStart;
    }

    public Date getDueDateStart()
    {
        return dueDateStart;
    }
    public void setDueDateEnd(Date dueDateEnd)
    {
        this.dueDateEnd = dueDateEnd;
    }

    public Date getDueDateEnd()
    {
        return dueDateEnd;
    }

    public void setStartTime(Date startTime)
    {
        this.startTime = startTime;
    }

    public Date getStartTime()
    {
        return startTime;
    }
    public void setStartTimeStart(Date startTimeStart)
    {
        this.startTimeStart = startTimeStart;
    }

    public Date getStartTimeStart()
    {
        return startTimeStart;
    }
    public void setStartTimeEnd(Date startTimeEnd)
    {
        this.startTimeEnd = startTimeEnd;
    }
    public Date getStartTimeEnd()
    {
        return startTimeEnd;
    }
    public void setDirectorName(String directorName)
    {
        this.directorName = directorName;
    }

    public String getDirectorName()
    {
        return directorName;
    }
    public void setHeadName(String headName)
    {
        this.headName = headName;
    }

    public String getHeadName()
    {
        return headName;
    }
    public void setContractPrice(BigDecimal contractPrice)
    {
        this.contractPrice = contractPrice;
    }

    public BigDecimal getContractPrice()
    {
        return contractPrice;
    }
    public void setContractType(Long contractType)
    {
        this.contractType = contractType;
    }

    public Long getContractType()
    {
        return contractType;
    }
    public void setHumanPrice(BigDecimal humanPrice)
    {
        this.humanPrice = humanPrice;
    }
    public BigDecimal getHumanPrice()
    {
        return humanPrice;
    }
    public void setCost(BigDecimal cost)
    {
        this.cost = cost;
    }
    public BigDecimal getCost()
    {
        return cost;
    }
    public void setDescription(String description)
    {
        this.description = description;
    }

    public String getDescription()
    {
        return description;
    }
    public void setIsProfit(Long isProfit)
    {
        this.isProfit = isProfit;
    }
    public Long getIsProfit()
    {
        return isProfit;
    }
    public void setIsDelete(int isDelete)
    {
        this.isDelete = isDelete;
    }
    public int getIsDelete()
    {
        return isDelete;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("name", getName())
                .append("projectId", getProjectId())
                .append("projectName", getProjectName())
                .append("status", getStatus())
                .append("dueDate", getDueDate())
                .append("startTime", getStartTime())
                .append("directorName", getDirectorName())
                .append("headName", getHeadName())
                .append("contractPrice", getContractPrice())
                .append("contractType", getContractType())
                .append("humanPrice", getHumanPrice())
                .append("cost", getCost())
                .append("description", getDescription())
                .append("isProfit", getIsProfit())
                .append("isDelete", getIsDelete())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
