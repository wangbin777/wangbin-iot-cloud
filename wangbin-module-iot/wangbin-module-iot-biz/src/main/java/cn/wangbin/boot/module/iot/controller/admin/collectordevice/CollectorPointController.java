package cn.wangbin.boot.module.iot.controller.admin.collectordevice;

import cn.wangbin.boot.framework.apilog.core.annotation.ApiAccessLog;
import cn.wangbin.boot.framework.common.pojo.CommonResult;
import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.common.util.collection.CollectionUtils;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorPointPageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorPointRespVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorPointSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorPointDO;
import cn.wangbin.boot.module.iot.service.collectordevice.CollectorPointService;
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
 * 采集点位配置表 Controller
 *
 * @author system
 */
@Tag(name = "管理后台 - 采集点位配置")
@RestController
@RequestMapping("/iot/collector-point")
@Validated
public class CollectorPointController {

    @Resource
    private CollectorPointService pointService;

    @PostMapping("/create")
    @Operation(summary = "创建采集点位配置")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:create')")
    public CommonResult<Long> createPoint(@Validated @RequestBody CollectorPointSaveReqVO saveReqVO) {
        Long id = pointService.createPoint(saveReqVO);
        return success(id);
    }

    @PostMapping("/update")
    @Operation(summary = "更新采集点位配置")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:update')")
    public CommonResult<Boolean> updatePoint(@Validated @RequestBody CollectorPointSaveReqVO saveReqVO) {
        pointService.updatePoint(saveReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除采集点位配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:delete')")
    public CommonResult<Boolean> deletePoint(@RequestParam("id") Long id) {
        pointService.deletePoint(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得采集点位配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:query')")
    public CommonResult<CollectorPointRespVO> getPoint(@RequestParam("id") Long id) {
        CollectorPointDO point = pointService.getPoint(id);
        return success(BeanUtils.toBean(point, CollectorPointRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得采集点位配置列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:query')")
    public CommonResult<List<CollectorPointRespVO>> getPointList(@RequestParam("ids") Collection<Long> ids) {
        List<CollectorPointDO> points = pointService.getPointList(ids);
        return success(CollectionUtils.convertList(points, point -> BeanUtils.toBean(point, CollectorPointRespVO.class)));
    }

    @GetMapping("/page")
    @Operation(summary = "获得采集点位配置分页")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:query')")
    public CommonResult<PageResult<CollectorPointRespVO>> getPointPage(CollectorPointPageReqVO pageReqVO) {
        PageResult<CollectorPointDO> pageResult = pointService.getPointPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CollectorPointRespVO.class));
    }

    @GetMapping("/list-by-device-id")
    @Operation(summary = "根据设备ID获得采集点位配置列表")
    @Parameter(name = "deviceId", description = "设备ID", required = true, example = "PLC001")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:query')")
    public CommonResult<List<CollectorPointRespVO>> getPointListByDeviceId(@RequestParam("deviceId") String deviceId) {
        List<CollectorPointDO> points = pointService.getPointListByDeviceId(deviceId);
        return success(CollectionUtils.convertList(points, point -> BeanUtils.toBean(point, CollectorPointRespVO.class)));
    }

    @GetMapping("/get-by-point-id")
    @Operation(summary = "根据点位ID获得采集点位配置")
    @Parameter(name = "pointId", description = "点位ID", required = true, example = "IOA_0001")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:query')")
    public CommonResult<CollectorPointRespVO> getPointByPointId(@RequestParam("pointId") String pointId) {
        CollectorPointDO point = pointService.getPointByPointId(pointId);
        return success(BeanUtils.toBean(point, CollectorPointRespVO.class));
    }

    @GetMapping("/get-by-device-id-and-point-id")
    @Operation(summary = "根据设备ID和点位ID获得采集点位配置")
    @Parameter(name = "deviceId", description = "设备ID", required = true, example = "PLC001")
    @Parameter(name = "pointId", description = "点位ID", required = true, example = "IOA_0001")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:query')")
    public CommonResult<CollectorPointRespVO> getPointByDeviceIdAndPointId(@RequestParam("deviceId") String deviceId, 
                                                                        @RequestParam("pointId") String pointId) {
        CollectorPointDO point = pointService.getPointByDeviceIdAndPointId(deviceId, pointId);
        return success(BeanUtils.toBean(point, CollectorPointRespVO.class));
    }

    @GetMapping("/list-by-device-ids")
    @Operation(summary = "根据设备ID集合获得采集点位配置列表")
    @Parameter(name = "deviceIds", description = "设备ID集合", required = true, example = "PLC001,PLC002")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:query')")
    public CommonResult<List<CollectorPointRespVO>> getPointListByDeviceIds(@RequestParam("deviceIds") Collection<String> deviceIds) {
        List<CollectorPointDO> points = pointService.getPointListByDeviceIds(deviceIds);
        return success(CollectionUtils.convertList(points, point -> BeanUtils.toBean(point, CollectorPointRespVO.class)));
    }

    @GetMapping("/list-by-status")
    @Operation(summary = "根据状态获得采集点位配置列表")
    @Parameter(name = "status", description = "状态：1启用 0停用", required = true, example = "1")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:query')")
    public CommonResult<List<CollectorPointRespVO>> getPointListByStatus(@RequestParam("status") Integer status) {
        List<CollectorPointDO> points = pointService.getPointListByStatus(status);
        return success(CollectionUtils.convertList(points, point -> BeanUtils.toBean(point, CollectorPointRespVO.class)));
    }

    @GetMapping("/list-by-data-type")
    @Operation(summary = "根据数据类型获得采集点位配置列表")
    @Parameter(name = "dataType", description = "数据类型：BOOLEAN / INT / FLOAT / DOUBLE / STRING", required = true, example = "INT")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:query')")
    public CommonResult<List<CollectorPointRespVO>> getPointListByDataType(@RequestParam("dataType") String dataType) {
        List<CollectorPointDO> points = pointService.getPointListByDataType(dataType);
        return success(CollectionUtils.convertList(points, point -> BeanUtils.toBean(point, CollectorPointRespVO.class)));
    }

    @GetMapping("/list-by-read-write")
    @Operation(summary = "根据读写类型获得采集点位配置列表")
    @Parameter(name = "readWrite", description = "读写类型：R / RW / W", required = true, example = "R")
    @PreAuthorize("@ss.hasPermission('iot:collector-point:query')")
    public CommonResult<List<CollectorPointRespVO>> getPointListByReadWrite(@RequestParam("readWrite") String readWrite) {
        List<CollectorPointDO> points = pointService.getPointListByReadWrite(readWrite);
        return success(CollectionUtils.convertList(points, point -> BeanUtils.toBean(point, CollectorPointRespVO.class)));
    }

}