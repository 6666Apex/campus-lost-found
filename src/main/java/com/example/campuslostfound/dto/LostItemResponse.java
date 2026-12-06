
package com.example.campuslostfound.dto;

import com.example.campuslostfound.entity.LostItem;
import com.example.campuslostfound.utils.ContactUtil;

public class LostItemResponse {

    private Long id;
    private String title;
    private String description;
    private String itemType;
    private String location;
    private String contact;
    private String status;
    private String createTime;
    private Long userId;

    // 物品图片地址
    private String imageUrl;

    public LostItemResponse() {
    }

    // Getter 和 Setter

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getItemType() {
        return itemType;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public static LostItemResponse from(LostItem lostItem) {

        LostItemResponse response = new LostItemResponse();

        response.setId(lostItem.getId());
        response.setTitle(lostItem.getTitle());
        response.setDescription(lostItem.getDescription());
        response.setItemType(lostItem.getItemType());
        response.setLocation(lostItem.getLocation());

        // 联系方式脱敏
        response.setContact(
                ContactUtil.mask(lostItem.getContact())
        );

        response.setStatus(lostItem.getStatus());

        response.setCreateTime(
                lostItem.getCreateTime() == null
                        ? null
                        : lostItem.getCreateTime().toString()
        );

        response.setUserId(lostItem.getUserId());

        // 设置物品图片地址
        response.setImageUrl(lostItem.getImageUrl());

        return response;
    }
}
