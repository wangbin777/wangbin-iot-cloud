package cn.wangbin.boot.module.iot.controller.admin.collectordevice;

import cn.wangbin.boot.framework.apilog.core.annotation.ApiAccessLog;
import cn.wangbin.boot.framework.common.pojo.CommonResult;
import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDevicePageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceRespVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceDO;
import cn.wangbin.boot.module.iot.service.collectordevice.CollectorDeviceService;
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
 * 采集设备主表 Controller
 *
 * @author system
 */
@Tag(name = "管理后台 - 采集设备")
@RestController
@RequestMapping("/iot/collector-device")
@Validated
public class CollectorDeviceController {

    @Resource
    private CollectorDeviceService deviceService;

    @PostMapping("/create")
    @Operation(summary = "创建采集设备")
    @PreAuthorize("@ss.hasPermission('iot:collector-device:create')")
    public CommonResult<Long> createDevice(@Validated @RequestBody CollectorDeviceSaveReqVO saveReqVO) {
        Long id = deviceService.createDevice(saveReqVO);
        return success(id);
    }

    @PostMapping("/update")
    @Operation(summary = "更新采集设备")
    @PreAuthorize("@ss.hasPermission('iot:collector-device:update')")
    public CommonResult<Boolean> updateDevice(@Validated @RequestBody CollectorDeviceSaveReqVO saveReqVO) {
        deviceService.updateDevice(saveReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除采集设备")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('iot:collector-device:delete')")
    public CommonResult<Boolean> deleteDevice(@RequestParam("id") Long id) {
        deviceService.deleteDevice(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得采集设备")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('iot:collector-device:query')")
    public CommonResult<CollectorDeviceRespVO> getDevice(@RequestParam("id") Long id) {
        CollectorDeviceDO device = deviceService.getDevice(id);
        return success(BeanUtils.toBean(device, CollectorDeviceRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得采集设备列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('iot:collector-device:query')")
    public CommonResult<List<CollectorDeviceRespVO>> getDeviceList(@RequestParam("ids") Collection<Long> ids) {
        List<CollectorDeviceDO> devices = deviceService.getDeviceList(ids);
        return success(convertList(devices, device -> BeanUtils.toBean(device, CollectorDeviceRespVO.class)));
    }

    @GetMapping("/page")
    @Operation(summary = "获得采集设备分页")
    @PreAuthorize("@ss.hasPermission('iot:collector-device:query')")
    public CommonResult<PageResult<CollectorDeviceRespVO>> getDevicePage(CollectorDevicePageReqVO pageReqVO) {
        PageResult<CollectorDeviceDO> pageResult = deviceService.getDevicePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CollectorDeviceRespVO.class));
    }

}