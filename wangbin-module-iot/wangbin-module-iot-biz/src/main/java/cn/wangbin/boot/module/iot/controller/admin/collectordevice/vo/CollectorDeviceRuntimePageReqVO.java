package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import cn.wangbin.boot.framework.common.pojo.PageParam;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采集设备运行态表分页查询 VO
 *
 * @author system
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CollectorDeviceRuntimePageReqVO extends PageParam {

    /**
     * 设备ID
     */
    private Long deviceId;
    
    /**
     * 是否在线：1在线/0离线
     */
    private Boolean online;
    
    /**
     * 最后错误码
     */
    private String lastErrorCode;
    
}