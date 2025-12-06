package com.mars.boot4.service;

import com.mars.boot4.dto.CategoryDTO;
import com.mars.boot4.vo.CategoryVO;

import java.util.List;

/**
 * 分类服务接口
 *
 * @author Mars
 * @date 2025/11/25
 */
public interface BlogCategoryService {

    /**
     * 创建分类
     *
     * @param categoryDTO 分类信息
     * @return 分类ID
     */
    Long createCategory(CategoryDTO categoryDTO);

    /**
     * 更新分类
     *
     * @param categoryDTO 分类信息
     */
    void updateCategory(CategoryDTO categoryDTO);

    /**
     * 删除分类
     *
     * @param id 分类ID
     */
    void deleteCategory(Long id);

    /**
     * 获取所有分类
     *
     * @return 分类列表
     */
    List<CategoryVO> getAllCategories();
}
