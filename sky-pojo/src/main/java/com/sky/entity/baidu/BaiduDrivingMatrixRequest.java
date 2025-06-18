package com.sky.entity.baidu;

import com.sky.entity.LatLng;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 百度地图 - 批量算路（驾车）请求参数对象
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Component
public class BaiduDrivingMatrixRequest {


    private String ak = "DN2fGAwD7qTcDRVx208Z8JAPLlpTo9Hk";              // 必填：用户AK
    private String origins;         // 必填：起点坐标列表，格式："lat,lng|lat,lng"
    private String destinations;    // 必填：终点坐标列表，格式："lat,lng|lat,lng"
    private String tactics;         // 非必填：路线策略，默认13（距离最短不考虑路况）
    private String ridingType;      // 非必填：骑行类型，默认0（普通自行车）
    private Integer roadPrefer;        // 非必填：算路方案，默认0（默认路线）
    private String output;              // 非必填：输出格式，默认json
    private String coordType;           // 非必填：坐标类型，默认bd09ll
    private Integer retStraightDist;    // 非必填：是否返回直线距离，默认0（返回实际路线）




    public String buildUrl(String ak, List<LatLng> origins, List<LatLng> destinations) {


        StringBuilder urlBuilder = new StringBuilder("https://api.map.baidu.com/routematrix/v2/driving?");
        urlBuilder.append("ak=").append(URLEncoder.encode(ak, StandardCharsets.UTF_8));

        urlBuilder.append("&origins=").append(formatLatLngList(origins));
        urlBuilder.append("&destinations=").append(formatLatLngList(destinations));

        if (tactics != null) {
            urlBuilder.append("&tactics=").append(URLEncoder.encode(tactics, StandardCharsets.UTF_8));
        }
        if (ridingType != null) {
            urlBuilder.append("&riding_type=").append(URLEncoder.encode(ridingType, StandardCharsets.UTF_8));
        }
        if (roadPrefer != null) {
            urlBuilder.append("&road_prefer=").append(roadPrefer);
        }
        if (output != null) {
            urlBuilder.append("&output=").append(URLEncoder.encode(output, StandardCharsets.UTF_8));
        }
        if (coordType != null) {
            urlBuilder.append("&coord_type=").append(URLEncoder.encode(coordType, StandardCharsets.UTF_8));
        }
        if (retStraightDist != null) {
            urlBuilder.append("&ret_straight_dist=").append(retStraightDist);
        }

        return urlBuilder.toString();
    }


    // 辅助方法：将 LatLng 列表转换为字符串格式："lat,lng|lat,lng"
    public String formatLatLngList(List<LatLng> latLngs) {
        return latLngs.stream()
                .map(latLng -> String.format("%.6f,%.6f", latLng.getLat(), latLng.getLng()))
                .collect(Collectors.joining("|"));
    }

}