package com.example.demo.service;// BatchProcessService.java
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.entity.H2User;
import com.example.demo.mapper.H2UserMapper;
import org.apache.ibatis.session.ResultContext;
import org.apache.ibatis.session.ResultHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BatchProcessService {

    @Autowired
    private H2UserMapper userMapper;

    /**
     * 分页批量处理数据
     */
    public void processUsersByPage() {
        int pageSize = 1000; // 每页处理1000条
        int currentPage = 1;
        boolean hasMore = true;

        while (hasMore) {
            IPage<H2User> page = new Page<>(currentPage, pageSize);

            userMapper.selectPageWithHandler(page, new ResultHandler<H2User>() {
                int count = 0;

                @Override
                public void handleResult(ResultContext<? extends H2User> resultContext) {
                    H2User user = resultContext.getResultObject();
                    System.out.println("分页处理第" + (++count) + "条记录: " + user);

                    // 执行具体的业务处理逻辑
                    processUser(user);
                }
            });

            // 判断是否还有更多数据
            if (page.getRecords().size() < pageSize) {
                hasMore = false;
            } else {
                currentPage++;
            }
        }
    }

    /**
     * 流式处理所有数据
     */
    public void processAllUsersStreaming() {
        userMapper.selectAllWithHandler(new ResultHandler<H2User>() {
            private int count = 0;

            @Override
            public void handleResult(ResultContext<? extends H2User> resultContext) {
                H2User user = resultContext.getResultObject();
                System.out.println("流式处理第" + (++count) + "条记录: " + user);

                // 执行具体的业务处理逻辑
                processUser(user);
            }
        });
    }

    /**
     * 具体的用户处理逻辑
     */
    private void processUser(H2User user) {
        // 示例：更新用户邮箱格式
        if (user.getEmail() != null && !user.getEmail().contains("@")) {
            user.setEmail(user.getEmail() + "@example.com");
            userMapper.updateById(user);
        }

        // 可以添加其他业务逻辑...
    }
}
