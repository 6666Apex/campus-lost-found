package com.example.campuslostfound.service;

import com.example.campuslostfound.common.PageResult;
import com.example.campuslostfound.entity.LostItem;
import com.example.campuslostfound.exception.NotFoundException;
import com.example.campuslostfound.mapper.LostItemMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LostItemService {

    // 创建 Mapper 对象的引用
    private final LostItemMapper lostItemMapper;

    // 构造方法：让 Spring 自动传入 Mapper
    public LostItemService(LostItemMapper lostItemMapper) {
        this.lostItemMapper = lostItemMapper;
    }

    // 查询所有失物招领信息
    public List<LostItem> findAll() {
        return lostItemMapper.findAll();
    }

    //   根据id查询
    public LostItem findById(Long id) {

        // 根据ID查询数据库
        LostItem lostItem = lostItemMapper.findById(id);

        // 判断记录是否存在
        if (lostItem == null) {
            throw new NotFoundException("没有找到这条失物招领信息");
        }
        // 主动抛出异常。
        return lostItem;
    }

    // 根据物品名称搜索
    public List<LostItem> searchByTitle(String title) {
        return lostItemMapper.searchByTitle(title);
    }

    // 发布失物招领信息（新增数据）
    public int insert(LostItem lostItem) {
        if (lostItem.getStatus() == null || lostItem.getStatus().isBlank()) {
            lostItem.setStatus("OPEN");
        }

        return lostItemMapper.insert(lostItem);
    }

    // 按照物品类型查找
    public List<LostItem> findByItemType(String itemType) {
        return lostItemMapper.findByItemType(itemType);
    }

    // 分页查询失物招领信息
    public List<LostItem> findByPage(int pageNum, int pageSize) {
        int offset = (pageNum - 1) * pageSize;
        return lostItemMapper.findByPage(offset, pageSize);
    }

    // 根据物品类型分页查询失物招领信息
    public List<LostItem> findByPageAndType(
            String itemType,
            int pageNum,
            int pageSize
    ) {
        int offset = (pageNum - 1) * pageSize;

        return lostItemMapper.findByPageAndType(
                itemType,
                offset,
                pageSize
        );
    }

    // 查询分页信息
    public PageResult<LostItem> findPageResult(int pageNum, int pageSize) {

        // 校验页码
        // 校验页码
        if (pageNum < 1) {
            throw new IllegalArgumentException("页码必须大于等于1");
        }

        // 校验每页数量
        if (pageSize < 1) {
            throw new IllegalArgumentException("每页数量必须大于0");
        }

        // 计算总记录数
        long total = lostItemMapper.count();

        // 计算总页数
        int totalPages = (int) Math.ceil((double) total / pageSize);
        // 数据库没有记录时，总页数为0，允许查询第一页

        // 判断请求页码是否超过总页数
        if (total > 0 && pageNum > totalPages) {
            throw new IllegalArgumentException("请求的页码超出了总页数");
        }

        // 计算跳过多少条数据
        int offset = (pageNum - 1) * pageSize;

        // 查询当前页的数据
        List<LostItem> records = lostItemMapper.findByPage(offset, pageSize);

        // 返回分页结果
        return new PageResult(pageNum, pageSize, total, totalPages, records);
    }

    // 根据物品类型查询分页信息
    public PageResult<LostItem> findPageResultByType(
            String itemType,
            int pageNum,
            int pageSize
    ) {

        // 校验页码
        // 校验页码
        if (pageNum < 1) {
            throw new IllegalArgumentException("页码必须大于等于1");
        }

        // 校验每页数量
        if (pageSize < 1) {
            throw new IllegalArgumentException("每页数量必须大于0");
        }

        // 查询指定类型的总记录数
        long total = lostItemMapper.countByItemType(itemType);

        // 计算总页数
        int totalPages = (int) Math.ceil((double) total / pageSize);

        // 判断请求页码是否超过总页数
        if (total > 0 && pageNum > totalPages) {
            throw new IllegalArgumentException("请求的页码超出了总页数");
        }

        // 计算跳过多少条数据
        int offset = (pageNum - 1) * pageSize;

        // 查询当前页的招领信息
        List<LostItem> records = lostItemMapper.findByPageAndType(
                itemType,
                offset,
                pageSize
        );

        // 返回完整分页结果
        return new PageResult(
                pageNum,
                pageSize,
                total,
                totalPages,
                records
        );
    }

    // 根据物品类型和名称关键字分页搜索
    public PageResult<LostItem> searchPageByTitleAndType(
            String title,
            String itemType,
            int pageNum,
            int pageSize
    ) {

        // 检查页码
        // 检查页码
        if (pageNum < 1) {
            throw new IllegalArgumentException("页码必须大于等于1");
        }

        // 检查每页数量
        if (pageSize < 1) {
            throw new IllegalArgumentException("每页数量必须大于0");
        }

        // 查询符合条件的总记录数
        long total = lostItemMapper.countByTitleAndType(title, itemType);

        // 计算总页数
        int totalPages = (int) Math.ceil((double) total / pageSize);

        // 检查页码是否超出范围
        if (total > 0 && pageNum > totalPages) {
            throw new IllegalArgumentException("请求的页码超出了总页数");
        }

        // 计算 SQL 分页偏移量
        int offset = (pageNum - 1) * pageSize;

        // 查询当前页数据
        List<LostItem> records = lostItemMapper.searchByTitleAndType(
                title,
                itemType,
                offset,
                pageSize
        );

        // 返回分页结果
        return new PageResult<>(
                pageNum,
                pageSize,
                total,
                totalPages,
                records
        );
    }




    // 修改失物招领信息
    public int update(LostItem lostItem, Long userId, String role) {

        // 1. 先查询数据库中原来的记录
        LostItem oldItem = lostItemMapper.findById(lostItem.getId());

        // 2. 判断记录是否存在
        if (oldItem == null) {
            throw new NotFoundException("要修改的失物招领信息不存在");
        }

        // 3. 如果用户没有填写状态，就保留原来的状态
        if (lostItem.getStatus() == null || lostItem.getStatus().isBlank()) {
            lostItem.setStatus(oldItem.getStatus());
        }

        int rows;

        // 4. 管理员可以修改任意用户发布的信息
        if ("ADMIN".equals(role)) {

            rows = lostItemMapper.updateForAdmin(lostItem);

        } else if ("USER".equals(role)) {

            // 5. 普通用户只能修改自己发布的信息
            if (oldItem.getUserId() == null
                    || !oldItem.getUserId().equals(userId)) {

                throw new IllegalArgumentException("你只能修改自己发布的信息");
            }

            rows = lostItemMapper.update(lostItem, userId);

        } else {

            // 6. 未知角色不允许修改
            throw new IllegalArgumentException("没有修改权限");
        }

        // 7. 判断修改是否成功
        if (rows == 0) {
            throw new NotFoundException("要修改的失物招领信息不存在");
        }

        return rows;
    }

    // 删除失物招领信息
    public int deleteById(Long id, Long userId, String role) {

        // 1. 先查询数据库中的原始记录
        LostItem oldItem = lostItemMapper.findById(id);

        // 2. 判断记录是否存在
        if (oldItem == null) {
            throw new NotFoundException("要删除的失物招领信息不存在");
        }

        int rows;

        // 3. 管理员可以删除任意用户发布的信息
        if ("ADMIN".equals(role)) {

            rows = lostItemMapper.deleteByIdForAdmin(id);

        } else if ("USER".equals(role)) {

            // 4. 普通用户只能删除自己发布的信息
            if (oldItem.getUserId() == null
                    || !oldItem.getUserId().equals(userId)) {

                throw new IllegalArgumentException("你只能删除自己发布的信息");
            }

            rows = lostItemMapper.deleteById(id, userId);

        } else {

            // 5. 未知角色不允许删除
            throw new IllegalArgumentException("没有删除权限");
        }

        // 6. 判断删除是否成功
        if (rows == 0) {
            throw new NotFoundException("要删除的失物招领信息不存在");
        }

        return rows;
    }
}
