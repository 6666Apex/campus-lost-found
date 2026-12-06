
package com.example.campuslostfound.controller;

import com.example.campuslostfound.common.Result;
import com.example.campuslostfound.common.PageResult;
import com.example.campuslostfound.dto.LostItemResponse;
import com.example.campuslostfound.entity.LostItem;
import com.example.campuslostfound.service.LostItemService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/lost-items")
public class LostItemController {

    private final LostItemService lostItemService;

    public LostItemController(LostItemService lostItemService) {
        this.lostItemService = lostItemService;
    }

    // 查询所有失物招领信息
    @GetMapping
    public Result findAll() {

        List<LostItemResponse> list = lostItemService.findAll()
                .stream()
                .map(LostItemResponse::from)
                .collect(Collectors.toList());

        return Result.success(list);
    }

    // 根据ID查询失物招领信息
    @GetMapping("/{id:\\d+}")
    public Result findById(@PathVariable Long id) {

        LostItem lostItem = lostItemService.findById(id);

        LostItemResponse response = LostItemResponse.from(lostItem);

        return Result.success(response);
    }

    // 根据物品ID查询完整联系方式
    @GetMapping("/{id:\\d+}/contact")
    public Result getContact(@PathVariable Long id) {

        LostItem lostItem = lostItemService.findById(id);

        return Result.success(lostItem.getContact());
    }

    // 根据物品名称搜索
    @GetMapping("/search")
    public Result searchByTitle(@RequestParam String title) {

        List<LostItemResponse> list = lostItemService.searchByTitle(title)
                .stream()
                .map(LostItemResponse::from)
                .collect(Collectors.toList());

        return Result.success(list);
    }

    // 根据物品类型查询
    @GetMapping("/type")
    public Result findByItemType(@RequestParam String itemType) {

        List<LostItemResponse> list = lostItemService.findByItemType(itemType)
                .stream()
                .map(LostItemResponse::from)
                .collect(Collectors.toList());

        return Result.success(list);
    }

    // 分页查询失物招领信息
    @GetMapping("/page")
    public Result findByPage(
            @RequestParam int pageNum,
            @RequestParam int pageSize) {

        List<LostItemResponse> list = lostItemService.findByPage(pageNum, pageSize)
                .stream()
                .map(LostItemResponse::from)
                .collect(Collectors.toList());

        return Result.success(list);
    }

    // 根据物品类型分页查询
    @GetMapping("/page-type")
    public Result findByPageAndType(
            @RequestParam String itemType,
            @RequestParam int pageNum,
            @RequestParam int pageSize) {

        PageResult<LostItem> pageResult =
                lostItemService.findPageResultByType(
                        itemType,
                        pageNum,
                        pageSize
                );

        List<LostItemResponse> list = pageResult.getRecords()
                .stream()
                .map(LostItemResponse::from)
                .collect(Collectors.toList());

        PageResult<LostItemResponse> response = new PageResult<>(
                pageResult.getPageNum(),
                pageResult.getPageSize(),
                pageResult.getTotal(),
                pageResult.getTotalPages(),
                list
        );

        return Result.success(response);
    }

    // 根据物品类型和名称关键字分页搜索
    @GetMapping("/search-page-type")
    public Result searchPageByTitleAndType(
            @RequestParam String title,
            @RequestParam String itemType,
            @RequestParam int pageNum,
            @RequestParam int pageSize) {

        PageResult<LostItem> pageResult =
                lostItemService.searchPageByTitleAndType(
                        title,
                        itemType,
                        pageNum,
                        pageSize
                );

        List<LostItemResponse> records = pageResult.getRecords()
                .stream()
                .map(LostItemResponse::from)
                .collect(Collectors.toList());

        PageResult<LostItemResponse> response = new PageResult<>(
                pageResult.getPageNum(),
                pageResult.getPageSize(),
                pageResult.getTotal(),
                pageResult.getTotalPages(),
                records
        );

        return Result.success(response);
    }


    // 查询失物信息分页（只查询 LOST 类型）
    @GetMapping("/page-info")
    public Result pageInfo(
            @RequestParam(defaultValue = "1") int pageNum,
            @RequestParam(defaultValue = "10") int pageSize) {

        // 只查询失物信息
        PageResult<LostItem> pageResult =
                lostItemService.findPageResultByType(
                        "LOST",
                        pageNum,
                        pageSize
                );

        List<LostItemResponse> records = pageResult.getRecords()
                .stream()
                .map(LostItemResponse::from)
                .collect(Collectors.toList());

        PageResult<LostItemResponse> response = new PageResult<>(
                pageResult.getPageNum(),
                pageResult.getPageSize(),
                pageResult.getTotal(),
                pageResult.getTotalPages(),
                records
        );

        return Result.success(response);
    }


    // 上传物品图片
    @PostMapping(
            value = "/upload-image",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public Result uploadImage(
            @RequestParam("file") MultipartFile file) {

        // 检查是否选择了文件
        if (file == null || file.isEmpty()) {
            return Result.error(400, "请选择要上传的图片");
        }

        // 限制图片大小为5MB
        if (file.getSize() > 5 * 1024 * 1024) {
            return Result.error(400, "图片大小不能超过5MB");
        }

        // 获取文件后缀
        String originalFilename = file.getOriginalFilename();

        if (originalFilename == null || !originalFilename.contains(".")) {
            return Result.error(400, "图片文件格式不正确");
        }

        String extension = originalFilename.substring(
                originalFilename.lastIndexOf(".")
        ).toLowerCase(Locale.ROOT);

        // 只允许这些图片格式
        Set<String> allowedExtensions = Set.of(
                ".jpg",
                ".jpeg",
                ".png",
                ".gif",
                ".webp"
        );

        if (!allowedExtensions.contains(extension)) {
            return Result.error(400, "只允许上传 JPG、JPEG、PNG、GIF、WEBP 图片");
        }

        // 检查文件类型
        String contentType = file.getContentType();

        if (contentType == null || !contentType.startsWith("image/")) {
            return Result.error(400, "上传的文件不是图片");
        }

        try {
            // 在项目运行目录下创建 uploads 文件夹
            Path uploadPath = Paths.get(
                    System.getProperty("user.dir"),
                    "uploads"
            ).toAbsolutePath().normalize();

            Files.createDirectories(uploadPath);

            // 使用随机文件名，避免文件重名
            String fileName = UUID.randomUUID()
                    .toString()
                    .replace("-", "") + extension;

            // 保存图片
            Path targetPath = uploadPath.resolve(fileName);

            file.transferTo(targetPath.toFile());

            // 返回图片访问地址
            String imageUrl = "/uploads/" + fileName;

            return Result.success(imageUrl);

        } catch (IOException e) {
            e.printStackTrace();
            return Result.error(500, "图片上传失败");
        }
    }

    // 统一返回格式测试
    @GetMapping("/test-result")
    public Result testResult() {
        return Result.success("统一返回格式测试成功");
    }

    // 错误返回格式测试
    @GetMapping("/test-error")
    public Result testError() {
        return Result.error(400, "这是一个错误测试");
    }

    // 发布失物招领信息
    @PostMapping
    public Result add(
            @Valid @RequestBody LostItem lostItem,
            HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");

        lostItem.setUserId(userId);

        return Result.success(lostItemService.insert(lostItem));
    }

    // 修改失物招领信息
    @PutMapping
    public Result update(
            @Valid @RequestBody LostItem lostItem,
            HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");

        String role = (String) request.getAttribute("role");

        return Result.success(
                lostItemService.update(lostItem, userId, role)
        );
    }

    // 根据ID删除失物招领信息
    @DeleteMapping("/{id}")
    public Result deleteById(
            @PathVariable Long id,
            HttpServletRequest request) {

        Long userId = (Long) request.getAttribute("userId");

        String role = (String) request.getAttribute("role");

        return Result.success(
                lostItemService.deleteById(id, userId, role)
        );
    }
}
