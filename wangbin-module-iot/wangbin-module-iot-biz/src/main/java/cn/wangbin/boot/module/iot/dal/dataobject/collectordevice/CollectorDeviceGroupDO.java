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
 * 采集设备分组 DO
 *
 * @author system
 */
@TableName(value = "collector_device_group", autoResultMap = true)
@KeySequence("collector_device_group_seq")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CollectorDeviceGroupDO extends TenantBaseDO {

    /**
     * 主键ID（自增），仅用于内部关联
     */
    @TableId
    private Long id;
    
    /**
     * 分组编码（业务唯一），用于前端选择/导入导出/接口引用
     */
    private String groupCode;
    
    /**
     * 分组名称（展示用）
     */
    private String groupName;
    
    /**
     * 父分组ID（树形结构），NULL表示顶级分组
     */
    private Long parentId;
    
    /**
     * 排序号（越小越靠前）
     */
    private Integer sortNo;
    
    /**
     * 备注说明（配置备注）
     */
    private String remark;
    
}