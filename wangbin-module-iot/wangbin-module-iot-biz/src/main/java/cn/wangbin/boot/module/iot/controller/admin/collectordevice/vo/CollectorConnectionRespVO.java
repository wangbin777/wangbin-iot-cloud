package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * 采集连接配置表响应 VO
 *
 * @author system
 */
@Data
public class CollectorConnectionRespVO {

    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 连接类型：TCP/UDP/SERIAL（决定哪些字段生效）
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
     * opc的地址 协议ip与host无法拼接的情况
     */
    private String  url;

    /**
     * 连接超时毫秒：建立连接超时（TCP/UDP/部分串口库有效）
     */
    private Integer connectTimeoutMs;
    
    /**
     * 读超时毫秒：等待响应超时（通用）
     */
    private Integer readTimeoutMs;
    
    /**
     * 写超时毫秒：发送数据超时（通用）
     */
    private Integer writeTimeoutMs;
    
    /**
     * 重试次数：请求失败后的重试（通用）
     */
    private Integer retries;
    
    /**
     * 扩展连接参数JSON：放少用/库相关字段，如 rts/dtr/echo/本地绑定网卡/TLS等
     */
    private String extJson;
    


}