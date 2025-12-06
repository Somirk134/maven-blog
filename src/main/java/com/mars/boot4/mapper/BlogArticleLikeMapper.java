package com.mars.boot4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mars.boot4.entity.BlogArticleLike;
import org.apache.ibatis.annotations.Mapper;

/**
 * 文章点赞Mapper接口
 *
 * @author Mars
 * @date 2025/11/25
 */
@Mapper
public interface BlogArticleLikeMapper extends BaseMapper<BlogArticleLike> {
}
