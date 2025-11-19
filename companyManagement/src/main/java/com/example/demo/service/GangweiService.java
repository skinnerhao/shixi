package com.example.demo.service;

import com.example.demo.entity.Gangwei;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.transaction.annotation.Transactional;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author author
 * @since 2025-11-05
 */
public interface GangweiService extends IService<Gangwei> {
    boolean deleteGangwei(Integer id);

    //岗位添加

    boolean saveGangwei(Gangwei gangwei);

    //岗位修改

    boolean updateGangwei(Gangwei gangwei);
}
