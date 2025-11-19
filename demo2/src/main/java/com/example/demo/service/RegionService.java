package com.example.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.entity.Region;

import java.util.List;

public interface RegionService extends IService<Region> {
    /**
     * 获取区域树结构
     * @return 区域树结构
     */
    List<Region> getRegionTree();



    /**
     * 根据父级ID获取子区域列表
     * @param parentId 父级id
     * @return 子区域列表
     */
    List<Region> getChildrenByParentId(long parentId);
    /**
     * 添加区
     * @param region 区域信息
     * @return 是否成功
     *  */
    boolean addRegion(Region region);
    /**
     * 修改区域
     * @param region 区域信息
     * @return 是否成功
     */
    boolean updateRegion(Region region);
    /**
     * 删除区域
     * @param id 区域id
     * @return 是否成功
     */
    boolean deleteRegion(long id);


}
