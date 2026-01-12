package cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


/**
 * 采集设备分组保存 VO
 *
 * @author system
 */
@Data
public class CollectorDeviceGroupSaveReqVO {

    /**
     * ID，更新时必填
     */
    private Long id;
    
    /**
     * 分组编码
     */
    @NotBlank(message = "分组编码不能为空")
    private String groupCode;
    
    /**
     * 分组名称
     */
    @NotBlank(message = "分组名称不能为空")
    private String groupName;
    
    /**
     * 父分组ID
     */
    private Long parentId;
    
    /**
     * 排序号
     */
    @NotNull(message = "排序号不能为空")
    private Integer sortNo;
    
    /**
     * 备注说明
     */
    private String remark;
    
}