package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


/**
 * 采集设备主表保存 VO
 *
 * @author system
 */
@Data
public class CollectorDeviceSaveReqVO {

    /**
     * ID，更新时必填
     */
    private Long id;
    
    /**
     * 采集设备唯一业务ID（用户配置/导入用），如 PLC001
     */
    @NotBlank(message = "设备编码不能为空")
    private String deviceCode;
    
    /**
     * 采集设备名称（展示用），如 西门子S7-1200 PLC
     */
    @NotBlank(message = "设备名称不能为空")
    private String deviceName;
    
    /**
     * 采集设备别名（可选，用于更友好的展示/搜索）
     */
    private String deviceAlias;
    
    /**
     * 采集设备分组ID（关联collector_device_group.id，可选）
     */
    private Long groupId;
    
    /**
     * 采集协议类型：MODBUS_TCP/MODBUS_RTU/IEC104/OPC_UA/COAP/SNMP等
     */
    @NotBlank(message = "协议类型不能为空")
    private String protocolType;
    
    /**
     * 连接配置ID（关联collector_connection.id），描述TCP/UDP/串口等连接参数
     */
    @NotNull(message = "连接配置ID不能为空")
    private Long connectionId;
    
    /**
     * 采集周期（毫秒）：调度器多久采一次（配置项）
     */
    @NotNull(message = "采集周期不能为空")
    private Integer collectionIntervalMs;
    
    /**
     * 上报周期（秒）：若系统支持采集后周期性上报，此处为配置项（可选）
     */
    private Integer reportIntervalS;
    
    /**
     * 是否启用：1启用/0禁用（配置开关）
     */
    @NotNull(message = "启用状态不能为空")
    private Boolean enabled;
    
    /**
     * 备注说明（配置备注）
     */
    private String remark;
    
}