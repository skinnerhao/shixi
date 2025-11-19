package com.example.demo.controller;// BatchProcessController.java
import com.example.demo.service.BatchProcessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/batch")
public class BatchProcessController {

    @Autowired
    private BatchProcessService batchProcessService;

    @GetMapping
    public String batchRoot() {
        return "批处理服务已启动，请使用 /batch/process-page 或 /batch/process-all";
    }

    @GetMapping("/process-page")
    public String processByPage() {
        batchProcessService.processUsersByPage();
        return "分页批量处理完成";
    }

    @GetMapping("/process-all")
    public String processAll() {
        batchProcessService.processAllUsersStreaming();
        return "全量流式处理完成";
    }
}


