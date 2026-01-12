package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import jakarta.validation.constraints.NotNull;
import lombok.Data;


/**
 * 采集设备运行态表保存 VO
 *
 * @author system
 */
@Data
public class CollectorDeviceRuntimeSaveReqVO {

    /**
     * ID，更新时必填
     */
    private Long id;
    
    /**
     * 采集设备主键ID（关联collector_device.id，1:1）
     */
    @NotNull(message = "设备ID不能为空")
    private Long deviceId;
    
    /**
     * 是否在线：1在线/0离线（运行态）
     */
    @NotNull(message = "在线状态不能为空")
    private Boolean online;
    
    /**
     * 最后一次在线时间（运行态）
     */
    private String lastOnlineAt;
    
    /**
     * 最后一次心跳/成功采集时间（运行态，可选）
     */
    private String lastHeartbeatAt;
    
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
    @NotNull(message = "重试次数不能为空")
    private Integer retryCount;
    
    /**
     * 连续失败次数（运行态，可选）
     */
    private Integer consecutiveFail;
    
}