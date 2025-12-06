package com.mars.boot4.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mars.boot4.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户 Mapper 接口
 *
 * @author Mars
 * @date 2025/11/25
 */
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

}
