package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import cn.wangbin.boot.framework.common.pojo.PageParam;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采集设备主表分页查询 VO
 *
 * @author system
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CollectorDevicePageReqVO extends PageParam {

    /**
     * 设备编码
     */
    private String deviceCode;
    
    /**
     * 设备名称
     */
    private String deviceName;
    
    /**
     * 设备别名
     */
    private String deviceAlias;
    
    /**
     * 分组ID
     */
    private Long groupId;
    
    /**
     * 协议类型
     */
    private String protocolType;
    
    /**
     * 连接配置ID
     */
    private Long connectionId;
    
    /**
     * 是否启用
     */
    private Boolean enabled;
    
    /**
     * 设备状态
     */
    private String status;
    
}