package cn.wangbin.boot.module.iot.controller.admin.collectordevice;

import cn.wangbin.boot.framework.common.pojo.CommonResult;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.*;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorConnectionDO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceDO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorPointDO;
import cn.wangbin.boot.module.iot.service.collectordevice.CollectorConnectionService;
import cn.wangbin.boot.module.iot.service.collectordevice.CollectorDeviceRuntimeService;
import cn.wangbin.boot.module.iot.service.collectordevice.CollectorDeviceService;
import cn.wangbin.boot.module.iot.service.collectordevice.CollectorPointService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static cn.wangbin.boot.framework.common.pojo.CommonResult.success;
import static cn.wangbin.boot.framework.common.util.collection.CollectionUtils.convertList;

/**
 * 采集接口
 *
 * @author system
 */
@Tag(name = "采集接口")
@RestController
@RequestMapping("/iot/collector/config")
@Validated
public class CollectorConfigController {

    @Resource
    private CollectorDeviceService deviceService;

    @Resource
    private CollectorConnectionService connectionService;

    @Resource
    private CollectorDeviceRuntimeService runtimeService;

    @Resource
    private CollectorPointService pointService;


    @GetMapping("/devices")
    @Operation(summary = "获得全部服务采集设备")
    @PermitAll
    @Parameter(name = "serviceId", description = "服务id", required = true, example = "serviceId1")
    public CommonResult<List<CollectorConfigRespVO>> getDevices(@RequestParam("serviceId") String serviceId) {
        List<CollectorDeviceDO> deviceList = deviceService.getDeviceList(serviceId);
        return success(convertList(deviceList, deviceDO -> BeanUtils.toBean(deviceDO, CollectorConfigRespVO.class)));
    }


    @GetMapping("/device/{id}")
    @Operation(summary = "获得单个采集设备")
    @PermitAll
    @Parameter(name = "id", description = "设备主键id", required = true, example = "11111111")
    public CommonResult<CollectorConfigRespVO> getDevice(@NotNull(message = "参数不能为空") @PathVariable("id") Long id) {
        CollectorDeviceDO device = deviceService.getDevice(id);
        return success(BeanUtils.toBean(device, CollectorConfigRespVO.class));
    }



    @GetMapping("/connection/{id}")
    @Operation(summary = "获得采集设备连接信息")
    @PermitAll
    @Parameter(name = "id", description = "连接id", required = true, example = "id")
    public CommonResult<CollectorConfigConnectionRespVO> getConnection(@NotNull(message = "参数不能为空")@PathVariable Long id) {
        CollectorConnectionDO connection = connectionService.getConnection(id);
        return success(BeanUtils.toBean(connection, CollectorConfigConnectionRespVO.class));
    }

    @GetMapping("/points/{deviceId}")
    @Operation(summary = "获得采集设备点位信息")
    @PermitAll
    @Parameter(name = "deviceId", description = "设备id", required = true, example = "deviceId")
    public CommonResult<List<CollectorConfigPointRespVO>> getPoints(@NotNull(message = "参数不能为空")@PathVariable String deviceId) {
        List<CollectorPointDO> pointList = pointService.getPointListByDeviceId(deviceId);
        return success(convertList(pointList, deviceDO -> BeanUtils.toBean(deviceDO, CollectorConfigPointRespVO.class)));
    }


}
