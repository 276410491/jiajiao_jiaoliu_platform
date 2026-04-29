package com.jiajiao.entity.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 分页结果封装类
 */
@Data
public class PageResult<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 当前页码
     */
    private Integer pageNum;

    /**
     * 每页数量
     */
    private Integer pageSize=10;

    /**
     * 总记录数
     */
    private Long total;

    /**
     * 总页数
     */
    private Integer totalPages;

    /**
     * 当前页数据
     */
    private List<T> list;

    /**
     * 是否有上一页
     */
    private Boolean hasPrevious;

    /**
     * 是否有下一页
     */
    private Boolean hasNext;

    /**
     * 是否是第一页
     */
    private Boolean isFirst;

    /**
     * 是否是最后一页
     */
    private Boolean isLast;

    /**
     * 计算分页信息
     */
    public void calculatePageInfo() {
        if (total == null || pageSize == null || pageSize <= 0) {
            return;
        }

        this.totalPages = (int) Math.ceil((double) total / pageSize);
        this.hasPrevious = pageNum != null && pageNum > 1;
        this.hasNext = pageNum != null && pageNum < totalPages;
        this.isFirst = pageNum != null && pageNum == 1;
        this.isLast = pageNum != null && pageNum.equals(totalPages);
    }
}