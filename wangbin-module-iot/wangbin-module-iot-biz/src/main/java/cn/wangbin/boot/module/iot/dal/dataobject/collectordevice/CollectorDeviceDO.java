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
 * 采集设备主表 DO
 *
 * @author system
 */
@TableName(value = "collector_device", autoResultMap = true)
@KeySequence("collector_device_seq")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CollectorDeviceDO extends TenantBaseDO {

    /**
     * 主键ID（自增），内部关联用
     */
    @TableId
    private Long id;
    
    /**
     * 采集设备唯一业务ID（用户配置/导入用），如 PLC001
     */
    private String deviceCode;
    
    /**
     * 采集设备名称（展示用），如 西门子S7-1200 PLC
     */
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
    private String protocolType;
    
    /**
     * 连接配置ID（关联collector_connection.id），描述TCP/UDP/串口等连接参数
     */
    private Long connectionId;
    
    /**
     * 采集周期（毫秒）：调度器多久采一次（配置项）
     */
    private Integer collectionIntervalMs;
    
    /**
     * 上报周期（秒）：若系统支持采集后周期性上报，此处为配置项（可选）
     */
    private Integer reportIntervalS;
    
    /**
     * 是否启用：1启用/0禁用（配置开关）
     */
    private Boolean enabled;
    
    /**
     * 设备状态：OFFLINE/ONLINE/DISABLED/ERROR（运行态展示，可由runtime同步）
     */
    private String status;
    
    /**
     * 备注说明（配置备注）
     */
    private String remark;
    
}