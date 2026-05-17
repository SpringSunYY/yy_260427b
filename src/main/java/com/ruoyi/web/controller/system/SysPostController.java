package com.ruoyi.web.controller.system;

import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.SysPost;
import com.ruoyi.system.service.ISysPostService;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping({"/system/post"})
@RestController
/* loaded from: SysPostController.class */
public class SysPostController extends BaseController {
    @Autowired
    private ISysPostService postService;

    @GetMapping({"/list"})
    @PreAuthorize("@ss.hasPermi('system:post:list')")
    public TableDataInfo list(SysPost post) {
        startPage();
        return getDataTable(this.postService.selectPostList(post));
    }

    @Log(title = "岗位管理", businessType = BusinessType.EXPORT)
    @PostMapping({"/export"})
    @PreAuthorize("@ss.hasPermi('system:post:export')")
    public void export(HttpServletResponse response, SysPost post) {
        new ExcelUtil<>(SysPost.class).exportExcel(response, this.postService.selectPostList(post), "岗位数据");
    }

    @GetMapping({"/{postId}"})
    @PreAuthorize("@ss.hasPermi('system:post:query')")
    public AjaxResult getInfo(@PathVariable Long postId) {
        return success(this.postService.selectPostById(postId));
    }

    @Log(title = "岗位管理", businessType = BusinessType.INSERT)
    @PostMapping
    @PreAuthorize("@ss.hasPermi('system:post:add')")
    public AjaxResult add(@Validated @RequestBody SysPost post) {
        if ("1".equals(this.postService.checkPostNameUnique(post))) {
            return error("新增岗位'" + post.getPostName() + "'失败，岗位名称已存在");
        }
        if ("1".equals(this.postService.checkPostCodeUnique(post))) {
            return error("新增岗位'" + post.getPostName() + "'失败，岗位编码已存在");
        }
        post.setCreateBy(getUsername());
        return toAjax(this.postService.insertPost(post));
    }

    @Log(title = "岗位管理", businessType = BusinessType.UPDATE)
    @PutMapping
    @PreAuthorize("@ss.hasPermi('system:post:edit')")
    public AjaxResult edit(@Validated @RequestBody SysPost post) {
        if ("1".equals(this.postService.checkPostNameUnique(post))) {
            return error("修改岗位'" + post.getPostName() + "'失败，岗位名称已存在");
        }
        if ("1".equals(this.postService.checkPostCodeUnique(post))) {
            return error("修改岗位'" + post.getPostName() + "'失败，岗位编码已存在");
        }
        post.setUpdateBy(getUsername());
        return toAjax(this.postService.updatePost(post));
    }

    @Log(title = "岗位管理", businessType = BusinessType.DELETE)
    @DeleteMapping({"/{postIds}"})
    @PreAuthorize("@ss.hasPermi('system:post:remove')")
    public AjaxResult remove(@PathVariable Long[] postIds) {
        return toAjax(this.postService.deletePostByIds(postIds));
    }

    @GetMapping({"/optionselect"})
    public AjaxResult optionselect() {
        return success(this.postService.selectPostAll());
    }
}
