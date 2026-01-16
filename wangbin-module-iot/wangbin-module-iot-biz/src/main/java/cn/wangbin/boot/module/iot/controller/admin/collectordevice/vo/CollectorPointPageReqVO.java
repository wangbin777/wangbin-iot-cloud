package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import cn.wangbin.boot.framework.common.pojo.PageParam;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采集点位配置表分页查询 VO
 *
 * @author system
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CollectorPointPageReqVO extends PageParam {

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
     * 数据类型：BOOLEAN / INT / FLOAT / DOUBLE / STRING
     */
    private String dataType;
    
    /**
     * 读写类型：R / RW / W
     */
    private String readWrite;
    
    /**
     * 采集模式：POLLING / SUBSCRIPTION
     */
    private String collectionMode;
    
    /**
     * 状态：1启用 0停用
     */
    private Integer status;
    
}