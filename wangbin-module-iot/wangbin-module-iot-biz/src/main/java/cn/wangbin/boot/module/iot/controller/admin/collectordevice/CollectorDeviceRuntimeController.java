package cn.wangbin.boot.module.iot.controller.admin.collectordevice;

import cn.wangbin.boot.framework.common.pojo.CommonResult;
import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.common.util.collection.CollectionUtils;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceRuntimePageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceRuntimeRespVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceRuntimeSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceRuntimeDO;
import cn.wangbin.boot.module.iot.service.collectordevice.CollectorDeviceRuntimeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

import static cn.wangbin.boot.framework.common.pojo.CommonResult.success;

/**
 * 采集设备运行态表 Controller
 *
 * @author system
 */
@Tag(name = "管理后台 - 采集设备运行态")
@RestController
@RequestMapping("/iot/collector-device-runtime")
@Validated
public class CollectorDeviceRuntimeController {

    @Resource
    private CollectorDeviceRuntimeService runtimeService;

    @PostMapping("/create")
    @Operation(summary = "创建采集设备运行态")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-runtime:create')")
    public CommonResult<Long> createRuntime(@Validated @RequestBody CollectorDeviceRuntimeSaveReqVO saveReqVO) {
        Long id = runtimeService.createRuntime(saveReqVO);
        return success(id);
    }

    @PostMapping("/update")
    @Operation(summary = "更新采集设备运行态")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-runtime:update')")
    public CommonResult<Boolean> updateRuntime(@Validated @RequestBody CollectorDeviceRuntimeSaveReqVO saveReqVO) {
        runtimeService.updateRuntime(saveReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除采集设备运行态")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-runtime:delete')")
    public CommonResult<Boolean> deleteRuntime(@RequestParam("id") Long id) {
        runtimeService.deleteRuntime(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得采集设备运行态")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-runtime:query')")
    public CommonResult<CollectorDeviceRuntimeRespVO> getRuntime(@RequestParam("id") Long id) {
        CollectorDeviceRuntimeDO runtime = runtimeService.getRuntime(id);
        return success(BeanUtils.toBean(runtime, CollectorDeviceRuntimeRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得采集设备运行态列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-runtime:query')")
    public CommonResult<List<CollectorDeviceRuntimeRespVO>> getRuntimeList(@RequestParam("ids") Collection<Long> ids) {
        List<CollectorDeviceRuntimeDO> runtimes = runtimeService.getRuntimeList(ids);
        return success(CollectionUtils.convertList(runtimes, runtime -> BeanUtils.toBean(runtime, CollectorDeviceRuntimeRespVO.class)));
    }

    @GetMapping("/page")
    @Operation(summary = "获得采集设备运行态分页")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-runtime:query')")
    public CommonResult<PageResult<CollectorDeviceRuntimeRespVO>> getRuntimePage(CollectorDeviceRuntimePageReqVO pageReqVO) {
        PageResult<CollectorDeviceRuntimeDO> pageResult = runtimeService.getRuntimePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CollectorDeviceRuntimeRespVO.class));
    }

    @GetMapping("/get-by-device-id")
    @Operation(summary = "根据设备ID获得采集设备运行态")
    @Parameter(name = "deviceId", description = "设备ID", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-runtime:query')")
    public CommonResult<CollectorDeviceRuntimeRespVO> getRuntimeByDeviceId(@RequestParam("deviceId") Long deviceId) {
        CollectorDeviceRuntimeDO runtime = runtimeService.getRuntimeByDeviceId(deviceId);
        return success(BeanUtils.toBean(runtime, CollectorDeviceRuntimeRespVO.class));
    }

    @GetMapping("/list-by-device-ids")
    @Operation(summary = "根据设备ID集合获得采集设备运行态列表")
    @Parameter(name = "deviceIds", description = "设备ID集合", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-runtime:query')")
    public CommonResult<List<CollectorDeviceRuntimeRespVO>> getRuntimeListByDeviceIds(@RequestParam("deviceIds") Collection<Long> deviceIds) {
        List<CollectorDeviceRuntimeDO> runtimes = runtimeService.getRuntimeListByDeviceIds(deviceIds);
        return success(CollectionUtils.convertList(runtimes, runtime -> BeanUtils.toBean(runtime, CollectorDeviceRuntimeRespVO.class)));
    }

    @GetMapping("/list-by-online")
    @Operation(summary = "根据在线状态获得采集设备运行态列表")
    @Parameter(name = "online", description = "是否在线：1在线/0离线", required = true, example = "true")
    @PreAuthorize("@ss.hasPermission('iot:collector-device-runtime:query')")
    public CommonResult<List<CollectorDeviceRuntimeRespVO>> getRuntimeListByOnline(@RequestParam("online") Boolean online) {
        List<CollectorDeviceRuntimeDO> runtimes = runtimeService.getRuntimeListByOnline(online);
        return success(CollectionUtils.convertList(runtimes, runtime -> BeanUtils.toBean(runtime, CollectorDeviceRuntimeRespVO.class)));
    }

}