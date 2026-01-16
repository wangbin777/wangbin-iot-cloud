package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


/**
 * 采集点位配置表保存 VO
 *
 * @author system
 */
@Data
public class CollectorPointSaveReqVO {

    /**
     * ID，更新时必填
     */
    private Long id;
    
    /**
     * 设备ID（采集设备）
     */
    @NotBlank(message = "设备ID不能为空")
    private String deviceId;
    
    /**
     * 点位ID（设备内唯一）
     */
    @NotBlank(message = "点位ID不能为空")
    private String pointId;
    
    /**
     * 点位编码（IOA_0001 / COIL_001 等）
     */
    private String pointCode;
    
    /**
     * 点位名称
     */
    private String pointName;
    
    /**
     * 单元ID（Modbus unitId / IEC104 保留）
     */
    private Integer unitId;
    
    /**
     * 点位地址（IOA / 寄存器 / OID / NodeId / URI）
     */
    @NotBlank(message = "点位地址不能为空")
    private String address;
    
    /**
     * 数据类型：BOOLEAN / INT / FLOAT / DOUBLE / STRING
     */
    @NotBlank(message = "数据类型不能为空")
    private String dataType;
    
    /**
     * 读写类型：R / RW / W
     */
    @NotBlank(message = "读写类型不能为空")
    private String readWriter;
    
    /**
     * 采集模式：POLLING / SUBSCRIPTION
     */
    @NotBlank(message = "采集模式不能为空")
    private String collectionMode;
    
    /**
     * 状态：1启用 0停用
     */
    @NotNull(message = "状态不能为空")
    private Integer status;
    
    /**
     * 基础采集周期(ms)
     */
    private Integer baseCollectionInterval;
    
    /**
     * 最小采集周期(ms)
     */
    private Integer minCollectionInterval;
    
    /**
     * 最大采集周期(ms)
     */
    private Integer maxCollectionInterval;
    
    /**
     * 最小值
     */
    private Double minValue;
    
    /**
     * 最大值
     */
    private Double maxValue;
    
    /**
     * 单位
     */
    private String unit;
    
    /**
     * 采集优先级
     */
    private Integer priority;
    
    /**
     * 默认值
     */
    private String defaultValue;
    
    /**
     * 是否启用点位缓存
     */
    @NotNull(message = "是否启用点位缓存不能为空")
    private Integer cacheEnabled;
    
    /**
     * 缓存时长（秒）
     */
    private Integer cacheDuration;
    
    /**
     * 是否启用告警
     */
    @NotNull(message = "是否启用告警不能为空")
    private Integer alarmEnabled;
    
    /**
     * 告警规则 JSON
     */
    private String alarmRule;
    
    /**
     * 扩展配置（上报字段、设备信息等）
     */
    private String additionalConfig;
    
    /**
     * 备注说明
     */
    private String remark;
    
}