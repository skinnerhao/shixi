package com.example.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.demo.entity.Region;
import com.example.demo.mapper.RegionMapper;
import com.example.demo.service.RegionService;
import org.springframework.stereotype.Service;


import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class RegionServiceimpl extends ServiceImpl<RegionMapper, Region> implements RegionService {
   @Override
   public List<Region> getRegionTree() {
       //获取所有区域
       List<Region> allRegions = this.list();
       //获取所有父类id并进行分组
       Map<Long, List<Region>> parentIdMap= groupRegionByParentId(allRegions);
       //获取所有顶级区域
       List<Region> topRegions = parentIdMap.get(0L);
       if(topRegions == null){
           return new ArrayList<>();//防止空指针报错
       }
       //递归子区域
       for( Region region : topRegions){
           setChildrenArea(region, parentIdMap);
       }
       return topRegions;
   }
   private void setChildrenArea(Region parentRegion, Map<Long, List<Region>> parentIdMap) {
       List<Region> children = parentIdMap.get(parentRegion.getId());
       if(children != null || children.isEmpty()){
           return;
       }
       parentRegion.setChildren(children);
       for(Region child : children){
           setChildrenArea(child, parentIdMap);
       }
   }
   //用Stream API 并用lambda表达式报答
   // private Map<Long, List<Region>> groupRegionByParentId(List<Region> allRegions) {
   //    return allRegions.stream()
   //        .collect(Collectors.groupingBy(
   //            region -> region.getParentId() == null ? 0L : region.getParentId()
   //        ));
   //}
   private Map<Long, List<Region>> groupRegionByParentId(List<Region> allRegions) {
     Map<Long, List<Region>> parentIdMap = new HashMap<>();
       for(Region region : allRegions){
           Long parentId = region.getParentId();
           if(parentId == null){
               parentId = 0L;
           }
           List<Region> childrenList = parentIdMap.get(parentId);//将对应parentId当中所有的值放入
           if(childrenList == null){
               childrenList = new ArrayList<>();
               parentIdMap.put(parentId, childrenList);//创建新列表，并建立映射
           }
           childrenList.add(region);
       }
       return parentIdMap;
   }
    @Override
    public List<Region> getChildrenByParentId(long parentId) {
       QueryWrapper<Region> queryWrapper = new QueryWrapper<>();
       queryWrapper.eq("parent_id", parentId);
       return this.list(queryWrapper);
    }


    @Override
    @Transactional(rollbackFor = Exception.class)//当 @Transactional
    // 注解标记的方法执行过程中抛出异常时，Spring 会自动撤销该方法中所有已经执行的数据库操作
    public boolean addRegion(Region region) {
        if (region.getParentId() == null) {
            region.setLevel(1);
        } else {
            Region parentRegion = this.getById(region.getParentId());
            if (parentRegion != null) {
                region.setLevel(parentRegion.getLevel() + 1);
            }

        }
        return this.save(region);//在 MyBatis-Plus 中，save 方法用于插入一条记录，并返回一个布尔值表示操作是否成功
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateRegion(Region region) {
        return this.updateById(region);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deleteRegion(long id) {
        //检查是否有子区域
        List<Region> children = this.getChildrenByParentId(id);
        if (children != null && !children.isEmpty()) {
            throw new RuntimeException("该区域有子区域，请先删除子区域");
        }
        return this.removeById(id);
    }

//

}



