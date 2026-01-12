package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 采集设备分组响应 VO
 *
 * @author system
 */
@Data
public class CollectorDeviceGroupRespVO {

    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 分组编码
     */
    private String groupCode;
    
    /**
     * 分组名称
     */
    private String groupName;
    
    /**
     * 父分组ID
     */
    private Long parentId;
    
    /**
     * 排序号
     */
    private Integer sortNo;
    
    /**
     * 备注说明
     */
    private String remark;
    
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