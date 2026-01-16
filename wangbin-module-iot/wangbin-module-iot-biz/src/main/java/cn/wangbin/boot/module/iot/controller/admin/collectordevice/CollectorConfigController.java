package cn.wangbin.boot.module.iot.controller.admin.collectordevice;

import cn.wangbin.boot.framework.common.pojo.CommonResult;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorConfigRespVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceDO;
import cn.wangbin.boot.module.iot.service.collectordevice.CollectorDeviceService;
import cn.wangbin.boot.module.iot.service.collectordevice.CollectorPointService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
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
    private CollectorPointService pointService;


    @GetMapping("/devices")
    @Operation(summary = "获得全部服务采集设备")
    @PermitAll
    @Parameter(name = "serviceId", description = "服务id", required = true, example = "serviceId1")
    public CommonResult<List<CollectorConfigRespVO>> getDevice(@RequestParam("serviceId") String serviceId) {
        List<CollectorDeviceDO> deviceList = deviceService.getDeviceList(serviceId);
        return success(convertList(deviceList, device -> BeanUtils.toBean(device, CollectorConfigRespVO.class)));
    }



}