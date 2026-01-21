package cn.wangbin.boot.module.iot.dal.dataobject.collectordevice;

import cn.wangbin.boot.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 采集点位配置表 DO
 *
 * @author system
 */
@TableName(value = "collector_point", autoResultMap = true)
@KeySequence("collector_point_seq")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CollectorPointDO extends TenantBaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;
    
    /**
     * 设备ID（采集设备）
     */
    private String deviceId;
    
    /**
     * 点位ID（设备内唯一）
     */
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
    private String address;
    
    /**
     * 数据类型：BOOLEAN / INT / FLOAT / DOUBLE / STRING
     */
    private String dataType;
    
    /**
     * 读写类型：R / RW / W
     */
    private String readWriter;
    
    /**
     * 采集模式：POLLING / SUBSCRIPTION
     */
    private String collectionMode;
    
    /**
     * 状态：1启用 0停用
     */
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
     * 点位变化阈值
     */
    private Integer pointChangeThreshold;
    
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
    private Integer cacheEnabled;
    
    /**
     * 缓存时长（秒）
     */
    private Integer cacheDuration;
    
    /**
     * 是否启用告警
     */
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