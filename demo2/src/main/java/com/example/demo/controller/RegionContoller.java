package com.example.demo.controller;


import com.example.demo.common.Result;
import com.example.demo.entity.Region;
import com.example.demo.service.RegionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/api/region")
@Api(tags = "区域管理接口")
public class RegionContoller {
    @Resource
    private RegionService regionService;

    @GetMapping("/Tree")
    @ApiOperation("获取区域树结构")
    public Result<List<Region>> getRegionTree(){
        List<Region> allRegions = regionService.getRegionTree();
        return Result.success(allRegions);
    }

    @GetMapping("/parent/child")
    @ApiOperation("根据父级获取子类列表")
    public Result<List<Region>> getChildrenByParentId(long parentId){
        List<Region> children = regionService.getChildrenByParentId(parentId);
        return Result.success(children);
    }

    @GetMapping("/{id}")
    @ApiOperation("根据ID获取区域信息")
    public Result<Region> getRegionById(@PathVariable Long id) {
        Region region = regionService.getById(id);
        return Result.success(region);
    }

    @PostMapping
    @ApiOperation("添加区域")
    public Result<Boolean> addRegion(@RequestBody Region region){
        boolean success = regionService.addRegion(region);
        return success ? Result.success(true):Result.fail("添加区域失败");
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除区域")
    public Result<Boolean> deleteRegion(@PathVariable Long id){
        try {
            boolean success = regionService.deleteRegion(id);
            return success ? Result.success(true) : Result.fail("删除区域失败");
        } catch (RuntimeException e) {
            return Result.fail(e.getMessage());//需要 主动抛出异常 来阻止删除
        }
    }

    @PutMapping
    @ApiOperation("修改区域")
    public Result<Boolean> updateRegion(@RequestBody Region region){
        boolean success = regionService.updateRegion(region);
        return success ? Result.success(true):Result.fail("修改区域失败");
    }


}
