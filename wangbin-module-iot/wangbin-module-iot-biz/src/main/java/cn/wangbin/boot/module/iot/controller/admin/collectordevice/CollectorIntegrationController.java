package cn.wangbin.boot.module.iot.controller.admin.collectordevice;

import cn.wangbin.boot.framework.common.pojo.CommonResult;
import cn.wangbin.boot.module.iot.service.admin.collectordevice.CollectorIntegrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/collector/integration")
@Tag(name = "03. 采集器集成接口", description = "整合外部采集器系统的所有接口")
public class CollectorIntegrationController {

    @Autowired
    private CollectorIntegrationService collectorIntegrationService;

    // ==================== CacheController ====================

    @GetMapping("/cache/stats")
    @Operation(summary = "获取缓存统计信息", description = "Retrieve aggregated cache statistics")
    public CommonResult<Map<String, Object>> getCacheStats() {
        return CommonResult.success(collectorIntegrationService.getCacheStats());
    }

    @GetMapping("/cache/health")
    @Operation(summary = "获取缓存健康状态", description = "Report the health of each cache layer")
    public CommonResult<Map<String, Object>> getCacheHealth() {
        return CommonResult.success(collectorIntegrationService.getCacheHealth());
    }

    // ==================== DataController ====================

    @GetMapping("/data/device/{deviceId}/point/{pointId}")
    @Operation(summary = "获取设备单个数据点", description = "Pull the most recent processed value for one data point on a device")
    public CommonResult<Map<String, Object>> getDataDevicePoint(
            @Parameter(description = "设备ID", required = true) @PathVariable String deviceId,
            @Parameter(description = "数据点ID", required = true) @PathVariable String pointId) {
        return CommonResult.success(collectorIntegrationService.getDataDevicePoint(deviceId, pointId));
    }

    @GetMapping("/data/device/{deviceId}")
    @Operation(summary = "获取设备所有数据点", description = "Fetch all point readings for a device (optionally filtered)")
    public CommonResult<Map<String, Object>> getDataDevice(
            @Parameter(description = "设备ID", required = true) @PathVariable String deviceId,
            @Parameter(description = "数据点ID列表，可选") @RequestParam(value = "pointIds", required = false) List<String> pointIds) {
        return CommonResult.success(collectorIntegrationService.getDataDevice(deviceId, pointIds));
    }

    @GetMapping("/data/devices")
    @Operation(summary = "获取所有设备列表", description = "Discover all configured devices and their point counts")
    public CommonResult<Map<String, Object>> getDataDevices() {
        return CommonResult.success(collectorIntegrationService.getDataDevices());
    }

    @GetMapping("/data/device/{deviceId}/points")
    @Operation(summary = "获取设备数据点配置", description = "Retrieve the static configuration for every data point on one device")
    public CommonResult<Map<String, Object>> getDataDevicePoints(
            @Parameter(description = "设备ID", required = true) @PathVariable String deviceId) {
        return CommonResult.success(collectorIntegrationService.getDataDevicePoints(deviceId));
    }

    @PostMapping("/data/device/{deviceId}/reset-adaptive")
    @Operation(summary = "重置设备自适应参数", description = "Reset adaptive collection parameters for every point on deviceId")
    public CommonResult<Map<String, Object>> postDataDeviceResetAdaptive(
            @Parameter(description = "设备ID", required = true) @PathVariable String deviceId) {
        return CommonResult.success(collectorIntegrationService.postDataDeviceResetAdaptive(deviceId));
    }

    // ==================== DeviceController ====================

    @PostMapping("/device/{deviceId}/start")
    @Operation(summary = "启动设备采集", description = "Start data collection thread(s) for the device")
    public CommonResult<Map<String, Object>> postDeviceStart(
            @Parameter(description = "设备ID", required = true) @PathVariable String deviceId) {
        return CommonResult.success(collectorIntegrationService.postDeviceStart(deviceId));
    }

    @PostMapping("/device/{deviceId}/stop")
    @Operation(summary = "停止设备采集", description = "Stop collection for the device")
    public CommonResult<Map<String, Object>> postDeviceStop(
            @Parameter(description = "设备ID", required = true) @PathVariable String deviceId) {
        return CommonResult.success(collectorIntegrationService.postDeviceStop(deviceId));
    }

    @PostMapping("/device/reload")
    @Operation(summary = "重新加载设备配置", description = "Reload configuration for every device")
    public CommonResult<Map<String, Object>> postDeviceReload() {
        return CommonResult.success(collectorIntegrationService.postDeviceReload());
    }

    @GetMapping("/device/{deviceId}/status")
    @Operation(summary = "获取设备状态", description = "Fetch live status map from CollectionService")
    public CommonResult<Map<String, Object>> getDeviceStatus(
            @Parameter(description = "设备ID", required = true) @PathVariable String deviceId) {
        return CommonResult.success(collectorIntegrationService.getDeviceStatus(deviceId));
    }

    @GetMapping("/device/statistics")
    @Operation(summary = "获取设备统计信息", description = "List aggregate statistics, keyed by device id")
    public CommonResult<Map<String, Object>> getDeviceStatistics() {
        return CommonResult.success(collectorIntegrationService.getDeviceStatistics());
    }

    @GetMapping("/device/running")
    @Operation(summary = "获取运行中的设备", description = "Enumerate currently running device ids with count")
    public CommonResult<Map<String, Object>> getDeviceRunning() {
        return CommonResult.success(collectorIntegrationService.getDeviceRunning());
    }

    @GetMapping("/device/{deviceId}/running")
    @Operation(summary = "检查设备是否运行", description = "Boolean probe that answers whether the device is collecting")
    public CommonResult<Map<String, Object>> getDeviceIsRunning(
            @Parameter(description = "设备ID", required = true) @PathVariable String deviceId) {
        return CommonResult.success(collectorIntegrationService.getDeviceIsRunning(deviceId));
    }

    // ==================== HealthController ====================

    @GetMapping("/health")
    @Operation(summary = "获取系统健康状态", description = "Delegates to SystemHealthService#getSystemHealth()")
    public CommonResult<Map<String, Object>> getHealth() {
        return CommonResult.success(collectorIntegrationService.getHealth());
    }

    // ==================== MonitorController ====================

    @GetMapping("/monitor/cache")
    @Operation(summary = "获取监控缓存信息", description = "Hit/miss stats, eviction trend, per-level load")
    public CommonResult<Map<String, Object>> getMonitorCache() {
        return CommonResult.success(collectorIntegrationService.getMonitorCache());
    }

    @GetMapping("/monitor/devices")
    @Operation(summary = "获取监控设备状态", description = "Aggregated device state (online/offline/error counts)")
    public CommonResult<Map<String, Object>> getMonitorDevices() {
        return CommonResult.success(collectorIntegrationService.getMonitorDevices());
    }

    @GetMapping("/monitor/performance")
    @Operation(summary = "获取监控性能指标", description = "Per-collector throughput, latency, and queue depth metrics")
    public CommonResult<List<Map>> getMonitorPerformance() {
        return CommonResult.success(collectorIntegrationService.getMonitorPerformance());
    }

    @GetMapping("/monitor/system")
    @Operation(summary = "获取监控系统资源", description = "Host CPU, memory, disk, network KPIs")
    public CommonResult<Map<String, Object>> getMonitorSystem() {
        return CommonResult.success(collectorIntegrationService.getMonitorSystem());
    }

    @GetMapping("/monitor/errors")
    @Operation(summary = "获取监控错误统计", description = "Recent exceptions grouped by type, plus counters and timestamps")
    public CommonResult<Map<String, Object>> getMonitorErrors() {
        return CommonResult.success(collectorIntegrationService.getMonitorErrors());
    }

    @GetMapping("/monitor/perfDetail")
    @Operation(summary = "获取性能监控详情", description = "Recent exceptions grouped by type, plus counters and timestamps")
    public CommonResult<Map<String, Object>> getMonitorPerfDetail() {
        return CommonResult.success(collectorIntegrationService.getMonitorPerfDetail());
    }

}