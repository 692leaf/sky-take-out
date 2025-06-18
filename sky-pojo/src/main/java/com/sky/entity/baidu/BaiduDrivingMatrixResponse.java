package com.sky.entity.baidu;

import lombok.Data;

import java.util.List;

/**
 * 百度地图 - 批量算路（驾车）响应结果对象
 */
@Data
public class BaiduDrivingMatrixResponse {
    private int status;
    private String message;
    private List<ResultItem> result;
    @Data
    public static class ResultItem {        // 内部类：每对起点-终点的结果
        private Distance distance;
        private Duration duration;
    }
    @Data
    public static class Distance {      // 距离信息
        private String text;
        private double value;
    }
    @Data
    public static class Duration {      // 耗时信息
        private String text;
        private double value;
    }

}