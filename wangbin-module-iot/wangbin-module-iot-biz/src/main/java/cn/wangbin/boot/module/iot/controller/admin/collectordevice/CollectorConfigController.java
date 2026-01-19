package cn.wangbin.boot.module.iot.controller.admin.collectordevice;

import cn.wangbin.boot.framework.common.pojo.CommonResult;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorConfigRespVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorConnectionRespVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceRuntimeRespVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorConnectionDO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceDO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceRuntimeDO;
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

import java.util.Collections;
import java.util.List;
import java.util.Map;

import static cn.wangbin.boot.framework.common.pojo.CommonResult.success;
import static cn.wangbin.boot.framework.common.util.collection.CollectionUtils.convertList;
import static cn.wangbin.boot.framework.common.util.collection.CollectionUtils.convertMap;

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
        if (deviceList == null || deviceList.isEmpty()) {
            return success(Collections.emptyList());
        }
        List<Long> deviceIds = convertList(deviceList, CollectorDeviceDO::getId);
        Map<Long, CollectorConnectionDO> connectionMap =
                convertMap(connectionService.getConnectionList(deviceIds), CollectorConnectionDO::getId);
        /*Map<Long, CollectorDeviceRuntimeDO> runtimeMap =
                convertMap(runtimeService.getRuntimeListByDeviceIds(deviceIds), CollectorDeviceRuntimeDO::getDeviceId);*/
        List<CollectorConfigRespVO> respList = convertList(deviceList, device -> {
            CollectorConfigRespVO respVO = BeanUtils.toBean(device, CollectorConfigRespVO.class);
            CollectorConnectionDO connection = connectionMap.get(device.getId());
            if (connection != null) {
                respVO.setConnectionConfig(BeanUtils.toBean(connection, CollectorConnectionRespVO.class));
            }
            /*CollectorDeviceRuntimeDO runtime = runtimeMap.get(device.getId());
            if (runtime != null) {
                respVO.setRuntime(BeanUtils.toBean(runtime, CollectorDeviceRuntimeRespVO.class));
            }*/
            return respVO;
        });
        return success(respList);
    }


    @GetMapping("/device/{id}")
    @Operation(summary = "获得单个采集设备")
    @PermitAll
    @Parameter(name = "id", description = "设备主键id", required = true, example = "11111111")
    public CommonResult<CollectorConfigRespVO> getDevice(@NotNull(message = "参数不能为空") @PathVariable("id") Long id) {
        CollectorDeviceDO device = deviceService.getDevice(id);
        if (null == device) {
            return success(new CollectorConfigRespVO());
        }
        CollectorConfigRespVO respVO = BeanUtils.toBean(device, CollectorConfigRespVO.class);
        CollectorConnectionDO connection = connectionService.getConnection(device.getId());
        respVO.setConnectionConfig(BeanUtils.toBean(connection, CollectorConnectionRespVO.class));
        return success(respVO);
    }



}
