package com.ruoyi.manage.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 【请填写功能名称】对象 t_project
 * 
 * @author ruoyi
 * @date 2024-10-16
 */
public class TProject extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 项目id */
    private String id;

    /** 项目名称 */
    @Excel(name = "项目名称")
    private String name;

    /** 公司名称 */
    @Excel(name = "公司名称")
    private String companyName;

    /** 项目类型（1：内部研发，2：定制开发，3：产品实施） */
    @Excel(name = "项目类型", readConverterExp = "1=：内部研发，2：定制开发，3：产品实施")
    private Long projectType;

    /** 管理标准（1：L1，2：L2，3：L3，4：L4） */
    @Excel(name = "管理标准", readConverterExp = "1=：L1，2：L2，3：L3，4：L4")
    private Long manageStandard;

    /** 项目状态（0：进行中，1：运维期） */
    @Excel(name = "项目状态", readConverterExp = "0=：进行中，1：运维期")
    private Long status;

    /** 项目负责人（我司的项目负责人，一般为项目经理） */
    @Excel(name = "项目负责人", readConverterExp = "我=司的项目负责人，一般为项目经理")
    private String directorName;

    /** 客户对接人（例如：Tom, Peter ；目前按照：字符串存储） */
    @Excel(name = "客户对接人", readConverterExp = "例=如：Tom,,P=eter,；=目前按照：字符串存储")
    private String headName;

    /** 项目描述 */
    @Excel(name = "项目描述")
    private String description;

    /** 金额 */
    @Excel(name = "金额")
    private BigDecimal amount;

    /** 成本 */
    @Excel(name = "成本")
    private BigDecimal cost;

    /** 评价 */
    @Excel(name = "评价")
    private String des;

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
    public void setCompanyName(String companyName) 
    {
        this.companyName = companyName;
    }

    public String getCompanyName() 
    {
        return companyName;
    }
    public void setProjectType(Long projectType) 
    {
        this.projectType = projectType;
    }

    public Long getProjectType() 
    {
        return projectType;
    }
    public void setManageStandard(Long manageStandard) 
    {
        this.manageStandard = manageStandard;
    }

    public Long getManageStandard() 
    {
        return manageStandard;
    }
    public void setStatus(Long status) 
    {
        this.status = status;
    }

    public Long getStatus() 
    {
        return status;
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
    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }
    public void setAmount(BigDecimal amount)
    {
        this.amount = amount;
    }

    public BigDecimal getAmount()
    {
        return amount;
    }
    public void setCost(BigDecimal cost)
    {
        this.cost = cost;
    }

    public BigDecimal getCost()
    {
        return cost;
    }
    public void setDes(String des)
    {
        this.des = des;
    }
    public String getDes() 
    {
        return des;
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
                .append("companyName", getCompanyName())
                .append("projectType", getProjectType())
                .append("manageStandard", getManageStandard())
                .append("status", getStatus())
                .append("directorName", getDirectorName())
                .append("headName", getHeadName())
                .append("description", getDescription())
                .append("amount", getAmount())
                .append("cost", getCost())
                .append("des", getDes())
                .append("isProfit", getIsProfit())
                .append("isDelete", getIsDelete())
                .append("createBy", getCreateBy())
                .append("createTime", getCreateTime())
                .append("updateBy", getUpdateBy())
                .append("updateTime", getUpdateTime())
                .toString();
    }
}
