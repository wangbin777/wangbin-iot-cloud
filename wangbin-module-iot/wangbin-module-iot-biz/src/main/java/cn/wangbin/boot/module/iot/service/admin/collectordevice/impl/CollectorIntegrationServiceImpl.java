package cn.wangbin.boot.module.iot.service.admin.collectordevice.impl;

import cn.wangbin.boot.framework.common.util.http.HttpUtils;
import cn.wangbin.boot.framework.common.util.json.JsonUtils;
import cn.wangbin.boot.module.iot.service.admin.collectordevice.CollectorIntegrationService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CollectorIntegrationServiceImpl implements CollectorIntegrationService {

    @Value("${collector.api.base-url:http://localhost:9090/collector}")
    private String baseUrl;

    private static final Map<String, String> HEADERS = new HashMap<>();

    static {
        HEADERS.put("Content-Type", "application/json");
        HEADERS.put("Accept", "application/json");
    }

    // ==================== CacheController ====================

    @Override
    public Map<String, Object> getCacheStats() {
        String url = baseUrl + "/api/cache/stats";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> getCacheHealth() {
        String url = baseUrl + "/api/cache/health";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    // ==================== DataController ====================

    @Override
    public Map<String, Object> getDataDevicePoint(String deviceId, String pointId) {
        String url = baseUrl + "/api/data/device/" + deviceId + "/point/" + pointId;
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> getDataDevice(String deviceId, List<String> pointIds) {
        StringBuilder urlBuilder = new StringBuilder(baseUrl + "/api/data/device/" + deviceId);
        if (pointIds != null && !pointIds.isEmpty()) {
            urlBuilder.append("?pointIds=");
            for (int i = 0; i < pointIds.size(); i++) {
                if (i > 0) {
                    urlBuilder.append("&pointIds=");
                }
                urlBuilder.append(pointIds.get(i));
            }
        }
        String url = urlBuilder.toString();
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> getDataDevices() {
        String url = baseUrl + "/api/data/devices";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> getDataDevicePoints(String deviceId) {
        String url = baseUrl + "/api/data/device/" + deviceId + "/points";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> postDataDeviceResetAdaptive(String deviceId) {
        String url = baseUrl + "/api/data/device/" + deviceId + "/reset-adaptive";
        String response = HttpUtils.post(url, HEADERS, "");
        return JsonUtils.parseObject(response, Map.class);
    }

    // ==================== DeviceController ====================

    @Override
    public Map<String, Object> postDeviceStart(String deviceId) {
        String url = baseUrl + "/api/device/" + deviceId + "/start";
        String response = HttpUtils.post(url, HEADERS, "");
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> postDeviceStop(String deviceId) {
        String url = baseUrl + "/api/device/" + deviceId + "/stop";
        String response = HttpUtils.post(url, HEADERS, "");
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> postDeviceReload() {
        String url = baseUrl + "/api/device/reload";
        String response = HttpUtils.post(url, HEADERS, "");
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> getDeviceStatus(String deviceId) {
        String url = baseUrl + "/api/device/" + deviceId + "/status";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> getDeviceStatistics() {
        String url = baseUrl + "/api/device/statistics";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> getDeviceRunning() {
        String url = baseUrl + "/api/device/running";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> getDeviceIsRunning(String deviceId) {
        String url = baseUrl + "/api/device/" + deviceId + "/running";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    // ==================== HealthController ====================

    @Override
    public Map<String, Object> getHealth() {
        String url = baseUrl + "/health";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    // ==================== MonitorController ====================

    @Override
    public Map<String, Object> getMonitorCache() {
        String url = baseUrl + "/monitor/cache";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> getMonitorDevices() {
        String url = baseUrl + "/monitor/devices";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public List<Map> getMonitorPerformance() {
        String url = baseUrl + "/monitor/performance";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseArray(response, Map.class);
    }

    @Override
    public Map<String, Object> getMonitorSystem() {
        String url = baseUrl + "/monitor/system";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> getMonitorErrors() {
        String url = baseUrl + "/monitor/errors";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }

    @Override
    public Map<String, Object> getMonitorPerfDetail() {
        String url = baseUrl + "/monitor/perf/detail";
        String response = HttpUtils.get(url, HEADERS);
        return JsonUtils.parseObject(response, Map.class);
    }



}