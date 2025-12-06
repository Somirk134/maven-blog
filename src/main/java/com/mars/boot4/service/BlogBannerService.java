package com.mars.boot4.service;

import com.mars.boot4.vo.BannerVO;

import java.util.List;

/**
 * 轮播图服务接口
 *
 * @author Mars
 * @date 2025/11/25
 */
public interface BlogBannerService {

    /**
     * 获取所有启用的轮播图
     *
     * @return 轮播图列表
     */
    List<BannerVO> getActiveBanners();
}
