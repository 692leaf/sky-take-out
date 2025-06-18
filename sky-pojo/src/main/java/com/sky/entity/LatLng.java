package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LatLng {

    private Double lat; //纬度
    private Double lng; //经度



    public String to(){
        return lat + "," + lng;
    }

}
