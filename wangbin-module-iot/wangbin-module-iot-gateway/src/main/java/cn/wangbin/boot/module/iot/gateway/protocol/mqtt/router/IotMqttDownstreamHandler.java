package cn.wangbin.boot.module.iot.gateway.protocol.mqtt.router;

import cn.hutool.core.util.StrUtil;
import cn.wangbin.boot.module.iot.core.mq.message.IotDeviceMessage;
import cn.wangbin.boot.module.iot.core.util.IotDeviceMessageUtils;
import cn.wangbin.boot.module.iot.gateway.protocol.mqtt.manager.IotMqttConnectionManager;
import cn.wangbin.boot.module.iot.gateway.service.device.message.IotDeviceMessageService;
import cn.wangbin.boot.module.iot.gateway.util.IotMqttTopicUtils;
import io.netty.handler.codec.mqtt.MqttQoS;
import io.vertx.mqtt.MqttEndpoint;
import lombok.extern.slf4j.Slf4j;

/**
 * IoT 网关 MQTT 协议：下行消息处理器
 * <p>
 * 专门处理下行消息的业务逻辑，包括：
 * 1. 消息编码
 * 2. 主题构建
 * 3. 消息发送
 * <p>
 * 支持网关设备和子设备的下行消息发送：
 * - 网关设备：通过直接的 MQTT 连接发送
 * - 子设备：通过关联的网关设备转发发送
 *
 * @author w源码
 */
@Slf4j
public class IotMqttDownstreamHandler {

    private final IotDeviceMessageService deviceMessageService;

    private final IotMqttConnectionManager connectionManager;

    public IotMqttDownstreamHandler(IotDeviceMessageService deviceMessageService,
                                    IotMqttConnectionManager connectionManager) {
        this.deviceMessageService = deviceMessageService;
        this.connectionManager = connectionManager;
    }

    /**
     * 处理下行消息
     *
     * @param message 设备消息
     * @return 是否处理成功
     */
    public boolean handleDownstreamMessage(IotDeviceMessage message) {
        try {
            // 1. 基础校验
            if (message == null || message.getDeviceId() == null) {
                log.warn("[handleDownstreamMessage][消息或设备 ID 为空，忽略处理]");
                return false;
            }

            Long deviceId = message.getDeviceId();

            // 2. 检查是网关设备还是子设备
            if (connectionManager.isDeviceOnline(deviceId)) {
                // 网关设备：直接发送
                return handleGatewayDeviceMessage(message);
            } else if (connectionManager.isSubDeviceOnline(deviceId)) {
                // 子设备：通过关联的网关发送
                return handleSubDeviceMessage(message);
            } else {
                log.warn("[handleDownstreamMessage][设备离线，无法发送消息，设备 ID：{}]", deviceId);
                return false;
            }
        } catch (Exception e) {
            if (message != null) {
                log.error("[handleDownstreamMessage][处理下行消息异常，设备 ID：{}，错误：{}]",
                        message.getDeviceId(), e.getMessage(), e);
            }
            return false;
        }
    }

    /**
     * 处理网关设备消息
     *
     * @param message 设备消息
     * @return 是否发送成功
     */
    private boolean handleGatewayDeviceMessage(IotDeviceMessage message) {
        Long deviceId = message.getDeviceId();

        // 1. 获取连接信息
        IotMqttConnectionManager.ConnectionInfo connectionInfo = connectionManager.getConnectionInfoByDeviceId(deviceId);
        if (connectionInfo == null) {
            log.warn("[handleGatewayDeviceMessage][连接信息不存在，设备 ID：{}]", deviceId);
            return false;
        }

        // 2. 编码消息
        byte[] payload = deviceMessageService.encodeDeviceMessage(message, connectionInfo.getProductKey(),
                connectionInfo.getDeviceName());
        if (payload == null || payload.length == 0) {
            log.warn("[handleGatewayDeviceMessage][消息编码失败，设备 ID：{}]", deviceId);
            return false;
        }

        // 3. 构建主题
        String topic = buildDownstreamTopic(message, connectionInfo);
        if (StrUtil.isBlank(topic)) {
            log.warn("[handleGatewayDeviceMessage][主题构建失败，设备 ID：{}，方法：{}]",
                    deviceId, message.getMethod());
            return false;
        }

        // 4. 发送消息
        boolean success = connectionManager.sendToDevice(deviceId, topic, payload, MqttQoS.AT_LEAST_ONCE.value(), false);
        if (success) {
            log.debug("[handleGatewayDeviceMessage][网关设备消息发送成功，设备 ID：{}，主题：{}]",
                    deviceId, topic);
        } else {
            log.warn("[handleGatewayDeviceMessage][网关设备消息发送失败，设备 ID：{}，主题：{}]",
                    deviceId, topic);
        }
        return success;
    }

    /**
     * 处理子设备消息（通过网关转发）
     *
     * @param message 设备消息
     * @return 是否发送成功
     */
    private boolean handleSubDeviceMessage(IotDeviceMessage message) {
        Long subDeviceId = message.getDeviceId();

        // 1. 获取关联的网关连接
        MqttEndpoint gatewayEndpoint = connectionManager.getGatewayEndpointBySubDeviceId(subDeviceId);
        if (gatewayEndpoint == null) {
            log.warn("[handleSubDeviceMessage][子设备关联的网关离线，设备 ID：{}]", subDeviceId);
            return false;
        }

        // 2. 获取网关的连接信息
        IotMqttConnectionManager.ConnectionInfo gatewayConnectionInfo = connectionManager.getConnectionInfo(gatewayEndpoint);
        if (gatewayConnectionInfo == null) {
            log.warn("[handleSubDeviceMessage][网关连接信息不存在，子设备 ID：{}]", subDeviceId);
            return false;
        }

        // 3. 获取子设备的产品信息和设备名称
        // 由于 gateway 模块无法直接调用 biz 模块，这里需要通过消息中的 productKey 和 deviceName
        // 或者通过消息总线传递设备信息
        // 简化处理：假设消息中包含足够的编解码信息
        String subDeviceProductKey = null;
        String subDeviceName = null;

        // 尝试从消息的 data 字段获取（如果有的话）
        if (message.getData() != null && message.getData() instanceof java.util.Map) {
            java.util.Map<?, ?> dataMap = (java.util.Map<?, ?>) message.getData();
            Object productKey = dataMap.get("productKey");
            Object deviceName = dataMap.get("deviceName");
            if (productKey != null && deviceName != null) {
                subDeviceProductKey = productKey.toString();
                subDeviceName = deviceName.toString();
            }
        }

        if (StrUtil.hasBlank(subDeviceProductKey, subDeviceName)) {
            log.warn("[handleSubDeviceMessage][无法获取子设备信息，设备 ID：{}]，请确保消息中包含 productKey 和 deviceName", subDeviceId);
            return false;
        }

        // 4. 编码消息（使用子设备的产品信息和设备名称）
        byte[] payload = deviceMessageService.encodeDeviceMessage(message, subDeviceProductKey, subDeviceName);
        if (payload == null || payload.length == 0) {
            log.warn("[handleSubDeviceMessage][子设备消息编码失败，设备 ID：{}]", subDeviceId);
            return false;
        }

        // 5. 构建主题（使用子设备的产品信息和设备名称）
        String topic = IotMqttTopicUtils.buildTopicByMethod(
                message.getMethod(), subDeviceProductKey, subDeviceName, false);

        if (StrUtil.isBlank(topic)) {
            log.warn("[handleSubDeviceMessage][子设备主题构建失败，设备 ID：{}，方法：{}]",
                    subDeviceId, message.getMethod());
            return false;
        }

        // 6. 通过网关发送消息
        try {
            gatewayEndpoint.publish(topic, io.vertx.core.buffer.Buffer.buffer(payload),
                    MqttQoS.AT_LEAST_ONCE, false, false);
            log.info("[handleSubDeviceMessage][子设备消息通过网关发送成功，子设备 ID：{}，网关 ID：{}，主题：{}]",
                    subDeviceId, gatewayConnectionInfo.getDeviceId(), topic);
            return true;
        } catch (Exception e) {
            log.error("[handleSubDeviceMessage][子设备消息发送失败，子设备 ID：{}，网关 ID：{}，错误：{}]",
                    subDeviceId, gatewayConnectionInfo.getDeviceId(), e.getMessage());
            return false;
        }
    }

    /**
     * 构建下行消息主题
     *
     * @param message        设备消息
     * @param connectionInfo 连接信息
     * @return 主题
     */
    private String buildDownstreamTopic(IotDeviceMessage message,
                                        IotMqttConnectionManager.ConnectionInfo connectionInfo) {
        String method = message.getMethod();
        if (StrUtil.isBlank(method)) {
            return null;
        }

        // 使用工具类构建主题，支持回复消息处理
        boolean isReply = IotDeviceMessageUtils.isReplyMessage(message);
        return IotMqttTopicUtils.buildTopicByMethod(method, connectionInfo.getProductKey(),
                connectionInfo.getDeviceName(), isReply);
    }

}
