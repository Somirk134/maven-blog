package com.mars.boot4.service;

import com.mars.boot4.dto.LoginDTO;
import com.mars.boot4.dto.RegisterDTO;
import com.mars.boot4.vo.LoginVO;
import com.mars.boot4.vo.UserInfoVO;

/**
 * 认证服务接口
 *
 * @author Mars
 * @date 2025/11/25
 */
public interface AuthService {

    /**
     * 用户登录
     *
     * @param loginDTO 登录参数
     * @return 登录结果
     */
    LoginVO login(LoginDTO loginDTO);

    /**
     * 用户注册
     *
     * @param registerDTO 注册参数
     * @return 注册结果
     */
    LoginVO register(RegisterDTO registerDTO);

    /**
     * 用户登出
     */
    void logout();

    /**
     * 获取当前登录用户信息
     *
     * @return 用户信息
     */
    UserInfoVO getCurrentUser();

    /**
     * 刷新 Token
     *
     * @return 新的 Token 信息
     */
    LoginVO refreshToken();
}
