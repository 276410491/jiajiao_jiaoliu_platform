package com.jiajiao.entity.query;

import lombok.Data;

import java.io.Serializable;

@Data
public class PageQuery<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 当前页码
     */
    private Integer pageNum = 1;

    /**
     * 每页显示条数
     */
    private Integer pageSize = 10;

    /**
     * 查询条件对象
     */
    private T query;

    /**
     * 排序字段
     * 例如：rate - 按费率排序，rating - 按评分排序
     */
    private String orderBy;

    /**
     * 排序方向
     */
    private String orderDirection = "DESC"; // 或 "DESC"

    /**
     * 起始偏移量
     */
    private Integer offset;

    /**
     * 计算并获取偏移量
     */
    public Integer getOffset() {
        if (offset != null) {
            return offset;
        }
        if (pageNum == null || pageNum <= 0) {
            pageNum = 1;
        }
        if (pageSize == null || pageSize <= 0) {
            pageSize = 10;
        }
        return (pageNum - 1) * pageSize;
    }

    /**
     * 设置页码并计算偏移量
     */
    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
        this.offset = (pageNum - 1) * pageSize;
    }

    /**
     * 获取分页总数
     * @param totalCount 总记录数
     * @return 总页数
     */
    public Integer getTotalPages(Integer totalCount) {
        if (pageSize == null || pageSize <= 0) {
            pageSize = 10;
        }
        return (totalCount + pageSize - 1) / pageSize;
    }

    /**
     * 获取排序字符串
     */
    public String getOrderClause() {
        if (orderBy == null || orderBy.trim().isEmpty()) {
            return null;
        }
        String direction = "ASC".equalsIgnoreCase(orderDirection) ? "ASC" : "DESC";
        return orderBy + " " + direction;
    }
}