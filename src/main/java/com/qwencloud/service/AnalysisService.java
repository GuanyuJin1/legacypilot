package com.qwencloud.service;

import com.qwencloud.entity.AnalysisTask;
import org.springframework.stereotype.Service;

@Service
public class AnalysisService {

    public AnalysisTask getStatus() {
        return new AnalysisTask(null, "ready");
    }
}
