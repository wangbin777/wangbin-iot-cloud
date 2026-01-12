package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 采集设备运行态表响应 VO
 *
 * @author system
 */
@Data
public class CollectorDeviceRuntimeRespVO {

    /**
     * 主键ID（自增）
     */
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
    
    /**
     * 创建者
     */
    private String creator;
    
    /**
     * 创建时间
     */
    private LocalDateTime createTime;
    
    /**
     * 更新者
     */
    private String updater;
    
    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
    
}