package cn.wangbin.boot.module.iot.service.admin.collectordevice;

import java.util.List;
import java.util.Map;

public interface CollectorIntegrationService {

    // ==================== CacheController ====================

    /**
     * 获取缓存统计信息
     * @return 缓存统计信息
     */
    Map<String, Object> getCacheStats();

    /**
     * 获取缓存健康状态
     * @return 缓存健康状态
     */
    Map<String, Object> getCacheHealth();

    // ==================== DataController ====================

    /**
     * 获取设备单个数据点
     * @param deviceId 设备ID
     * @param pointId 数据点ID
     * @return 数据点信息
     */
    Map<String, Object> getDataDevicePoint(String deviceId, String pointId);

    /**
     * 获取设备所有数据点
     * @param deviceId 设备ID
     * @param pointIds 数据点ID列表，可选
     * @return 设备数据点信息
     */
    Map<String, Object> getDataDevice(String deviceId, List<String> pointIds);

    /**
     * 获取所有设备列表
     * @return 设备列表
     */
    Map<String, Object> getDataDevices();

    /**
     * 获取设备数据点配置
     * @param deviceId 设备ID
     * @return 设备数据点配置
     */
    Map<String, Object> getDataDevicePoints(String deviceId);

    /**
     * 重置设备自适应参数
     * @param deviceId 设备ID
     * @return 重置结果
     */
    Map<String, Object> postDataDeviceResetAdaptive(String deviceId);

    // ==================== DeviceController ====================

    /**
     * 启动设备采集
     * @param deviceId 设备ID
     * @return 启动结果
     */
    Map<String, Object> postDeviceStart(String deviceId);

    /**
     * 停止设备采集
     * @param deviceId 设备ID
     * @return 停止结果
     */
    Map<String, Object> postDeviceStop(String deviceId);

    /**
     * 重新加载设备配置
     * @return 加载结果
     */
    Map<String, Object> postDeviceReload();

    /**
     * 获取设备状态
     * @param deviceId 设备ID
     * @return 设备状态
     */
    Map<String, Object> getDeviceStatus(String deviceId);

    /**
     * 获取设备统计信息
     * @return 设备统计信息
     */
    Map<String, Object> getDeviceStatistics();

    /**
     * 获取运行中的设备
     * @return 运行中的设备
     */
    Map<String, Object> getDeviceRunning();

    /**
     * 检查设备是否运行
     * @param deviceId 设备ID
     * @return 设备运行状态
     */
    Map<String, Object> getDeviceIsRunning(String deviceId);

    // ==================== HealthController ====================

    /**
     * 获取系统健康状态
     * @return 系统健康状态
     */
    Map<String, Object> getHealth();

    // ==================== MonitorController ====================

    /**
     * 获取监控缓存信息
     * @return 监控缓存信息
     */
    Map<String, Object> getMonitorCache();

    /**
     * 获取监控设备状态
     * @return 监控设备状态
     */
    Map<String, Object> getMonitorDevices();

    /**
     * 获取监控性能指标
     *
     * @return 监控性能指标
     */
    List<Map> getMonitorPerformance();

    /**
     * 获取监控系统资源
     * @return 监控系统资源
     */
    Map<String, Object> getMonitorSystem();

    /**
     * 获取监控错误统计
     * @return 监控错误统计
     */
    Map<String, Object> getMonitorErrors();


    Map<String, Object> getMonitorPerfDetail();
}