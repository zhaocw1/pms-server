package com.ruoyi.manage.domain;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

public class TCostExcel extends BaseEntity {

    private static final long serialVersionUID = 1L;


    /**
     * 成本类型（1：人力成本，2：物料成本，3：差旅费用，4：其他费用）
     */
    @Excel(name = "成本类型")
    private String costType;


    /**
     * 金额
     */
    @Excel(name = "金额（不适用于“人力成本”）")
    private BigDecimal amount;

    /**
     * 人天
     */
    @Excel(name = "人/天（仅适用于“人力成本”）")
    private Long manDay;

    /** 实际日期（YYYY-MM-DD） */
    @Excel(name = "实际日期")
    private Date actualDate;

    /**
     * 花费描述
     */
    @Excel(name = "花费描述")
    private String description;

    public void setCostType(String costType) {
        this.costType = costType;
    }

    public String getCostType() {
        return costType;
    }


    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmount() {
        return amount;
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

    public String getDescription() {
        return description;
    }
    public void setActualDate(Date actualDate)
    {
        this.actualDate = actualDate;
    }

    public Date getActualDate()
    {
        return actualDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("costType", getCostType())
                .append("amount", getAmount())
                .append("manDay", getManDay())
                .append("description", getDescription())
                .append("actualDate", getActualDate())
                .toString();
    }
}
