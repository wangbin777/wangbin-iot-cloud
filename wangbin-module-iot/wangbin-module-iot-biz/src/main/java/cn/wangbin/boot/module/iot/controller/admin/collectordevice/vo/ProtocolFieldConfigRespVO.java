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

        switch (protocolType.toUpperCase()) {
            case "MODBUS_RTU":
                fields.add(createFieldConfig("slaveId", "number", "从站ID", true, "1", null));
                fields.add(createFieldConfig("serialPort", "string", "串口", true, "COM1", null));
                fields.add(createFieldConfig("baudRate", "number", "波特率", true, "9600", null));
                fields.add(createFieldConfig("dataBits", "number", "数据位", true, "8", null));
                fields.add(createFieldConfig("stopBits", "number", "停止位", true, "1", null));
                fields.add(createFieldConfig("byteOrder", "string", "字节顺序", true, "ABCD(大端序)", new String[]{"ABCD(大端序)", "DCBA(小端序)", "BADC(中端序)"}));
                fields.add(createFieldConfig("interFrameDelay", "number", "帧间延时(ms)", true, "5", null));
                fields.add(createFieldConfig("parity", "string", "校验位", true, "none", new String[]{"none", "odd", "even", "mark", "space"}));
                fields.add(createFieldConfig("flowControl", "string", "流控", false, "none", new String[]{"none", "rtscts", "xonxoff"}));
                break;
            case "MODBUS_TCP":
                fields.add(createFieldConfig("slaveId", "number", "从站ID", true, "1", null));
                fields.add(createFieldConfig("host", "string", "主机地址", true, "192.168.1.100", null));
                fields.add(createFieldConfig("port", "number", "端口号", true, "502", null));
                break;
            case "OPC_UA":
                fields.add(createFieldConfig("securityPolicy", "number", "安全策略(不支持)", true, "None", new String[]{"None"}));
                fields.add(createFieldConfig("securityMode", "number", "安全模式(不支持)", true, "None", new String[]{"None","Sign","SignAndEncrypt"}));
                fields.add(createFieldConfig("username", "string", "用户名", false, "user", null));
                fields.add(createFieldConfig("password", "string", "密码", false, "pass", null));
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
