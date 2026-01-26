package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Schema(description = "管理后台 - 协议字段配置响应 VO")
@Data
public class ProtocolFieldConfigRespVO {

    @Schema(description = "字段名称", requiredMode = Schema.RequiredMode.REQUIRED, example = "slave_id")
    private String fieldName;

    @Schema(description = "字段类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "number")
    private String fieldType;

    @Schema(description = "字段标签", requiredMode = Schema.RequiredMode.REQUIRED, example = "从站ID")
    private String fieldLabel;

    @Schema(description = "是否必填", requiredMode = Schema.RequiredMode.REQUIRED, example = "true")
    private Boolean required;

    @Schema(description = "默认值", example = "1")
    private String defaultValue;

    @Schema(description = "选项列表（用于下拉框）", example = "[\"none\",\"odd\",\"even\"]")
    private String[] options;

    public static List<ProtocolFieldConfigRespVO> buildProtocolFields(String protocolType) {
        List<ProtocolFieldConfigRespVO> fields = new ArrayList<>();
        //fields.add(createFieldConfig("sslCertPath", "string", "sslCert", false, "1", null));
        //fields.add(createFieldConfig("sslKeyPath", "string", "sslKeyPath", false, "1", null));

        switch (protocolType.toUpperCase()) {
            case "MODBUS_RTU":
                fields.add(createFieldConfig("slaveId", "number", "从站ID", true, "1", null));
                fields.add(createFieldConfig("serialPort", "string", "串口", true, "COM1", null));
                fields.add(createFieldConfig("baudRate", "number", "波特率", true, "9600", null));
                fields.add(createFieldConfig("dataBits", "number", "数据位", true, "8", null));
                fields.add(createFieldConfig("stopBits", "number", "停止位", true, "1", null));
                fields.add(createFieldConfig("byteOrder", "string", "字节顺序", true, "BIG_ENDIAN", new String[]{"BIG_ENDIAN", "LITTLE_ENDIAN"}));
                fields.add(createFieldConfig("interFrameDelay", "number", "帧间延时(ms)", true, "5", null));
                fields.add(createFieldConfig("parity", "string", "校验位", true, "none", new String[]{"none", "odd", "even"}));
                fields.add(createFieldConfig("flowControl", "string", "流控", false, "none", new String[]{"none", "rtscts", "xonxoff"}));
                break;
            case "MODBUS_TCP":
                fields.add(createFieldConfig("slaveId", "number", "从站ID", true, "1", null));
                fields.add(createFieldConfig("byteOrder", "string", "字节顺序", true, "BIG_ENDIAN", new String[]{"BIG_ENDIAN", "LITTLE_ENDIAN"}));
                fields.add(createFieldConfig("interFrameDelay", "number", "帧间延时(ms)", true, "5", null));
                fields.add(createFieldConfig("parity", "string", "校验位", true, "none", new String[]{"none", "odd", "even"}));
                fields.add(createFieldConfig("flowControl", "string", "流控", false, "none", new String[]{"none", "rtscts", "xonxoff"}));
                break;
            case "OPC_UA":
                fields.add(createFieldConfig("endpointUrl", "string", "EndpointUrl(可选，优先于host/port)", false, "opc.tcp://127.0.0.1:4840", null));
                fields.add(createFieldConfig("securityPolicy", "string", "安全策略", true, "None", new String[]{"None","Basic128Rsa15","Basic256","Basic256Sha256","Aes128_Sha256_RsaOaep","Aes256_Sha256_RsaPss"}));
                fields.add(createFieldConfig("securityMode", "string", "安全模式", true, "None", new String[]{"Invalid","None","Sign","SignAndEncrypt"}));
                fields.add(createFieldConfig("authType", "string", "认证方式", true, "ANONYMOUS", new String[]{"ANONYMOUS","USERNAME","CERT"}));
                fields.add(createFieldConfig("username", "string", "用户名", false, "user", null));
                fields.add(createFieldConfig("password", "string", "密码", false, "pass", null));
                fields.add(createFieldConfig("clientCertPath", "string", "客户端证书路径(PFX/PEM)", false, "", null));
                fields.add(createFieldConfig("clientCertPassword", "string", "客户端证书密码", false, "", null));
                fields.add(createFieldConfig("trustAllServerCert", "boolean", "信任所有服务端证书(不推荐生产)", false, "false", new String[]{"true","false"}));
                fields.add(createFieldConfig("namespaceUri", "string", "默认命名空间URI(可选)", false, "", null));
                break;

            // ===================== 你新增的协议：从这里开始 =====================

            case "OPC_DA":
                // OPC DA 基本都跑在 Windows / DCOM
                fields.add(createFieldConfig("progId", "string", "OPC Server ProgID", true, "Matrikon.OPC.Simulation.1", null));
                fields.add(createFieldConfig("clsid", "string", "CLSID(可选)", false, "", null));
                fields.add(createFieldConfig("domain", "string", "域(可选)", false, "", null));
                fields.add(createFieldConfig("username", "string", "用户名(DCOM)", false, "", null));
                fields.add(createFieldConfig("password", "string", "密码(DCOM)", false, "", null));
                fields.add(createFieldConfig("locale", "string", "Locale(可选)", false, "zh-CN", null));
                fields.add(createFieldConfig("comClsidMode", "string", "连接方式", false, "PROGID", new String[]{"PROGID","CLSID"}));
                fields.add(createFieldConfig("connectTimeoutMs", "number", "连接超时(ms)", false, "10000", null));
                fields.add(createFieldConfig("readMode", "string", "采集方式", true, "SYNC_READ", new String[]{"SYNC_READ","ASYNC_CALLBACK"}));
                fields.add(createFieldConfig("updateRateMs", "number", "订阅刷新周期(ms)", false, "1000", null));
                break;

            case "SNMP":
                fields.add(createFieldConfig("version", "string", "SNMP版本", true, "v2c", new String[]{"v1","v2c","v3"}));
                fields.add(createFieldConfig("community", "string", "Community(v1/v2c)", false, "public", null));
                fields.add(createFieldConfig("transport", "string", "传输层", false, "udp", new String[]{"udp","tcp"}));
                fields.add(createFieldConfig("retry", "number", "重试次数", false, "1", null));
                fields.add(createFieldConfig("timeoutMs", "number", "超时(ms)", false, "2000", null));
                // v3
                fields.add(createFieldConfig("securityLevel", "string", "安全级别(v3)", false, "NOAUTH_NOPRIV", new String[]{"NOAUTH_NOPRIV","AUTH_NOPRIV","AUTH_PRIV"}));
                fields.add(createFieldConfig("securityName", "string", "安全用户名(v3)", false, "", null));
                fields.add(createFieldConfig("authProtocol", "string", "认证协议(v3)", false, "SHA", new String[]{"MD5","SHA","SHA256","SHA512"}));
                fields.add(createFieldConfig("authPassphrase", "string", "认证密码(v3)", false, "", null));
                fields.add(createFieldConfig("privProtocol", "string", "加密协议(v3)", false, "AES128", new String[]{"DES","AES128","AES192","AES256"}));
                fields.add(createFieldConfig("privPassphrase", "string", "加密密码(v3)", false, "", null));
                break;

            case "COAP":
                fields.add(createFieldConfig("scheme", "string", "协议", true, "coap", new String[]{"coap","coaps"}));
                fields.add(createFieldConfig("uriPath", "string", "资源路径", true, "/temperature", null));
                fields.add(createFieldConfig("method", "string", "请求方法", true, "GET", new String[]{"GET","POST","PUT","DELETE"}));
                fields.add(createFieldConfig("confirmable", "boolean", "是否CON消息", false, "true", new String[]{"true","false"}));
                fields.add(createFieldConfig("observeEnabled", "boolean", "是否Observe订阅", false, "false", new String[]{"true","false"}));
                fields.add(createFieldConfig("contentFormat", "string", "Content-Format", false, "application/json", new String[]{"text/plain","application/json","application/cbor"}));
                fields.add(createFieldConfig("accept", "string", "Accept", false, "application/json", new String[]{"*/*","application/json","application/cbor","text/plain"}));
                fields.add(createFieldConfig("token", "string", "Token(可选)", false, "", null));
                fields.add(createFieldConfig("dtlsPskIdentity", "string", "DTLS PSK身份(coaps)", false, "", null));
                fields.add(createFieldConfig("dtlsPskKey", "string", "DTLS PSK密钥(coaps)", false, "", null));
                fields.add(createFieldConfig("timeoutMs", "number", "超时(ms)", false, "2000", null));
                break;

            case "MQTT":
                fields.add(createFieldConfig("clientId", "string", "ClientId", true, "collector-${deviceId}", null));
                fields.add(createFieldConfig("username", "string", "用户名", false, "", null));
                fields.add(createFieldConfig("password", "string", "密码", false, "", null));
                fields.add(createFieldConfig("protocol", "string", "协议", true, "mqtt", new String[]{"mqtt","mqtts","ws","wss"}));
                fields.add(createFieldConfig("cleanSession", "boolean", "CleanSession", false, "true", new String[]{"true","false"}));
                fields.add(createFieldConfig("keepAliveSec", "number", "KeepAlive(秒)", false, "60", null));
                fields.add(createFieldConfig("qos", "number", "默认QoS", false, "0", new String[]{"0","1","2"}));
                fields.add(createFieldConfig("topic", "string", "订阅Topic(采集)", true, "telemetry/+/data", null));
                fields.add(createFieldConfig("topicFilterType", "string", "Topic匹配方式", false, "WILDCARD", new String[]{"EXACT","WILDCARD","REGEX"}));
                fields.add(createFieldConfig("payloadFormat", "string", "Payload格式", false, "JSON", new String[]{"JSON","TEXT","BINARY"}));
                fields.add(createFieldConfig("jsonPath", "string", "JSONPath提取(可选)", false, "$.value", null));
                fields.add(createFieldConfig("tlsEnabled", "boolean", "TLS启用", false, "false", new String[]{"true","false"}));
                fields.add(createFieldConfig("caCertPath", "string", "CA证书路径", false, "", null));
                fields.add(createFieldConfig("clientCertPath", "string", "客户端证书路径", false, "", null));
                fields.add(createFieldConfig("clientKeyPath", "string", "客户端私钥路径", false, "", null));
                break;

            case "IEC104":
                // IEC 60870-5-104
                fields.add(createFieldConfig("asduAddress", "number", "ASDU地址(站址)", true, "1", null));
                fields.add(createFieldConfig("commonAddress", "number", "公共地址(CA)", false, "1", null));
                fields.add(createFieldConfig("cotDefault", "number", "默认传送原因(COT)", false, "3", null));
                fields.add(createFieldConfig("t0Ms", "number", "T0连接建立超时(ms)", false, "30000", null));
                fields.add(createFieldConfig("t1Ms", "number", "T1确认超时(ms)", false, "15000", null));
                fields.add(createFieldConfig("t2Ms", "number", "T2无数据超时(ms)", false, "10000", null));
                fields.add(createFieldConfig("t3Ms", "number", "T3测试帧周期(ms)", false, "20000", null));
                fields.add(createFieldConfig("k", "number", "发送窗口K", false, "12", null));
                fields.add(createFieldConfig("w", "number", "接收窗口W", false, "8", null));
                fields.add(createFieldConfig("startDtOnConnect", "boolean", "连接后自动STARTDT", false, "true", new String[]{"true","false"}));
                fields.add(createFieldConfig("giOnConnect", "boolean", "连接后总召(GI)", false, "true", new String[]{"true","false"}));
                fields.add(createFieldConfig("giTimeoutMs", "number", "总召超时(ms)", false, "60000", null));
                fields.add(createFieldConfig("timeSyncOnConnect", "boolean", "连接后对时(可选)", false, "false", new String[]{"true","false"}));
                break;

            case "IEC61850":
                // MMS over TCP, 通常端口 102（你说 port 是公共字段就不加了）
                fields.add(createFieldConfig("iedName", "string", "IED名称(可选)", false, "", null));
                fields.add(createFieldConfig("apTitle", "string", "AP-Title(可选)", false, "", null));
                fields.add(createFieldConfig("aeQualifier", "number", "AE-Qualifier(可选)", false, "", null));
                fields.add(createFieldConfig("pSel", "string", "PSEL(可选)", false, "", null));
                fields.add(createFieldConfig("sSel", "string", "SSEL(可选)", false, "", null));
                fields.add(createFieldConfig("tSel", "string", "TSEL(可选)", false, "", null));
                fields.add(createFieldConfig("useTls", "boolean", "TLS(可选)", false, "false", new String[]{"true","false"}));
                fields.add(createFieldConfig("tlsCaCertPath", "string", "CA证书路径(TLS)", false, "", null));
                fields.add(createFieldConfig("tlsClientCertPath", "string", "客户端证书路径(TLS)", false, "", null));
                fields.add(createFieldConfig("tlsClientKeyPath", "string", "客户端私钥路径(TLS)", false, "", null));
                fields.add(createFieldConfig("modelFetchOnConnect", "boolean", "连接后拉取模型(SCL/ServerDirectory)", false, "true", new String[]{"true","false"}));
                fields.add(createFieldConfig("reportEnabled", "boolean", "是否启用Report(订阅)", false, "true", new String[]{"true","false"}));
                fields.add(createFieldConfig("giOnConnect", "boolean", "连接后GI(可选)", false, "false", new String[]{"true","false"}));
                fields.add(createFieldConfig("timeoutMs", "number", "超时(ms)", false, "5000", null));
                break;

            case "HTTP":
                fields.add(createFieldConfig("method", "string", "方法", true, "GET", new String[]{"GET","POST","PUT","DELETE"}));
                fields.add(createFieldConfig("path", "string", "Path", true, "/api/telemetry", null));
                fields.add(createFieldConfig("query", "string", "Query(可选)", false, "a=1&b=2", null));
                fields.add(createFieldConfig("headers", "string", "Headers(JSON字符串)", false, "{\"Authorization\":\"Bearer xxx\"}", null));
                fields.add(createFieldConfig("body", "string", "Body(可选，JSON字符串)", false, "{}", null));
                fields.add(createFieldConfig("contentType", "string", "Content-Type", false, "application/json", new String[]{"application/json","application/x-www-form-urlencoded","text/plain"}));
                fields.add(createFieldConfig("authType", "string", "认证", false, "NONE", new String[]{"NONE","BASIC","BEARER","APIKEY"}));
                fields.add(createFieldConfig("username", "string", "Basic用户名", false, "", null));
                fields.add(createFieldConfig("password", "string", "Basic密码", false, "", null));
                fields.add(createFieldConfig("token", "string", "Bearer Token", false, "", null));
                fields.add(createFieldConfig("apiKeyName", "string", "ApiKey名", false, "X-API-Key", null));
                fields.add(createFieldConfig("apiKeyValue", "string", "ApiKey值", false, "", null));
                fields.add(createFieldConfig("timeoutMs", "number", "超时(ms)", false, "5000", null));
                fields.add(createFieldConfig("verifyTls", "boolean", "校验证书", false, "true", new String[]{"true","false"}));
                break;

            case "WEBSOCKET":
                fields.add(createFieldConfig("url", "string", "URL(可选，优先于host/port)", false, "ws://127.0.0.1:8080/ws", null));
                fields.add(createFieldConfig("path", "string", "Path(当使用host/port拼接)", false, "/ws", null));
                fields.add(createFieldConfig("subprotocol", "string", "子协议(可选)", false, "", null));
                fields.add(createFieldConfig("headers", "string", "Headers(JSON字符串)", false, "{}", null));
                fields.add(createFieldConfig("authType", "string", "认证", false, "NONE", new String[]{"NONE","BASIC","BEARER","APIKEY"}));
                fields.add(createFieldConfig("token", "string", "Bearer Token", false, "", null));
                fields.add(createFieldConfig("pingIntervalSec", "number", "Ping间隔(秒)", false, "30", null));
                fields.add(createFieldConfig("reconnectEnabled", "boolean", "断线重连", false, "true", new String[]{"true","false"}));
                fields.add(createFieldConfig("reconnectIntervalMs", "number", "重连间隔(ms)", false, "3000", null));
                fields.add(createFieldConfig("messageFormat", "string", "消息格式", false, "JSON", new String[]{"JSON","TEXT","BINARY"}));
                fields.add(createFieldConfig("jsonPath", "string", "JSONPath提取(可选)", false, "$.value", null));
                break;

            default:
                break;
        }

        return fields;
    }

    private static ProtocolFieldConfigRespVO createFieldConfig(String fieldName, String fieldType, String fieldLabel, Boolean required, String defaultValue, String[] options) {
        ProtocolFieldConfigRespVO config = new ProtocolFieldConfigRespVO();
        config.setFieldName(fieldName);
        config.setFieldType(fieldType);
        config.setFieldLabel(fieldLabel);
        config.setRequired(required);
        config.setDefaultValue(defaultValue);
        config.setOptions(options);
        return config;
    }

}
