
package com.example.campuslostfound.mapper;

import com.example.campuslostfound.entity.LostItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface LostItemMapper {

    // 查询所有失物招领信息
    @Select("""
            SELECT
                id,
                title,
                description,
                item_type AS itemType,
                location,
                contact,
                image_url AS imageUrl,
                status,
                create_time AS createTime,
                user_id AS userId
            FROM lost_item
            """)
    List<LostItem> findAll();

    // 根据 ID 查询
    @Select("""
            SELECT
                id,
                title,
                description,
                item_type AS itemType,
                location,
                contact,
                image_url AS imageUrl,
                status,
                create_time AS createTime,
                user_id AS userId
            FROM lost_item
            WHERE id = #{id}
            """)
    LostItem findById(Long id);

    // 根据物品名称模糊查询
    @Select("""
            SELECT
                id,
                title,
                description,
                item_type AS itemType,
                location,
                contact,
                image_url AS imageUrl,
                status,
                create_time AS createTime,
                user_id AS userId
            FROM lost_item
            WHERE title LIKE CONCAT('%', #{title}, '%')
            """)
    List<LostItem> searchByTitle(String title);

    // 根据物品类型和名称关键字分页搜索
    @Select("""
            SELECT
                id,
                title,
                description,
                item_type AS itemType,
                location,
                contact,
                image_url AS imageUrl,
                status,
                create_time AS createTime,
                user_id AS userId
            FROM lost_item
            WHERE item_type = #{itemType}
              AND title LIKE CONCAT('%', #{title}, '%')
            ORDER BY create_time DESC
            LIMIT #{pageSize} OFFSET #{offset}
            """)
    List<LostItem> searchByTitleAndType(
            @Param("title") String title,
            @Param("itemType") String itemType,
            @Param("offset") int offset,
            @Param("pageSize") int pageSize
    );

    // 根据物品类型和名称关键字统计搜索结果数量
    @Select("""
            SELECT COUNT(*)
            FROM lost_item
            WHERE item_type = #{itemType}
              AND title LIKE CONCAT('%', #{title}, '%')
            """)
    long countByTitleAndType(
            @Param("title") String title,
            @Param("itemType") String itemType
    );

    // 按照物品类型查询
    @Select("""
            SELECT
                id,
                title,
                description,
                item_type AS itemType,
                location,
                contact,
                image_url AS imageUrl,
                status,
                create_time AS createTime,
                user_id AS userId
            FROM lost_item
            WHERE item_type = #{itemType}
            """)
    List<LostItem> findByItemType(String itemType);

    // 分页查询
    @Select("""
            SELECT
                id,
                title,
                description,
                item_type AS itemType,
                location,
                contact,
                image_url AS imageUrl,
                status,
                create_time AS createTime,
                user_id AS userId
            FROM lost_item
            ORDER BY create_time DESC
            LIMIT #{pageSize} OFFSET #{offset}
            """)
    List<LostItem> findByPage(
            @Param("offset") int offset,
            @Param("pageSize") int pageSize
    );

    // 根据物品类型分页查询
    @Select("""
            SELECT
                id,
                title,
                description,
                item_type AS itemType,
                location,
                contact,
                image_url AS imageUrl,
                status,
                create_time AS createTime,
                user_id AS userId
            FROM lost_item
            WHERE item_type = #{itemType}
            ORDER BY create_time DESC
            LIMIT #{pageSize} OFFSET #{offset}
            """)
    List<LostItem> findByPageAndType(
            @Param("itemType") String itemType,
            @Param("offset") int offset,
            @Param("pageSize") int pageSize
    );

    // 查询失物招领信息总条数
    @Select("""
            SELECT COUNT(*)
            FROM lost_item
            """)
    long count();

    // 根据物品类型查询总记录数
    @Select("""
            SELECT COUNT(*)
            FROM lost_item
            WHERE item_type = #{itemType}
            """)
    long countByItemType(@Param("itemType") String itemType);

    // 新增失物招领信息
    @Insert("""
            INSERT INTO lost_item
            (
                title,
                description,
                item_type,
                location,
                contact,
                image_url,
                status,
                user_id
            )
            VALUES
            (
                #{title},
                #{description},
                #{itemType},
                #{location},
                #{contact},
                #{imageUrl},
                #{status},
                #{userId}
            )
            """)
    int insert(LostItem lostItem);

    // 普通用户修改：只能修改自己的信息
    @Update("""
            UPDATE lost_item
            SET
                title = #{lostItem.title},
                description = #{lostItem.description},
                item_type = #{lostItem.itemType},
                location = #{lostItem.location},
                contact = #{lostItem.contact},
                image_url = #{lostItem.imageUrl},
                status = #{lostItem.status}
            WHERE id = #{lostItem.id}
              AND user_id = #{userId}
            """)
    int update(
            @Param("lostItem") LostItem lostItem,
            @Param("userId") Long userId
    );

    // 管理员修改：不限制信息发布者
    @Update("""
            UPDATE lost_item
            SET
                title = #{lostItem.title},
                description = #{lostItem.description},
                item_type = #{lostItem.itemType},
                location = #{lostItem.location},
                contact = #{lostItem.contact},
                image_url = #{lostItem.imageUrl},
                status = #{lostItem.status}
            WHERE id = #{lostItem.id}
            """)
    int updateForAdmin(
            @Param("lostItem") LostItem lostItem
    );

    // 普通用户删除：只能删除自己的信息
    @Delete("""
            DELETE FROM lost_item
            WHERE id = #{id}
              AND user_id = #{userId}
            """)
    int deleteById(
            @Param("id") Long id,
            @Param("userId") Long userId
    );

    // 管理员删除：不限制信息发布者
    @Delete("""
            DELETE FROM lost_item
            WHERE id = #{id}
            """)
    int deleteByIdForAdmin(
            @Param("id") Long id
    );
}
