package cn.wangbin.boot.module.iot.dal.dataobject.collectordevice;

import cn.wangbin.boot.framework.tenant.core.db.TenantBaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 采集连接配置表 DO
 *
 * @author system
 */
@TableName(value = "collector_connection", autoResultMap = true)
@KeySequence("collector_connection_seq")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CollectorConnectionDO extends TenantBaseDO {

    /**
     * 主键ID（自增），连接配置的唯一标识
     */
    @TableId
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
     * modbus 的slaveId  会从extJson 解析，如果有的话
     */
    private Integer slaveId;

    /**
     * 串口名：如 COM3、/dev/ttyS1（SERIAL有效）
     */
    private String serialPort;
    
    /**
     * 波特率：如 9600/19200/115200（SERIAL有效）
     */
    private Integer baudRate;
    
    /**
     * 数据位：常用 7/8（SERIAL有效）
     */
    private Integer dataBits;
    
    /**
     * 停止位：1/1.5/2（SERIAL有效）
     */
    private Double stopBits;
    
    /**
     * 校验位：none/odd/even/mark/space（SERIAL有效）
     */
    private String parity;
    
    /**
     * 流控：none/rtscts/xonxoff（SERIAL有效，可选）
     */
    private String flowControl;
    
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
    
    /**
     * 备注说明（配置备注）
     */
    private String remark;
    
}