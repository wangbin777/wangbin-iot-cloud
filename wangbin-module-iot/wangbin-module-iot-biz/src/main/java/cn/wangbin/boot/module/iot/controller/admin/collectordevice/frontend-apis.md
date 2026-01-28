# 采集器集成接口文档

_最后更新时间: 2026-01-27_

本文档描述了采集器集成模块的所有接口，前端可以使用这些接口来调用外部采集器系统的功能。

## 1. 基础信息

- **基础路径**: `/admin/collector/integration`
- **请求方式**: GET/POST
- **响应格式**: JSON
- **响应结构**: `{ "code": 0, "msg": "success", "data": {} }`

## 2. 接口列表

### 2.1 缓存接口

| 接口路径 | 方法 | 功能描述 | 请求参数 | 响应数据 |
| --- | --- | --- | --- | --- |
| `/cache/stats` | GET | 获取缓存统计信息 | 无 | 缓存统计信息，包含 hitRate、missRate、evictions 等指标 |
| `/cache/health` | GET | 获取缓存健康状态 | 无 | 缓存健康状态，包含 status、per-layer heartbeat 等 |

**示例响应**: 
```json
{
  "code": 0,
  "msg": "success",
  "data": {
    "hitRate": 0.95,
    "missRate": 0.05,
    "evictions": 10
  }
}
```

### 2.2 数据接口

| 接口路径 | 方法 | 功能描述 | 请求参数 | 响应数据 |
| --- | --- | --- | --- | --- |
| `/data/device/{deviceId}/point/{pointId}` | GET | 获取设备单个数据点 | deviceId: 设备ID<br>pointId: 数据点ID | 数据点信息，包含标识符、类型元数据、处理后的数据等 |
| `/data/device/{deviceId}` | GET | 获取设备所有数据点 | deviceId: 设备ID<br>pointIds: 数据点ID列表（可选） | 设备数据点信息，包含所有数据点的读数 |
| `/data/devices` | GET | 获取所有设备列表 | 无 | 设备列表，包含设备ID和数据点数量 |
| `/data/device/{deviceId}/points` | GET | 获取设备数据点配置 | deviceId: 设备ID | 设备数据点配置，包含数据点的静态配置信息 |
| `/data/device/{deviceId}/reset-adaptive` | POST | 重置设备自适应参数 | deviceId: 设备ID | 重置结果，包含 code 和 message |

**示例响应**: 
```json
{
  "code": 0,
  "msg": "success",
  "data": {
    "deviceId": "device-001",
    "pointId": "point-001",
    "pointName": "温度",
    "pointCode": "temp",
    "dataType": "DOUBLE",
    "value": 25.5,
    "rawValue": 2550,
    "processedValue": 25.5,
    "quality": "GOOD",
    "qualityDescription": "数据质量良好",
    "qualityLevel": 0,
    "qualityAcceptable": true,
    "processMessage": "处理成功",
    "processSuccess": true,
    "skipped": false,
    "processorName": "StandardProcessor",
    "processingTime": 10,
    "metadata": {},
    "timestamp": 1769502449000,
    "status": "success"
  }
}
```

### 2.3 设备接口

| 接口路径 | 方法 | 功能描述 | 请求参数 | 响应数据 |
| --- | --- | --- | --- | --- |
| `/device/{deviceId}/start` | POST | 启动设备采集 | deviceId: 设备ID | 启动结果，包含 status 和 message |
| `/device/{deviceId}/stop` | POST | 停止设备采集 | deviceId: 设备ID | 停止结果，包含 status 和 message |
| `/device/reload` | POST | 重新加载设备配置 | 无 | 加载结果，包含 timestamp、status、message |
| `/device/{deviceId}/status` | GET | 获取设备状态 | deviceId: 设备ID | 设备状态，包含 service-specific fields |
| `/device/statistics` | GET | 获取设备统计信息 | 无 | 设备统计信息，按设备ID分组 |
| `/device/running` | GET | 获取运行中的设备 | 无 | 运行中的设备列表，包含 count |
| `/device/{deviceId}/running` | GET | 检查设备是否运行 | deviceId: 设备ID | 设备运行状态，包含 running: true/false |

**示例响应**: 
```json
{
  "code": 0,
  "msg": "success",
  "data": {
    "deviceId": "device-001",
    "timestamp": 1769502449000,
    "status": "success",
    "message": "启动成功"
  }
}
```

### 2.4 健康接口

| 接口路径 | 方法 | 功能描述 | 请求参数 | 响应数据 |
| --- | --- | --- | --- | --- |
| `/health` | GET | 获取系统健康状态 | 无 | 系统健康状态，包含 health level、component list、messages |

**示例响应**: 
```json
{
  "code": 0,
  "msg": "success",
  "data": {
    "healthLevel": "HEALTHY",
    "components": [
      {
        "name": "cache",
        "status": "HEALTHY"
      },
      {
        "name": "devices",
        "status": "HEALTHY"
      }
    ],
    "messages": []
  }
}
```

### 2.5 监控接口

| 接口路径 | 方法 | 功能描述 | 请求参数 | 响应数据 |
| --- | --- | --- | --- | --- |
| `/monitor/cache` | GET | 获取监控缓存信息 | 无 | 缓存监控信息，包含 hit/miss stats、eviction trend 等 |
| `/monitor/devices` | GET | 获取监控设备状态 | 无 | 设备状态监控信息，包含 online/offline/error counts |
| `/monitor/performance` | GET | 获取监控性能指标 | 无 | 性能监控指标，包含 per-collector throughput、latency 等 |
| `/monitor/system` | GET | 获取监控系统资源 | 无 | 系统资源监控信息，包含 CPU、memory、disk、network KPIs |
| `/monitor/errors` | GET | 获取监控错误统计 | 无 | 错误监控统计信息，包含 recent exceptions grouped by type |

**示例响应**: 
```json
{
  "code": 0,
  "msg": "success",
  "data": {
    "hitRate": 0.95,
    "missRate": 0.05,
    "evictionCount": 10,
    "perLevelLoad": {
      "level1": 0.8,
      "level2": 0.5
    }
  }
}
```

## 3. 集成说明

1. **所有接口返回 JSON 格式数据**，错误分支会包含 status="error" 或非 200 的 code 以及描述性的 message。
2. **时间字段**使用服务器端的 Unix 时间戳（毫秒），通过 `System.currentTimeMillis()` 创建。
3. **认证/授权**不在控制器层强制执行，如果需要，请通过部署平台（网关、过滤器等）进行保护。
4. **基础 URL 配置**：后端通过 `collector.api.base-url` 配置项设置外部采集器系统的基础 URL，默认为 `http://localhost:8080`。

## 4. 错误处理

| 错误码 | 描述 |
| --- | --- |
| 0 | 成功 |
| 400 | 请求参数错误 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |
| 502 | 外部采集器系统错误 |

**示例错误响应**: 
```json
{
  "code": 502,
  "msg": "外部采集器系统错误",
  "data": {
    "status": "error",
    "message": "无法连接到采集器系统"
  }
}
```
