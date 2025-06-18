package com.sky.constant;


public class BaiduConstant {

    // ================== 请求参数常量 ==================

    public static final String AK = "ak"; // 用户申请的百度地图API访问密钥
    public static final String ORIGINS = "origins"; // 起点坐标或POI信息，格式：纬度,经度 或 纬度,经度;uid
    public static final String DESTINATIONS = "destinations"; // 终点坐标或POI信息，格式同上
    public static final String TACTICS = "tactics"; // 路线规划策略，用于驾车/摩托车
    public static final String RIDING_TYPE = "riding_type"; // 骑行类型，0为普通自行车，1为电动自行车
    public static final String ROAD_PREFER = "road_prefer"; // 算路偏好方案，0为默认路线，3为无逆行无阶梯路线
    public static final String OUTPUT = "output"; // 返回结果格式，json 或 xml，默认为 json
    public static final String COORD_TYPE = "coord_type"; // 坐标类型，如 bd09ll、gcj02、wgs84 等
    public static final String RET_STRAIGHT_DIST = "ret_straight_dist"; // 是否返回直线距离，0为路线距离，1为直线距离

    // 地理编码相关参数（Geocoding）
    public static final String ADDRESS = "address"; // 待解析地址字符串，结构越完整解析越准确
    public static final String CITY = "city"; // 指定地址所在城市，用于过滤结果
    public static final String RET_COORDTYPE = "ret_coordtype"; // 返回坐标的类型，如 gcj02ll、bd09mc 等
    public static final String SN = "sn"; // 若AK使用SN签名验证时必须传入该参数
    public static final String CALLBACK = "callback"; // JSONP回调函数名，用于跨域请求
    public static final String EXTENSION_ANALYS_LEVEL = "extension_analys_level"; // 是否返回最小地址结构信息字段


    // ================== 请求地址 ==================

    public static final String ROUTE_MATRIX_URL = "https://api.map.baidu.com/routematrix/v2/driving"; // 批量路径计算接口URL
    public static final String GEOCODING_URL = "https://api.map.baidu.com/geocoding/v3/"; // 地址转坐标的地理编码接口URL


    // ================== 响应字段常量 ==================

    public static final String STATUS = "status"; // 接口调用状态码，0表示成功
    public static final String MESSAGE = "message"; // 状态描述信息
    public static final String RESULT = "result"; // 返回的主要结果数据对象

    // 地理编码响应字段
    public static final String LOCATION = "location"; // 位置信息对象，包含经纬度
    public static final String LNG = "lng"; // 经度值
    public static final String LAT = "lat"; // 纬度值
    public static final String PRECISE = "precise"; // 是否精确匹配，1为精确，0为模糊
    public static final String CONFIDENCE = "confidence"; // 解析精度，数值越大误差越小
    public static final String COMPREHENSION = "comprehension"; // 地址理解程度，分值越高解析越准确
    public static final String LEVEL = "level"; // 解析出的地址层级，如“道路”、“区县”等
    public static final String ANALYS_LEVEL = "analys_level"; // 最小解析结构层级，如“POI”、“门址”等


    // ================== 路线耗时与距离字段 ==================

    public static final String DISTANCE = "distance"; // 路线距离信息
    public static final String DURATION = "duration"; // 路线耗时信息
    public static final String TEXT = "text"; // 文本描述，如“5公里”，“30分钟”
    public static final String VALUE = "value"; // 数值单位，如米（m）、秒（s）


    // ================== 驾车策略（tactics）==================

    public static final String TACTICS_DRIVE_DEFAULT = "13"; // 默认策略：距离最短（不考虑路况）
    public static final String TACTICS_DRIVE_NO_HIGHWAY = "10"; // 不走高速
    public static final String TACTICS_DRIVE_NORMAL = "11"; // 多数用户常用的经验路线
    public static final String TACTICS_DRIVE_SHORT_DISTANCE_WITH_TRAFFIC = "12"; // 距离较短（考虑实时路况）
    public static final String TACTICS_DRIVE_SHORT_DISTANCE_NO_TRAFFIC = "13"; // 距离较短（不考虑路况）


    // ================== 摩托车策略 ==================

    public static final String TACTICS_MOTORCYCLE_DEFAULT = "12"; // 默认策略：距离最短
    public static final String TACTICS_MOTORCYCLE_NO_HIGHWAY = "10"; // 不走高速
    public static final String TACTICS_MOTORCYCLE_SHORTEST_TIME = "11"; // 最短时间策略


    // ================== 骑行类型（riding_type）==================

    public static final String RIDING_TYPE_BICYCLE = "0"; // 普通自行车
    public static final String RIDING_TYPE_EBIKE = "1";   // 电动自行车


    // ================== 坐标类型（coord_type）==================

    public static final String COORD_TYPE_BD09LL = "bd09ll";     // 百度经纬度坐标（默认）
    public static final String COORD_TYPE_BD09MC = "bd09mc";     // 百度墨卡托坐标
    public static final String COORD_TYPE_GCJ02 = "gcj02";       // 国测局加密坐标
    public static final String COORD_TYPE_WGS84 = "wgs84";       // GPS设备获取的原始坐标
    public static final String COORD_TYPE_GCJ02LL = "gcj02ll";   // 国测局加密坐标（重复定义，请注意去重）


    // ================== 输出格式（output）==================

    public static final String OUTPUT_JSON = "json"; // JSON格式输出
    public static final String OUTPUT_XML = "xml";   // XML格式输出


    // ================== 算路方案（road_prefer）==================

    public static final int ROAD_PREFER_DEFAULT = 0;         // 默认路线规划方式
    public static final int ROAD_PREFER_NO_U_TURN = 3;       // 不允许逆行且无阶梯的路线方案


    // ================== 返回直线距离（ret_straight_dist）==================

    public static final int RET_STRAIGHT_DIST_OFF = 0;       // 返回实际路线距离（默认）
    public static final int RET_STRAIGHT_DIST_ON = 1;        // 返回起点到终点的直线距离


    // ================== extension_analys_level ==================

    public static final String EXTENSION_ANALYS_ON = "1";        // 触发返回 analys_level 字段
    public static final String EXTENSION_ANALYS_OFF = "0";       // 不触发返回 analys_level 字段


    // ================== level 和 analys_level 支持的地址类型 ==================

    public static final String LEVEL_COUNTRY = "国家"; // 地址层级为国家
    public static final String LEVEL_PROVINCE = "省"; // 地址层级为省
    public static final String LEVEL_CITY = "城市"; // 地址层级为城市
    public static final String LEVEL_DISTRICT = "区县"; // 地址层级为区县
    public static final String LEVEL_TOWN = "乡镇"; // 地址层级为乡镇
    public static final String LEVEL_VILLAGE = "村庄"; // 地址层级为村庄
    public static final String LEVEL_ROAD = "道路"; // 地址层级为道路
    public static final String LEVEL_DOOR = "门址"; // 地址层级为具体门牌号
    public static final String LEVEL_POI = "POI"; // 地址层级为兴趣点（Point of Interest）
    public static final String LEVEL_UNKNOWN = "UNKNOWN"; // 地址层级未知








    //==============================异常状态===============================

    // 地理编码相关错误
    public static final String GEOCODING_FAILED = "地理编码失败，无法获取坐标信息";
    public static final String REVERSE_GEOCODING_FAILED = "逆地理编码失败，无法获取地址信息";

    // 路径规划相关错误
    public static final String ROUTE_MATRIX_FAILED = "路径规划接口调用失败";
    public static final String INVALID_ORIGIN = "起点坐标无效或格式错误";
    public static final String INVALID_DESTINATION = "终点坐标无效或格式错误";
    public static final String ORIGIN_AND_DESTINATION_TOO_FAR = "起点与终点距离过远，无法计算路线";
    public static final String NO_ROUTE_FOUND = "未找到可行路线";

    // 参数校验相关错误
    public static final String MISSING_AK = "百度地图AK密钥缺失，请检查配置";
    public static final String INVALID_AK = "百度地图AK密钥无效，请检查配置";
    public static final String INVALID_PARAMETER = "请求参数不合法";
    public static final String INVALID_COORDINATE_TYPE = "坐标类型不支持或格式错误";

    // 网络或服务端错误
    public static final String BAIDU_API_TIMEOUT = "百度地图API调用超时";
    public static final String BAIDU_SERVER_ERROR = "百度地图服务器内部错误";
    public static final String BAIDU_API_UNAVAILABLE = "百度地图API暂时不可用";
    public static final String BAIDU_RATE_LIMIT_EXCEEDED = "百度地图API调用频率超出限制";

    // 其他通用错误
    public static final String UNKNOWN_BAIDU_ERROR = "未知的百度地图错误";
    public static final String DISTANCE_OUT_OF_DELIVERY = "配送距离过长，无法配送";




    //==============================提示信息===============================

    public static final String COORDINATE = "解析坐标为";

}
