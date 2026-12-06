
package com.example.campuslostfound.dto;

import java.util.List;

public class PageResultResponse {

    // 当前页码
    private int pageNum;

    // 每页显示数量
    private int pageSize;

    // 数据总条数
    private long total;

    // 总页数
    private int totalPages;

    // 当前页的数据（已经脱敏）
    private List<LostItemResponse> records;

    public PageResultResponse(int pageNum, int pageSize,
                              long total, int totalPages,
                              List<LostItemResponse> records) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.total = total;
        this.totalPages = totalPages;
        this.records = records;
    }

    public int getPageNum() {
        return pageNum;
    }

    public void setPageNum(int pageNum) {
        this.pageNum = pageNum;
    }

    public int getPageSize() {
        return pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public List<LostItemResponse> getRecords() {
        return records;
    }

    public void setRecords(List<LostItemResponse> records) {
        this.records = records;
    }
}
