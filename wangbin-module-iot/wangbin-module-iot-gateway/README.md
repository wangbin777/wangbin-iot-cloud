### 1. 上行消息处理（设备到云）
主要类 ： IotMqttUpstreamHandler 路径 ： IotMqttUpstreamHandler.java

核心流程 ：

- handle() 方法：处理设备MQTT连接，包括认证、心跳、异常处理等
- publishHandler() 方法：监听设备发布的消息
- processMessage() 方法：解析主题，获取productKey和deviceName
- deviceMessageService.decodeDeviceMessage() ：解码设备消息
- handleBusinessRequest() 方法：发送消息到消息总线
- updateSubDeviceOnlineStatus() 方法：更新子设备在线状态
### 2. 下行消息处理（云到设备）
主要类 ： IotMqttDownstreamHandler 路径 ： IotMqttDownstreamHandler.java

核心流程 ：

- handleDownstreamMessage() 方法：处理下行消息，区分网关设备和子设备
- handleGatewayDeviceMessage() 方法：直接发送消息给网关设备
- handleSubDeviceMessage() 方法：通过关联网关转发消息给子设备
- deviceMessageService.encodeDeviceMessage() ：编码消息
- buildDownstreamTopic() 方法：构建下行消息主题
### 3. 消息编解码与发送
主要类 ： IotDeviceMessageService 及其实现 路径 ： IotDeviceMessageServiceImpl.java

核心功能 ：

- encodeDeviceMessage() ：编码设备消息
- decodeDeviceMessage() ：解码设备消息
- sendDeviceMessage() ：发送消息到消息总线
### 4. 连接管理
主要类 ： IotMqttConnectionManager 路径 ： IotMqttConnectionManager.java

核心功能 ：

- 管理设备连接状态
- 支持网关和子设备的在线状态管理
- 提供连接注册、注销和查询功能
- 发送消息到设备
### 5. 消息总线与业务处理
主要类 ： IotDeviceMessageServiceImpl （biz模块） 路径 ： IotDeviceMessageServiceImpl.java

核心功能 ：

- 处理设备上下线消息
- 处理属性上报消息
- 处理OTA升级进度消息
- 发送下行消息到指定网关
### 完整消息处理流程
1. 设备发送消息 → MQTT连接 → IotMqttUpstreamHandler.publishHandler()
2. 解析主题 → processMessage() → 获取productKey和deviceName
3. 解码消息 → deviceMessageService.decodeDeviceMessage()
4. 发送到消息总线 → handleBusinessRequest() → deviceMessageService.sendDeviceMessage()
5. 业务处理 → biz模块的 IotDeviceMessageServiceImpl 处理各种消息类型
6. 下行消息 → biz模块生成响应 → 发送到指定网关 → IotMqttDownstreamHandler.handleDownstreamMessage()
7. 编码发送 → encodeDeviceMessage() → 发送到设备