package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import cn.wangbin.boot.framework.common.pojo.PageParam;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采集设备分组分页查询 VO
 *
 * @author system
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CollectorDeviceGroupPageReqVO extends PageParam {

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
    
}