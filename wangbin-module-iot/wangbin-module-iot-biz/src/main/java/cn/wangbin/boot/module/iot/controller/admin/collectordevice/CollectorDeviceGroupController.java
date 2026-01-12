package cn.wangbin.boot.module.iot.controller.admin.collectordevice;

import cn.wangbin.boot.framework.apilog.core.annotation.ApiAccessLog;
import cn.wangbin.boot.framework.common.pojo.CommonResult;
import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceGroupPageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceGroupRespVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceGroupSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceGroupDO;
import cn.wangbin.boot.module.iot.service.collectordevice.CollectorDeviceGroupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;

import static cn.wangbin.boot.framework.common.pojo.CommonResult.success;
import static cn.wangbin.boot.framework.common.util.collection.CollectionUtils.convertList;

/**
 * 采集设备分组 Controller
 *
 * @author system
 */
@Tag(name = "管理后台 - 采集设备分组")
@RestController
@RequestMapping("/iot/collector-device-group")
@Validated
public class CollectorDeviceGroupController {

    @Resource
    private CollectorDeviceGroupService deviceGroupService;

    @PostMapping("/create")
    @Operation(summary = "创建采集设备分组")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-group:create')")
    public CommonResult<Long> createDeviceGroup(@Validated @RequestBody CollectorDeviceGroupSaveReqVO saveReqVO) {
        Long id = deviceGroupService.createDeviceGroup(saveReqVO);
        return success(id);
    }

    @PostMapping("/update")
    @Operation(summary = "更新采集设备分组")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-group:update')")
    public CommonResult<Boolean> updateDeviceGroup(@Validated @RequestBody CollectorDeviceGroupSaveReqVO saveReqVO) {
        deviceGroupService.updateDeviceGroup(saveReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除采集设备分组")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-group:delete')")
    public CommonResult<Boolean> deleteDeviceGroup(@RequestParam("id") Long id) {
        deviceGroupService.deleteDeviceGroup(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得采集设备分组")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-group:query')")
    public CommonResult<CollectorDeviceGroupRespVO> getDeviceGroup(@RequestParam("id") Long id) {
        CollectorDeviceGroupDO deviceGroup = deviceGroupService.getDeviceGroup(id);
        return success(BeanUtils.toBean(deviceGroup, CollectorDeviceGroupRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得采集设备分组列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-group:query')")
    public CommonResult<List<CollectorDeviceGroupRespVO>> getDeviceGroupList(@RequestParam("ids") Collection<Long> ids) {
        List<CollectorDeviceGroupDO> deviceGroups = deviceGroupService.getDeviceGroupList(ids);
        return success(convertList(deviceGroups, group -> BeanUtils.toBean(group, CollectorDeviceGroupRespVO.class)));
    }

    @GetMapping("/page")
    @Operation(summary = "获得采集设备分组分页")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-group:query')")
    public CommonResult<PageResult<CollectorDeviceGroupRespVO>> getDeviceGroupPage(CollectorDeviceGroupPageReqVO pageReqVO) {
        PageResult<CollectorDeviceGroupDO> pageResult = deviceGroupService.getDeviceGroupPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CollectorDeviceGroupRespVO.class));
    }

}