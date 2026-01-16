package cn.wangbin.boot.module.iot.dal.dataobject.collectordevice;

import cn.wangbin.boot.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 采集设备运行态表 DO
 *
 * @author system
 */
@TableName(value = "collector_device_runtime", autoResultMap = true)
@KeySequence("collector_device_runtime_seq")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CollectorDeviceRuntimeDO extends TenantBaseDO {

    /**
     * 主键ID（自增）
     */
    @TableId
    private Long id;
    
    /**
     * 采集设备主键ID（关联collector_device.id，1:1）
     */
    private Long deviceId;
    
    /**
     * 是否在线：1在线/0离线（运行态）
     */
    private Boolean online;
    
    /**
     * 最后一次在线时间（运行态）
     */
    private LocalDateTime lastOnlineAt;
    
    /**
     * 最后一次心跳/成功采集时间（运行态，可选）
     */
    private LocalDateTime lastHeartbeatAt;
    
    /**
     * 最后错误码（运行态，可选，用于分类统计）
     */
    private String lastErrorCode;
    
    /**
     * 最后错误信息（运行态，可选，便于排障）
     */
    private String lastErrorMsg;
    
    /**
     * 当前连续失败重试次数（运行态）
     */
    private Integer retryCount;
    
    /**
     * 连续失败次数（运行态，可选）
     */
    private Integer consecutiveFail;
    
}