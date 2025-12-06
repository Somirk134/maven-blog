package com.mars.boot4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mars.boot4.entity.BlogTag;
import org.apache.ibatis.annotations.Mapper;

/**
 * 标签Mapper接口
 *
 * @author Mars
 * @date 2025/11/25
 */
@Mapper
public interface BlogTagMapper extends BaseMapper<BlogTag> {
}
