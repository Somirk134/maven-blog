package com.mars.boot4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mars.boot4.entity.BlogCategory;
import org.apache.ibatis.annotations.Mapper;

/**
 * 分类Mapper接口
 *
 * @author Mars
 * @date 2025/11/25
 */
@Mapper
public interface BlogCategoryMapper extends BaseMapper<BlogCategory> {
}
