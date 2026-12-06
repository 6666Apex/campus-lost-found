package com.example.campuslostfound.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class LostItem {

        // 信息编号
        private Long id;
        private Long userId;

        // 物品名称
        @Size(max = 100, message = "物品名称不能超过100个字符")
        @NotBlank(message = "物品名称不能为空") // 要求字符串不能为 null、空字符串，也不能只有空格。
        private String title;

        // 物品描述
        @Size(max = 100, message = "物品描述不能超过100个字符")
        private String description;

        // 信息类型：LOST丢失，FOUND捡到
        @NotBlank(message = "物品类型不能为空")
        @Pattern(regexp = "LOST|FOUND", message = "物品类型只能是LOST或FOUND")
        private String itemType;

        // 丢失或捡到的地点
        @Size(max = 100, message = "地点不能超过100个字符")
        private String location;

        // 联系方式
        @NotBlank(message = "联系方式不能为空")
        @Size(max = 100, message = "联系方式不能超过100个字符")
        private String contact;
        // 物品图片地址
        private String imageUrl;

        // 信息状态
        // @Pattern：负责判断状态是否合法
        @Pattern(regexp = "^(OPEN|CLOSED)?$", message = "状态只能是OPEN或CLOSED")
        private String status = "OPEN";

        // 发布时间
        private LocalDateTime createTime;

        // 给LostItem 添加 Getter 和 Setter

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Long getUserId() {
        return userId;
        }

        public void setUserId(Long userId) {
        this.userId = userId;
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

        public LocalDateTime getCreateTime() {
            return createTime;
        }

        public void setCreateTime(LocalDateTime createTime) {
            this.createTime = createTime;
        }

        public String getImageUrl() {
            return imageUrl;
        }

        public void setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
        }
}
