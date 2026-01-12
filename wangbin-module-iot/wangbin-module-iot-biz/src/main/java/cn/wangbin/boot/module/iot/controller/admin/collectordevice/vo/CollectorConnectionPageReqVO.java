package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import cn.wangbin.boot.framework.common.pojo.PageParam;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 采集连接配置表分页查询 VO
 *
 * @author system
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CollectorConnectionPageReqVO extends PageParam {

    /**
     * 连接类型：TCP/UDP/SERIAL
     */
    private String connectionType;
    
    /**
     * 主机地址：IP或域名（TCP/UDP有效）
     */
    private String host;
    
    /**
     * 端口号（TCP/UDP有效）
     */
    private Integer port;
    
    /**
     * 串口名：如 COM3、/dev/ttyS1（SERIAL有效）
     */
    private String serialPort;
    
}